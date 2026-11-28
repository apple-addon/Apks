package androidx.media;

import com.apple.android.music.playback.C13449BR;
import java.util.Arrays;
import p118F9.C1357c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f32074a = 0;

    /* JADX INFO: renamed from: b */
    public int f32075b = 0;

    /* JADX INFO: renamed from: c */
    public int f32076c = 0;

    /* JADX INFO: renamed from: d */
    public int f32077d = -1;

    public final boolean equals(Object obj) {
        int i10;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f32075b == audioAttributesImplBase.f32075b) {
            int i11 = this.f32076c;
            int i12 = audioAttributesImplBase.f32076c;
            int i13 = audioAttributesImplBase.f32077d;
            if (i13 == -1) {
                int i14 = audioAttributesImplBase.f32074a;
                int i15 = AudioAttributesCompat.f32070b;
                if ((i12 & 1) != 1) {
                    if ((i12 & 4) != 4) {
                        switch (i14) {
                            case 2:
                                i10 = 0;
                                break;
                            case 3:
                                i10 = 8;
                                break;
                            case 4:
                                i10 = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i10 = 5;
                                break;
                            case 6:
                                i10 = 2;
                                break;
                            case 11:
                                i10 = 10;
                                break;
                            case 12:
                            default:
                                i10 = 3;
                                break;
                            case 13:
                                i10 = 1;
                                break;
                        }
                    } else {
                        i10 = 6;
                    }
                } else {
                    i10 = 7;
                }
            } else {
                i10 = i13;
            }
            if (i10 == 6) {
                i12 |= 4;
            } else if (i10 == 7) {
                i12 |= 1;
            }
            if (i11 == (i12 & C13449BR.lineText) && this.f32074a == audioAttributesImplBase.f32074a && this.f32077d == i13) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f32075b), Integer.valueOf(this.f32076c), Integer.valueOf(this.f32074a), Integer.valueOf(this.f32077d)});
    }

    public final String toString() {
        String strM2282a;
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f32077d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f32077d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        int i10 = this.f32074a;
        int i11 = AudioAttributesCompat.f32070b;
        switch (i10) {
            case 0:
                strM2282a = "USAGE_UNKNOWN";
                break;
            case 1:
                strM2282a = "USAGE_MEDIA";
                break;
            case 2:
                strM2282a = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strM2282a = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strM2282a = "USAGE_ALARM";
                break;
            case 5:
                strM2282a = "USAGE_NOTIFICATION";
                break;
            case 6:
                strM2282a = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strM2282a = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strM2282a = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strM2282a = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strM2282a = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strM2282a = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strM2282a = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strM2282a = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strM2282a = "USAGE_GAME";
                break;
            case 15:
            default:
                strM2282a = C1357c.m2282a(i10, "unknown usage ");
                break;
            case 16:
                strM2282a = "USAGE_ASSISTANT";
                break;
        }
        sb2.append(strM2282a);
        sb2.append(" content=");
        sb2.append(this.f32075b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f32076c).toUpperCase());
        return sb2.toString();
    }
}
