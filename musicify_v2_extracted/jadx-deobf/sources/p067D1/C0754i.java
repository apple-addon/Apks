package p067D1;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.Unit;
import p040Bi.C0414e;
import p152H1.C1874j;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p625ei.C18311f;
import p902ui.C23539j;

/* JADX INFO: renamed from: D1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0754i implements AbstractC0751f.a {

    /* JADX INFO: renamed from: a */
    public final C0414e f2505a;

    /* JADX INFO: renamed from: b */
    public final C0746a f2506b;

    /* JADX INFO: renamed from: c */
    public final C0771z f2507c;

    /* JADX INFO: renamed from: d */
    public final C0758m f2508d;

    /* JADX INFO: renamed from: e */
    public final C0765t f2509e;

    public C0754i(C0414e c0414e, C0746a c0746a) {
        C0771z c0771z = C0755j.f2510a;
        C0771z c0771z2 = C0755j.f2510a;
        C18311f c18311f = C18311f.f58862a;
        C0758m c0758m = new C0758m();
        C4054H.m6142a(C0758m.f2511a.plus(C1874j.f6048a).plus(c18311f).plus(new C4063L0(null)));
        C0765t c0765t = new C0765t();
        this.f2505a = c0414e;
        this.f2506b = c0746a;
        this.f2507c = c0771z;
        this.f2508d = c0758m;
        this.f2509e = c0765t;
        new C0752g(this, 0);
    }

    @Override // p067D1.AbstractC0751f.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0745A mo1387a(AbstractC0751f abstractC0751f, C0761p c0761p, int i10, int i11) {
        C0746a c0746a = this.f2506b;
        c0746a.getClass();
        int i12 = c0746a.f2493a;
        C0761p c0761p2 = (i12 == 0 || i12 == Integer.MAX_VALUE) ? c0761p : new C0761p(C23539j.m29860h(c0761p.f2520a + i12, 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        this.f2505a.getClass();
        return m1388b(new C0769x(abstractC0751f, c0761p2, i10, i11, null));
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC0745A m1388b(C0769x c0769x) {
        C0771z c0771z = this.f2507c;
        int i10 = 0;
        C0753h c0753h = new C0753h(this, i10, c0769x);
        synchronized (c0771z.f2536a) {
            InterfaceC0745A interfaceC0745AM2135c = c0771z.f2537b.m2135c(c0769x);
            if (interfaceC0745AM2135c != null) {
                if (interfaceC0745AM2135c.mo1358c()) {
                    return interfaceC0745AM2135c;
                }
                c0771z.f2537b.m2137e(c0769x);
            }
            try {
                InterfaceC0745A interfaceC0745A = (InterfaceC0745A) c0753h.invoke(new C0770y(c0771z, i10, c0769x));
                synchronized (c0771z.f2536a) {
                    try {
                        if (c0771z.f2537b.m2135c(c0769x) == null && interfaceC0745A.mo1358c()) {
                            c0771z.f2537b.m2136d(c0769x, interfaceC0745A);
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return interfaceC0745A;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}
