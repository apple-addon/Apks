package be;

import com.google.android.gms.common.api.Status;
import ge.AbstractBinderC18741k;
import ge.C18724E;
import ge.C18732b;
import ge.C18733c;
import ge.C18736f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import ne.C20856m;
import p299O5.RunnableC4394a;
import p371Re.RunnableC5329o2;
import p452Ve.C7202l;
import p750le.C20366h;
import p750le.C20368i;

/* JADX INFO: renamed from: be.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC9968P extends AbstractBinderC18741k {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9969Q f36484f;

    public BinderC9968P(C9969Q c9969q) {
        Objects.requireNonNull(c9969q);
        this.f36484f = c9969q;
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: A0 */
    public final void mo14203A0(C18733c c18733c) {
        this.f36484f.m14220g().post(new RunnableC5329o2(this, c18733c));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: C0 */
    public final void mo14204C0(final int i10) {
        this.f36484f.m14220g().post(new Runnable() { // from class: be.K
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                int i11 = i10;
                BinderC9968P binderC9968P = this.f36473a;
                if (i11 != 0) {
                    C9969Q c9969q = binderC9968P.f36484f;
                    c9969q.f36493G = 1;
                    synchronized (c9969q.f36492F) {
                        try {
                            Iterator it = c9969q.f36492F.iterator();
                            while (it.hasNext()) {
                                ((C9999k0) it.next()).mo14241b(i11);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    binderC9968P.f36484f.m14221h();
                    return;
                }
                C9969Q c9969q2 = binderC9968P.f36484f;
                c9969q2.f36493G = 3;
                c9969q2.f36496n = true;
                c9969q2.f36497o = true;
                synchronized (c9969q2.f36492F) {
                    try {
                        Iterator it2 = c9969q2.f36492F.iterator();
                        while (it2.hasNext()) {
                            ((C9999k0) it2.next()).mo14240a();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        });
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: D3 */
    public final void mo14205D3(long j10) {
        this.f36484f.m14219f(0, j10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: I0 */
    public final void mo14206I0() {
        C9969Q.f36485H.m24856a("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: N1 */
    public final void mo14207N1(int i10) {
        this.f36484f.m14218e(i10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: Q1 */
    public final void mo14208Q1(C9984d c9984d, String str, String str2, boolean z10) {
        C9969Q c9969q = this.f36484f;
        c9969q.f36503u = c9984d;
        c9969q.f36504v = str;
        C18724E c18724e = new C18724E(new Status(0, null, null, null), c9984d, str, str2, z10);
        synchronized (c9969q.f36501s) {
            try {
                C7202l c7202l = c9969q.f36498p;
                if (c7202l != null) {
                    c7202l.m9686b(c18724e);
                }
                c9969q.f36498p = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: T */
    public final void mo14209T(String str, byte[] bArr) {
        C18732b c18732b = C9969Q.f36485H;
        C9969Q.f36485H.m24856a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: l3 */
    public final void mo14210l3(int i10, long j10) {
        this.f36484f.m14219f(i10, j10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m */
    public final void mo14211m(int i10) {
        this.f36484f.m14224k(i10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m0 */
    public final void mo14212m0(final int i10) {
        this.f36484f.m14220g().post(new Runnable() { // from class: be.O
            @Override // java.lang.Runnable
            public final void run() {
                BinderC9968P binderC9968P = this.f36482a;
                C9969Q c9969q = binderC9968P.f36484f;
                c9969q.f36507y = -1;
                c9969q.f36508z = -1;
                c9969q.f36503u = null;
                c9969q.f36504v = null;
                c9969q.f36505w = 0.0d;
                c9969q.m14227n();
                c9969q.f36506x = false;
                c9969q.f36487A = null;
                c9969q.f36493G = 1;
                List list = c9969q.f36492F;
                int i11 = i10;
                synchronized (list) {
                    try {
                        Iterator it = c9969q.f36492F.iterator();
                        while (it.hasNext()) {
                            ((C9999k0) it.next()).mo14243d(i11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C9969Q c9969q2 = binderC9968P.f36484f;
                c9969q2.m14221h();
                C20366h.a aVar = C20368i.m26840a(c9969q2.f64489g, c9969q2.f36494l, "castDeviceControllerListenerKey").f66069c;
                C20856m.m27428i(aVar, "Key must not be null");
                c9969q2.m26403c(aVar, 8415);
            }
        });
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m2 */
    public final void mo14213m2(final String str, final String str2) {
        C9969Q.f36485H.m24856a("Receive (type=text, ns=%s) %s", str, str2);
        this.f36484f.m14220g().post(new Runnable() { // from class: be.N
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                C9986e.d dVar;
                BinderC9968P binderC9968P = this.f36479a;
                HashMap map = binderC9968P.f36484f.f36490D;
                String str3 = str;
                synchronized (map) {
                    dVar = (C9986e.d) map.get(str3);
                }
                if (dVar != null) {
                    dVar.onMessageReceived(binderC9968P.f36484f.f36488B, str3, str2);
                } else {
                    C9969Q.f36485H.m24856a("Discarded message for unknown namespace '%s'", str3);
                }
            }
        });
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: p */
    public final void mo14214p(final int i10) {
        this.f36484f.m14220g().post(new Runnable() { // from class: be.L
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                C9969Q c9969q = this.f36475a.f36484f;
                c9969q.f36493G = 4;
                List list = c9969q.f36492F;
                int i11 = i10;
                synchronized (list) {
                    try {
                        Iterator it = c9969q.f36492F.iterator();
                        while (it.hasNext()) {
                            ((C9999k0) it.next()).mo14242c(i11);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: q */
    public final void mo14215q(final int i10) {
        C9969Q c9969q = this.f36484f;
        c9969q.m14218e(i10);
        if (c9969q.f36491E != null) {
            c9969q.m14220g().post(new Runnable() { // from class: be.M
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f36477a.f36484f.f36491E.onApplicationDisconnected(i10);
                }
            });
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: t0 */
    public final void mo14216t0(C18736f c18736f) {
        this.f36484f.m14220g().post(new RunnableC4394a(3, this, c18736f, false));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: z1 */
    public final void mo14217z1(int i10) {
        this.f36484f.m14218e(i10);
    }
}
