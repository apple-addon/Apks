package p389Sb;

import android.os.Handler;
import com.apple.android.music.download.controller.C12357a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p436Uj.C6877d;
import p753lh.C20390b;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: Sb.r5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6135r5 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6072i5 f20706a;

    public C6135r5(C6072i5 c6072i5) {
        this.f20706a = c6072i5;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C6072i5 c6072i5 = this.f20706a;
        c6072i5.f20479e.setValue(null);
        C6093l5 c6093l5 = c6072i5.f20480f;
        if (c6093l5 != null) {
            C12357a.m16325u(c6093l5);
        }
        c6072i5.f20480f = null;
        Handler handler = c6072i5.f20487m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        c6072i5.f20487m = null;
        C4059J0 c4059j0 = c6072i5.f20485k;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        c6072i5.f20485k = null;
        C4059J0 c4059j1 = c6072i5.f20486l;
        if (c4059j1 != null) {
            c4059j1.mo6132a(null);
        }
        c6072i5.f20486l = null;
        try {
            if (C20390b.m26863b().m26866e(c6072i5)) {
                C20390b.m26863b().m26873l(c6072i5);
            }
        } catch (Exception unused) {
        } finally {
            c6072i5.f20481g = false;
        }
        C4059J0 c4059j2 = c6072i5.f20484j;
        if (c4059j2 != null) {
            c4059j2.mo6132a(null);
        }
        c6072i5.f20484j = null;
        C6877d c6877d = c6072i5.f20483i;
        if (c6877d != null) {
            C4054H.m6145d(c6877d, null);
        }
        c6072i5.f20483i = null;
    }
}
