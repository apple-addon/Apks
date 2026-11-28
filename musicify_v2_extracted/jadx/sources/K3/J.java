package K3;

import C3.d0;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f10185b;

    public J(Context context) {
        this.f10184a = context == null ? null : context.getApplicationContext();
    }

    public final C1604g a(p509z3.r rVar, C7043f c7043f) {
        boolean zBooleanValue;
        rVar.getClass();
        c7043f.getClass();
        int i10 = Build.VERSION.SDK_INT;
        int i11 = rVar.f86886H;
        if (i11 == -1) {
            return C1604g.f10342d;
        }
        Boolean bool = this.f10185b;
        boolean z10 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = this.f10184a;
            if (context != null) {
                String parameters = A3.j.a(context).getParameters("offloadVariableRateSupported");
                this.f10185b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f10185b = Boolean.FALSE;
            }
            zBooleanValue = this.f10185b.booleanValue();
        }
        String str = rVar.f86915o;
        str.getClass();
        int iC = p509z3.A.c(str, rVar.f86912k);
        if (iC == 0 || i10 < d0.q(iC)) {
            return C1604g.f10342d;
        }
        int iR = d0.r(rVar.f86885G);
        if (iR == 0) {
            return C1604g.f10342d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i11).setChannelMask(iR).setEncoding(iC).build();
            if (i10 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, c7043f.c());
                if ((directPlaybackSupport & 1) == 0) {
                    return C1604g.f10342d;
                }
                z10 = (directPlaybackSupport & 3) == 3;
                C1604g.a aVar = new C1604g.a();
                aVar.f10346a = true;
                aVar.f10347b = z10;
                aVar.f10348c = zBooleanValue;
                return aVar.a();
            }
            if (i10 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, c7043f.c())) {
                    return C1604g.f10342d;
                }
                C1604g.a aVar2 = new C1604g.a();
                aVar2.f10346a = true;
                aVar2.f10348c = zBooleanValue;
                return aVar2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, c7043f.c());
            if (playbackOffloadSupport == 0) {
                return C1604g.f10342d;
            }
            C1604g.a aVar3 = new C1604g.a();
            if (i10 > 32 && playbackOffloadSupport == 2) {
                z10 = true;
            }
            aVar3.f10346a = true;
            aVar3.f10347b = z10;
            aVar3.f10348c = zBooleanValue;
            return aVar3.a();
        } catch (IllegalArgumentException unused) {
            return C1604g.f10342d;
        }
    }
}
