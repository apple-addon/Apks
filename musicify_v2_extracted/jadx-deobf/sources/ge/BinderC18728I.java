package ge;

import be.C9984d;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import java.util.concurrent.atomic.AtomicReference;
import ne.HandlerC20823Q;
import p371Re.RunnableC5195Q1;

/* JADX INFO: renamed from: ge.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC18728I extends AbstractBinderC18741k {

    /* JADX INFO: renamed from: f */
    public final AtomicReference f60297f;

    /* JADX INFO: renamed from: g */
    public final HandlerC16861s0 f60298g;

    public BinderC18728I(C18729J c18729j) {
        this.f60297f = new AtomicReference(c18729j);
        this.f60298g = new HandlerC16861s0(c18729j.f67608d);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: A0 */
    public final void mo14203A0(C18733c c18733c) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        C18729J.f60300y0.m24856a("onApplicationStatusChanged", new Object[0]);
        this.f60298g.post(new RunnableC18726G(this, c18729j, c18733c));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: D3 */
    public final void mo14205D3(long j10) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        c18729j.m24847J(0, j10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: I0 */
    public final void mo14206I0() {
        C18729J.f60300y0.m24856a("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: N1 */
    public final void mo14207N1(int i10) {
        if (((C18729J) this.f60297f.get()) == null) {
            return;
        }
        synchronized (C18729J.f60299A0) {
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: Q1 */
    public final void mo14208Q1(C9984d c9984d, String str, String str2, boolean z10) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        c18729j.f60302f0 = c9984d;
        c18729j.f60317u0 = c9984d.f36535a;
        c18729j.f60318v0 = str2;
        c18729j.f60309m0 = str;
        synchronized (C18729J.f60301z0) {
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: T */
    public final void mo14209T(String str, byte[] bArr) {
        if (((C18729J) this.f60297f.get()) == null) {
            return;
        }
        C18732b c18732b = C18729J.f60300y0;
        C18729J.f60300y0.m24856a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: l3 */
    public final void mo14210l3(int i10, long j10) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        c18729j.m24847J(i10, j10);
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m */
    public final void mo14211m(int i10) {
        if (((C18729J) this.f60297f.get()) == null) {
            return;
        }
        synchronized (C18729J.f60301z0) {
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m0 */
    public final void mo14212m0(int i10) {
        C18729J c18729j = null;
        C18729J c18729j2 = (C18729J) this.f60297f.getAndSet(null);
        if (c18729j2 != null) {
            c18729j2.f60315s0 = -1;
            c18729j2.f60316t0 = -1;
            c18729j2.f60302f0 = null;
            c18729j2.f60309m0 = null;
            c18729j2.f60313q0 = 0.0d;
            c18729j2.m24846I();
            c18729j2.f60310n0 = false;
            c18729j2.f60314r0 = null;
            c18729j = c18729j2;
        }
        if (c18729j == null) {
            return;
        }
        C18729J.f60300y0.m24856a("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i10));
        if (i10 != 0) {
            int i11 = c18729j.f67605a0.get();
            HandlerC20823Q handlerC20823Q = c18729j.f67611g;
            handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(6, i11, 2));
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: m2 */
    public final void mo14213m2(String str, String str2) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        C18729J.f60300y0.m24856a("Receive (type=text, ns=%s) %s", str, str2);
        this.f60298g.post(new RunnableC18727H(this, c18729j, str, str2));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: q */
    public final void mo14215q(int i10) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        c18729j.f60317u0 = null;
        c18729j.f60318v0 = null;
        synchronized (C18729J.f60299A0) {
        }
        if (c18729j.f60304h0 != null) {
            this.f60298g.post(new RunnableC18725F(this, c18729j, i10));
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: t0 */
    public final void mo14216t0(C18736f c18736f) {
        C18729J c18729j = (C18729J) this.f60297f.get();
        if (c18729j == null) {
            return;
        }
        C18729J.f60300y0.m24856a("onDeviceStatusChanged", new Object[0]);
        this.f60298g.post(new RunnableC5195Q1(this, c18729j, c18736f));
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: z1 */
    public final void mo14217z1(int i10) {
        if (((C18729J) this.f60297f.get()) == null) {
            return;
        }
        synchronized (C18729J.f60299A0) {
        }
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: C0 */
    public final void mo14204C0(int i10) {
    }

    @Override // ge.InterfaceC18742l
    /* JADX INFO: renamed from: p */
    public final void mo14214p(int i10) {
    }
}
