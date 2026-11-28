package U3;

import C3.C1005x;
import C3.d0;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Objects;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Tf.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f21915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n.d f21916b;

    public /* synthetic */ e(n nVar, n.d dVar) {
        this.f21915a = nVar;
        this.f21916b = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0069 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    @Override // Tf.j
    public final boolean apply(Object obj) {
        Boolean bool;
        int i10;
        W3.j jVar;
        Spatializer spatializer;
        Spatializer spatializer2;
        Spatializer spatializer3;
        boolean zCanBeSpatialized;
        Spatializer spatializer4;
        W3.j jVar2;
        p509z3.r rVar = (p509z3.r) obj;
        n nVar = this.f21915a;
        if (this.f21916b.f21984A0 && (((bool = nVar.f21939j) == null || !bool.booleanValue()) && (i10 = rVar.f86885G) != -1 && i10 > 2)) {
            String str = rVar.f86915o;
            if (str == null) {
                if (Build.VERSION.SDK_INT >= 32 && (jVar = nVar.f21937h) != null && jVar.f24738b && (spatializer = jVar.f24737a) != null && spatializer.isAvailable() && (spatializer2 = nVar.f21937h.f24737a) != null && spatializer2.isEnabled()) {
                    W3.j jVar3 = nVar.f21937h;
                    C7043f c7043f = nVar.f21938i;
                    spatializer3 = jVar3.f24737a;
                    if (spatializer3 == null && jVar3.f24738b && spatializer3.isAvailable() && (spatializer4 = jVar3.f24737a) != null && spatializer4.isEnabled()) {
                        boolean zEquals = Objects.equals(str, MimeTypes.AUDIO_E_AC3_JOC);
                        int i11 = rVar.f86885G;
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
                        int iR = d0.r(i11);
                        if (iR == 0) {
                            C1005x.b("canBeSpatialized() channelMask: CHANNEL_INVALID format: " + rVar);
                            zCanBeSpatialized = false;
                        } else {
                            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iR);
                            int i12 = rVar.f86886H;
                            if (i12 != -1) {
                                channelMask.setSampleRate(i12);
                            }
                            Spatializer spatializer5 = jVar3.f24737a;
                            spatializer5.getClass();
                            zCanBeSpatialized = W3.h.a(spatializer5).canBeSpatialized(c7043f.c(), channelMask.build());
                            C1005x.b("canBeSpatialized() " + zCanBeSpatialized + " format: " + rVar);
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
                    if (Build.VERSION.SDK_INT >= 32 && (jVar2 = nVar.f21937h) != null && jVar2.f24738b) {
                    }
                default:
                    if (Build.VERSION.SDK_INT >= 32) {
                        W3.j jVar4 = nVar.f21937h;
                        C7043f c7043f2 = nVar.f21938i;
                        spatializer3 = jVar4.f24737a;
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
