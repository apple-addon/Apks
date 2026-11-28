package p228Kf;

import p267Me.C3712h;
import p267Me.C3718n;
import p452Ve.C7190F;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Kf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3303i implements InterfaceC3298d {

    /* JADX INFO: renamed from: a */
    public final C3310p f11108a;

    public C3303i(C3310p c3310p) {
        this.f11108a = c3310p;
    }

    @Override // p228Kf.InterfaceC3298d
    /* JADX INFO: renamed from: a */
    public final C7190F mo5176a(C3311q c3311q) {
        C3310p c3310p = this.f11108a;
        C3718n c3718n = c3310p.f11126c;
        if (c3718n == null) {
            return C3310p.m5199a(-2);
        }
        if (!c3310p.m5200b()) {
            return C3310p.m5199a(-6);
        }
        C7202l c7202l = new C7202l();
        c3718n.m5734a().post(new C3712h(c3718n, c7202l, c7202l, new C3305k(c3310p, c7202l, c7202l, c3311q)));
        return c7202l.f24506a;
    }

    @Override // p228Kf.InterfaceC3298d
    /* JADX INFO: renamed from: b */
    public final C7190F mo5177b(C3300f c3300f) {
        C3310p c3310p = this.f11108a;
        C3718n c3718n = c3310p.f11126c;
        if (c3718n == null) {
            return C3310p.m5199a(-2);
        }
        if (!c3310p.m5200b()) {
            return C3310p.m5199a(-6);
        }
        C7202l c7202l = new C7202l();
        c3718n.m5734a().post(new C3712h(c3718n, c7202l, c7202l, new C3304j(c3310p, c7202l, c7202l, c3300f)));
        return c7202l.f24506a;
    }
}
