package p196J4;

import android.os.RemoteException;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.pushnotifications.InappQueryResultAddOn;
import com.apple.android.music.settings.fragment.C14798e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p112F3.C1255m;
import p286Nd.C3982l;
import p328Pd.InterfaceC4612b;
import p533Zf.InterfaceFutureC8297q;
import p599d8.InterfaceC18065a;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2575H0 implements C0549w.a, BinderC2820z1.a, C2572G2.e, BinderC2721i4.f, InterfaceC4612b.a, InterfaceC0875g, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8209a;

    public /* synthetic */ C2575H0(Object obj) {
        this.f8209a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C14798e c14798e = (C14798e) this.f8209a;
        c14798e.f50552g.m5112t((AbstractC10525l) obj, 6);
        c14798e.m18973u1();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        return ((InappQueryResultAddOn) this.f8209a).lambda$performAddOn$0((InterfaceC18065a) obj);
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4299h(i10, (InterfaceC25705F.a) this.f8209a);
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        ((C3982l) this.f8209a).f13586i.mo6804a();
        return null;
    }

    @Override // p196J4.BinderC2820z1.a
    /* JADX INFO: renamed from: f */
    public void mo3987f(C2694e1 c2694e1) {
        if (c2694e1.mo4184k() && c2694e1.f8602k.isEmpty()) {
            C2793u4 c2793u4 = c2694e1.f8608q.f8901c;
            long j10 = c2793u4.f9162c;
            C2793u4 c2793u5 = (C2793u4) this.f8209a;
            if (j10 >= c2793u5.f9162c || !C2733k4.m4485a(c2793u5, c2793u4)) {
                return;
            }
            c2694e1.f8608q = c2694e1.f8608q.m4509j(c2793u5);
        }
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, final C2767q2.e eVar, final int i10) {
        return BinderC2721i4.m4386j1((C2677b2) c2572g2, eVar, i10, (BinderC2721i4.f) this.f8209a, new InterfaceC0540o() { // from class: J4.Z3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p047C3.InterfaceC0540o
            public final void accept(Object obj) {
                C2788u<?> c2788uM4646b;
                C2767q2.e eVar2 = eVar;
                int i11 = i10;
                try {
                    c2788uM4646b = (C2788u) ((InterfaceFutureC8297q) obj).get();
                    C1255m.m2207u(c2788uM4646b, "LibraryResult must not be null");
                } catch (InterruptedException | ExecutionException e10) {
                    C0550x.m1063h("Library operation failed", e10);
                    c2788uM4646b = C2788u.m4646b(-1);
                } catch (CancellationException e11) {
                    C0550x.m1063h("Library operation cancelled", e11);
                    c2788uM4646b = C2788u.m4646b(1);
                }
                try {
                    C2767q2.d dVar = eVar2.f9068d;
                    dVar.getClass();
                    dVar.mo4455k(i11, c2788uM4646b);
                } catch (RemoteException e12) {
                    C0550x.m1063h("Failed to send result to browser " + eVar2, e12);
                }
            }
        });
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlaybackParametersChanged(((C2745m4) this.f8209a).f8905g);
    }
}
