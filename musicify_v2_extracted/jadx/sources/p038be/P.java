package p038be;

import O5.a;
import Re.RunnableC1959o2;
import Ve.l;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p146ge.AbstractBinderC5002k;
import p146ge.C4993b;
import p146ge.C4994c;
import p146ge.C4997f;
import p146ge.E;
import p245le.C5403h;
import p245le.C5404i;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends AbstractBinderC5002k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q f35929f;

    public P(Q q2) {
        Objects.requireNonNull(q2);
        this.f35929f = q2;
    }

    @Override // p146ge.l
    public final void A0(C4994c c4994c) {
        this.f35929f.g().post(new RunnableC1959o2(this, c4994c));
    }

    @Override // p146ge.l
    public final void C0(final int i10) {
        this.f35929f.g().post(new Runnable() { // from class: be.K
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                int i11 = i10;
                P p8 = this.f35918a;
                if (i11 != 0) {
                    Q q2 = p8.f35929f;
                    q2.f35938G = 1;
                    synchronized (q2.f35937F) {
                        try {
                            Iterator it = q2.f35937F.iterator();
                            while (it.hasNext()) {
                                ((k0) it.next()).b(i11);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    p8.f35929f.h();
                    return;
                }
                Q q10 = p8.f35929f;
                q10.f35938G = 3;
                q10.f35940n = true;
                q10.f35941o = true;
                synchronized (q10.f35937F) {
                    try {
                        Iterator it2 = q10.f35937F.iterator();
                        while (it2.hasNext()) {
                            ((k0) it2.next()).a();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        });
    }

    @Override // p146ge.l
    public final void D3(long j10) {
        this.f35929f.f(0, j10);
    }

    @Override // p146ge.l
    public final void I0() {
        Q.f35930H.a("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    @Override // p146ge.l
    public final void N1(int i10) {
        this.f35929f.e(i10);
    }

    @Override // p146ge.l
    public final void Q1(C3115d c3115d, String str, String str2, boolean z10) {
        Q q2 = this.f35929f;
        q2.f35947u = c3115d;
        q2.f35948v = str;
        E e10 = new E(new Status(0, null, null, null), c3115d, str, str2, z10);
        synchronized (q2.f35945s) {
            try {
                l lVar = q2.f35942p;
                if (lVar != null) {
                    lVar.b(e10);
                }
                q2.f35942p = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p146ge.l
    public final void T(String str, byte[] bArr) {
        C4993b c4993b = Q.f35930H;
        Q.f35930H.a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // p146ge.l
    public final void l3(int i10, long j10) {
        this.f35929f.f(i10, j10);
    }

    @Override // p146ge.l
    public final void m(int i10) {
        this.f35929f.k(i10);
    }

    @Override // p146ge.l
    public final void m0(final int i10) {
        this.f35929f.g().post(new Runnable() { // from class: be.O
            @Override // java.lang.Runnable
            public final void run() {
                P p8 = this.f35927a;
                Q q2 = p8.f35929f;
                q2.f35950y = -1;
                q2.f35951z = -1;
                q2.f35947u = null;
                q2.f35948v = null;
                q2.w = 0.0d;
                q2.n();
                q2.f35949x = false;
                q2.f35932A = null;
                q2.f35938G = 1;
                List list = q2.f35937F;
                int i11 = i10;
                synchronized (list) {
                    try {
                        Iterator it = q2.f35937F.iterator();
                        while (it.hasNext()) {
                            ((k0) it.next()).d(i11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Q q10 = p8.f35929f;
                q10.h();
                C5403h.a aVar = C5404i.a(q10.f62873g, q10.l, "castDeviceControllerListenerKey").f64425c;
                C5538m.i(aVar, "Key must not be null");
                q10.c(aVar, 8415);
            }
        });
    }

    @Override // p146ge.l
    public final void m2(final String str, final String str2) {
        Q.f35930H.a("Receive (type=text, ns=%s) %s", str, str2);
        this.f35929f.g().post(new Runnable() { // from class: be.N
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                C3116e.d dVar;
                P p8 = this.f35924a;
                HashMap map = p8.f35929f.f35935D;
                String str3 = str;
                synchronized (map) {
                    dVar = (C3116e.d) map.get(str3);
                }
                if (dVar != null) {
                    dVar.onMessageReceived(p8.f35929f.f35933B, str3, str2);
                } else {
                    Q.f35930H.a("Discarded message for unknown namespace '%s'", str3);
                }
            }
        });
    }

    @Override // p146ge.l
    public final void p(final int i10) {
        this.f35929f.g().post(new Runnable() { // from class: be.L
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Q q2 = this.f35920a.f35929f;
                q2.f35938G = 4;
                List list = q2.f35937F;
                int i11 = i10;
                synchronized (list) {
                    try {
                        Iterator it = q2.f35937F.iterator();
                        while (it.hasNext()) {
                            ((k0) it.next()).c(i11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    @Override // p146ge.l
    public final void q(final int i10) {
        Q q2 = this.f35929f;
        q2.e(i10);
        if (q2.f35936E != null) {
            q2.g().post(new Runnable() { // from class: be.M
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f35922a.f35929f.f35936E.onApplicationDisconnected(i10);
                }
            });
        }
    }

    @Override // p146ge.l
    public final void t0(C4997f c4997f) {
        this.f35929f.g().post(new a(3, this, c4997f, false));
    }

    @Override // p146ge.l
    public final void z1(int i10) {
        this.f35929f.e(i10);
    }
}
