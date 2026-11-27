/**
 * TCPlayer（腾讯云点播播放器 v4）按需加载与签名解析工具。
 */

const SCRIPT_SRC = 'https://web.sdk.qcloud.com/player/tcplayer/release/v4.9.0/tcplayer.v4.9.0.min.js'
const CSS_HREF = 'https://web.sdk.qcloud.com/player/tcplayer/release/v4.9.0/tcplayer.min.css'

export function loadTCPlayer(): Promise<void> {
  return new Promise((resolve, reject) => {
    if ((window as any).TCPlayer) {
      resolve()
      return
    }
    const script = document.createElement('script')
    script.src = SCRIPT_SRC
    script.onload = () => resolve()
    script.onerror = () => reject(new Error('播放器加载失败'))
    document.head.appendChild(script)
  })
}

export function loadTCPlayerCSS(): Promise<void> {
  return new Promise((resolve) => {
    const id = 'tcplayer-css'
    if (document.getElementById(id)) {
      resolve()
      return
    }
    const link = document.createElement('link')
    link.rel = 'stylesheet'
    link.href = CSS_HREF
    link.id = id
    link.onload = () => resolve()
    link.onerror = () => resolve()
    document.head.appendChild(link)
  })
}

/** TCPlayer getInfoV4 要求 options.t 与 psign 中的 currentTimeStamp 一致 */
export function parseCurrentTimeFromPsign(psign: string): number | null {
  try {
    const jsonPart = atob(psign).split('}')[0] + '}'
    const obj = JSON.parse(jsonPart)
    return typeof obj.currentTimeStamp === 'number' ? obj.currentTimeStamp : null
  } catch {
    return null
  }
}
