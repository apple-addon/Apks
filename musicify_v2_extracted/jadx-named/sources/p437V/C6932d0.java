package p437V;

import fi.EnumC18475a;
import kotlin.Unit;
import p212K.EnumC2970O0;
import p234L0.C3428u;
import p293O.EnumC4150D0;
import p457W.C7349r0;
import p457W.InterfaceC7343o0;
import p921w1.C24263d;

/* JADX INFO: renamed from: V.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6932d0 implements InterfaceC7343o0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6924Z f23418a;

    public C6932d0(C6924Z c6924z) {
        this.f23418a = c6924z;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: a */
    public final int mo8774a() {
        C6924Z c6924z = this.f23418a;
        return c6924z.m9318i().mo9284f() + c6924z.m9318i().mo9283d();
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: b */
    public final float mo8775b() {
        C6924Z c6924z = this.f23418a;
        int iM9316g = c6924z.m9316g();
        int iM9317h = c6924z.m9317h();
        return c6924z.mo4866d() ? (iM9316g * 500) + iM9317h + 100 : (iM9316g * 500) + iM9317h;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: c */
    public final C24263d mo8776c() {
        return new C24263d(-1, -1);
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: d */
    public final Object mo8777d(int i10, C7349r0.a aVar) {
        C3428u c3428u = C6924Z.f23375w;
        C6924Z c6924z = this.f23418a;
        c6924z.getClass();
        Object objMo4863a = c6924z.mo4863a(EnumC2970O0.Default, new C6926a0(c6924z, i10, null), aVar);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objMo4863a != enumC18475a) {
            objMo4863a = Unit.f64582a;
        }
        return objMo4863a == enumC18475a ? objMo4863a : Unit.f64582a;
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: e */
    public final int mo8778e() {
        C6924Z c6924z = this.f23418a;
        return (int) (c6924z.m9318i().mo9280a() == EnumC4150D0.Vertical ? c6924z.m9318i().mo9282c() & 4294967295L : c6924z.m9318i().mo9282c() >> 32);
    }

    @Override // p457W.InterfaceC7343o0
    /* JADX INFO: renamed from: f */
    public final float mo8779f() {
        C6924Z c6924z = this.f23418a;
        return (c6924z.m9316g() * 500) + c6924z.m9317h();
    }
}
