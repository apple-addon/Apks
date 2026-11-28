package Sb;

import Uj.C2505d;
import android.os.Handler;

/* JADX INFO: renamed from: Sb.r5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2276r5 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2214i5 f20444a;

    public C2276r5(C2214i5 c2214i5) {
        this.f20444a = c2214i5;
    }

    @Override // p506z0.Q
    public final void dispose() {
        C2214i5 c2214i5 = this.f20444a;
        c2214i5.f20220e.setValue(null);
        C2235l5 c2235l5 = c2214i5.f20221f;
        if (c2235l5 != null) {
            com.apple.android.music.download.controller.a.u(c2235l5);
        }
        c2214i5.f20221f = null;
        Handler handler = c2214i5.f20227m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        c2214i5.f20227m = null;
        Nj.J0 j10 = c2214i5.f20226k;
        if (j10 != null) {
            j10.a(null);
        }
        c2214i5.f20226k = null;
        Nj.J0 j11 = c2214i5.l;
        if (j11 != null) {
            j11.a(null);
        }
        c2214i5.l = null;
        try {
            if (p248lh.b.b().e(c2214i5)) {
                p248lh.b.b().l(c2214i5);
            }
        } catch (Exception unused) {
        } finally {
            c2214i5.f20222g = false;
        }
        Nj.J0 j12 = c2214i5.f20225j;
        if (j12 != null) {
            j12.a(null);
        }
        c2214i5.f20225j = null;
        C2505d c2505d = c2214i5.f20224i;
        if (c2505d != null) {
            Nj.H.d(c2505d, null);
        }
        c2214i5.f20224i = null;
    }
}
