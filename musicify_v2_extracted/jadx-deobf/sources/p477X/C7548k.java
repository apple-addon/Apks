package p477X;

import fi.EnumC18475a;
import kotlin.Unit;
import p194J2.C2443a;
import p212K.EnumC2970O0;
import p293O.EnumC4150D0;
import p457W.C7349r0;
import p457W.InterfaceC7343o0;
import p921w1.C24263d;

/* JADX INFO: renamed from: X.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7548k implements InterfaceC7343o0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7541d f25654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f25655b;

    public C7548k(C7541d c7541d, boolean z10) {
        this.f25654a = c7541d;
        this.f25655b = z10;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: a */
    public final int mo8774a() {
        C7541d c7541d = this.f25654a;
        return c7541d.m9985n().mo9969f() + c7541d.m9985n().mo9968d();
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: b */
    public final float mo8775b() {
        C7541d c7541d = this.f25654a;
        return C7535X.m9993a(c7541d.m9985n(), c7541d.mo9986o());
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: c */
    public final C24263d mo8776c() {
        boolean z10 = this.f25655b;
        C7541d c7541d = this.f25654a;
        return z10 ? new C24263d(c7541d.mo9986o(), 1) : new C24263d(1, c7541d.mo9986o());
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: d */
    public final Object mo8777d(int i10, C7349r0.a aVar) {
        C7541d c7541d = this.f25654a;
        c7541d.getClass();
        Object objMo4863a = c7541d.mo4863a(EnumC2970O0.Default, new C7533V(c7541d, i10, null), aVar);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objMo4863a != enumC18475a) {
            objMo4863a = Unit.f64582a;
        }
        return objMo4863a == enumC18475a ? objMo4863a : Unit.f64582a;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: e */
    public final int mo8778e() {
        C7541d c7541d = this.f25654a;
        return (int) (c7541d.m9985n().mo9965a() == EnumC4150D0.Vertical ? c7541d.m9985n().mo9967c() & 4294967295L : c7541d.m9985n().mo9967c() >> 32);
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: f */
    public final float mo8779f() {
        return C2443a.m3840c(this.f25654a);
    }
}
