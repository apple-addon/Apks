package p095E7;

import com.apple.android.music.library3.C12947Q0;
import p116F7.C1335r;
import p116F7.C1342y;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p355Qj.C4873k0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p890u3.C23408a;

/* JADX INFO: renamed from: E7.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1021r {

    /* JADX INFO: renamed from: a */
    public final C23408a f3250a;

    /* JADX INFO: renamed from: b */
    public final C1342y f3251b;

    /* JADX INFO: renamed from: c */
    public final C1335r f3252c;

    /* JADX INFO: renamed from: d */
    public final C4881o0 f3253d;

    /* JADX INFO: renamed from: e */
    public final C4873k0 f3254e;

    /* JADX INFO: renamed from: f */
    public C4059J0 f3255f;

    public C1021r(C23408a c23408a, C1342y c1342y, C1335r c1335r) {
        this.f3250a = c23408a;
        this.f3251b = c1342y;
        this.f3252c = c1335r;
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 1, null, 4);
        this.f3253d = c4881o0M7125b;
        this.f3254e = C12947Q0.m16675e(c4881o0M7125b);
    }

    /* JADX INFO: renamed from: a */
    public final C4059J0 m1736a() {
        C4059J0 c4059j0 = this.f3255f;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        C4059J0 c4059j0M6221c = C4101g.m6221c(this.f3250a, null, null, new C1019p(this, null), 3);
        this.f3255f = c4059j0M6221c;
        return c4059j0M6221c;
    }
}
