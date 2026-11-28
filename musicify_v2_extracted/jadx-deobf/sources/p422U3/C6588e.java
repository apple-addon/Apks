package p422U3;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Objects;
import p047C3.C0519d0;
import p047C3.C0550x;
import p413Tf.InterfaceC6468j;
import p461W3.C7405h;
import p461W3.C7407j;
import p987z3.C25727f;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6588e implements InterfaceC6468j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6597n f22195a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6597n.d f22196b;

    public /* synthetic */ C6588e(C6597n c6597n, C6597n.d dVar) {
        this.f22195a = c6597n;
        this.f22196b = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0069 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    @Override // p413Tf.InterfaceC6468j
    public final boolean apply(Object obj) {
        Boolean bool;
        int i10;
        C7407j c7407j;
        Spatializer spatializer;
        Spatializer spatializer2;
        Spatializer spatializer3;
        boolean zCanBeSpatialized;
        Spatializer spatializer4;
        C7407j c7407j2;
        C25739r c25739r = (C25739r) obj;
        C6597n c6597n = this.f22195a;
        if (this.f22196b.f22265A0 && (((bool = c6597n.f22219j) == null || !bool.booleanValue()) && (i10 = c25739r.f88816G) != -1 && i10 > 2)) {
            String str = c25739r.f88847o;
            if (str == null) {
                if (Build.VERSION.SDK_INT >= 32 && (c7407j = c6597n.f22217h) != null && c7407j.f25063b && (spatializer = c7407j.f25062a) != null && spatializer.isAvailable() && (spatializer2 = c6597n.f22217h.f25062a) != null && spatializer2.isEnabled()) {
                    C7407j c7407j3 = c6597n.f22217h;
                    C25727f c25727f = c6597n.f22218i;
                    spatializer3 = c7407j3.f25062a;
                    if (spatializer3 == null && c7407j3.f25063b && spatializer3.isAvailable() && (spatializer4 = c7407j3.f25062a) != null && spatializer4.isEnabled()) {
                        boolean zEquals = Objects.equals(str, MimeTypes.AUDIO_E_AC3_JOC);
                        int i11 = c25739r.f88816G;
                        if (zEquals) {
                            if (i11 == 16) {
                                i11 = 12;
                            }
                        } else if (Objects.equals(str, "audio/iamf")) {
                            if (i11 == -1) {
                                i11 = 6;
                            }
                        } else if (Objects.equals(str, MimeTypes.AUDIO_AC4) && (i11 == 18 || i11 == 21)) {
                            i11 = 24;
                        }
                        int iM1004r = C0519d0.m1004r(i11);
                        if (iM1004r == 0) {
                            C0550x.m1057b("canBeSpatialized() channelMask: CHANNEL_INVALID format: " + c25739r);
                            zCanBeSpatialized = false;
                        } else {
                            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM1004r);
                            int i12 = c25739r.f88817H;
                            if (i12 != -1) {
                                channelMask.setSampleRate(i12);
                            }
                            Spatializer spatializer5 = c7407j3.f25062a;
                            spatializer5.getClass();
                            zCanBeSpatialized = C7405h.m9842a(spatializer5).canBeSpatialized(c25727f.m32130c(), channelMask.build());
                            C0550x.m1057b("canBeSpatialized() " + zCanBeSpatialized + " format: " + c25739r);
                        }
                    } else {
                        zCanBeSpatialized = false;
                    }
                    if (zCanBeSpatialized) {
                    }
                }
                return false;
            }
            switch (str) {
                case "audio/eac3-joc":
                case "audio/ac3":
                case "audio/ac4":
                case "audio/eac3":
                    if (Build.VERSION.SDK_INT >= 32 && (c7407j2 = c6597n.f22217h) != null && c7407j2.f25063b) {
                    }
                default:
                    if (Build.VERSION.SDK_INT >= 32) {
                        C7407j c7407j4 = c6597n.f22217h;
                        C25727f c25727f2 = c6597n.f22218i;
                        spatializer3 = c7407j4.f25062a;
                        if (spatializer3 == null) {
                            zCanBeSpatialized = false;
                        } else {
                            zCanBeSpatialized = false;
                        }
                        if (zCanBeSpatialized) {
                        }
                    }
                    return false;
            }
        }
        return true;
    }
}
