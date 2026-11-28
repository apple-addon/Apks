package p195J3;

import android.os.RemoteException;
import com.apple.android.music.common.C11557O;
import com.apple.android.music.common.EnumC11551N;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2694e1;
import p196J4.C2698f;
import p196J4.C2745m4;
import p196J4.C2767q2;
import p196J4.InterfaceC2770r;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p434Uf.AbstractC6765E;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p734kb.C19896j;
import p987z3.AbstractC25706G;
import p987z3.C25721W;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2513n implements C0549w.a, C2694e1.c, C2572G2.e, BinderC2721i4.f, InterfaceC0873e, InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8058a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8059b;

    public /* synthetic */ C2513n(InterfaceC2489b.a aVar, C25721W c25721w) {
        this.f8058a = 0;
        this.f8059b = c25721w;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C11557O c11557o = (C11557O) obj;
        ((EnumC11551N) this.f8059b).getClass();
        c11557o.f41786d.getId();
        c11557o.f41786d.getTitle();
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4295a(i10, (AbstractC6765E) this.f8059b);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4417U(((C2694e1) this.f8059b).f8594c, i10);
    }

    @Override // p196J4.BinderC2721i4.f
    /* JADX INFO: renamed from: g */
    public Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i10) {
        Object obj = ((C2698f) this.f8059b).f8650j;
        obj.getClass();
        C2767q2.e eVarM4235z = c2572g2.m4235z(eVar);
        return c2572g2.f8172e.mo4599e(c2572g2.f8178k, eVarM4235z, (AbstractC25706G) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f8058a) {
            case 0:
                C25721W c25721w = (C25721W) this.f8059b;
                ((InterfaceC2489b) obj).onVideoSizeChanged(c25721w);
                int i10 = c25721w.f88618a;
                break;
            default:
                ((InterfaceC25705F.c) obj).onCues(((C2745m4) this.f8059b).f8916r);
                break;
        }
    }

    @Override // p1000zh.InterfaceC25930p
    public void subscribe(InterfaceC25928n interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C19896j((C3747a.a) interfaceC25928n, (String) this.f8059b, null), 3);
    }

    public /* synthetic */ C2513n(Object obj, int i10) {
        this.f8058a = i10;
        this.f8059b = obj;
    }
}
