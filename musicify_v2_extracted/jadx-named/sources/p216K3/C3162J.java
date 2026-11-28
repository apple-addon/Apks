package p216K3;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import p003A3.C0055j;
import p047C3.C0519d0;
import p987z3.C25700A;
import p987z3.C25727f;
import p987z3.C25739r;

/* JADX INFO: renamed from: K3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3162J {

    /* JADX INFO: renamed from: a */
    public final Context f10299a;

    /* JADX INFO: renamed from: b */
    public Boolean f10300b;

    public C3162J(Context context) {
        this.f10299a = context == null ? null : context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final C3182g m4952a(C25739r c25739r, C25727f c25727f) {
        boolean zBooleanValue;
        c25739r.getClass();
        c25727f.getClass();
        int i10 = Build.VERSION.SDK_INT;
        int i11 = c25739r.f88817H;
        if (i11 == -1) {
            return C3182g.f10461d;
        }
        Boolean bool = this.f10300b;
        boolean z10 = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = this.f10299a;
            if (context != null) {
                String parameters = C0055j.m141a(context).getParameters("offloadVariableRateSupported");
                this.f10300b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f10300b = Boolean.FALSE;
            }
            zBooleanValue = this.f10300b.booleanValue();
        }
        String str = c25739r.f88847o;
        str.getClass();
        int iM32058c = C25700A.m32058c(str, c25739r.f88843k);
        if (iM32058c == 0 || i10 < C0519d0.m1003q(iM32058c)) {
            return C3182g.f10461d;
        }
        int iM1004r = C0519d0.m1004r(c25739r.f88816G);
        if (iM1004r == 0) {
            return C3182g.f10461d;
        }
        try {
            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i11).setChannelMask(iM1004r).setEncoding(iM32058c).build();
            if (i10 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, c25727f.m32130c());
                if ((directPlaybackSupport & 1) == 0) {
                    return C3182g.f10461d;
                }
                z10 = (directPlaybackSupport & 3) == 3;
                C3182g.a aVar = new C3182g.a();
                aVar.f10465a = true;
                aVar.f10466b = z10;
                aVar.f10467c = zBooleanValue;
                return aVar.m5026a();
            }
            if (i10 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, c25727f.m32130c())) {
                    return C3182g.f10461d;
                }
                C3182g.a aVar2 = new C3182g.a();
                aVar2.f10465a = true;
                aVar2.f10467c = zBooleanValue;
                return aVar2.m5026a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, c25727f.m32130c());
            if (playbackOffloadSupport == 0) {
                return C3182g.f10461d;
            }
            C3182g.a aVar3 = new C3182g.a();
            if (i10 > 32 && playbackOffloadSupport == 2) {
                z10 = true;
            }
            aVar3.f10465a = true;
            aVar3.f10466b = z10;
            aVar3.f10467c = zBooleanValue;
            return aVar3.m5026a();
        } catch (IllegalArgumentException unused) {
            return C3182g.f10461d;
        }
    }
}
