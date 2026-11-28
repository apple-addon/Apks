package p196J4;

import p047C3.C0549w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2699f0 implements C0549w.a, C2672a3.g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8661a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8662b;

    public /* synthetic */ C2699f0(Object obj, int i10) {
        this.f8662b = obj;
        this.f8661a = i10;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f8662b).f8482f.f8187t.setRepeatMode(C2782t.m4636s(this.f8661a));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onDeviceVolumeChanged(this.f8661a, ((C2694e1) this.f8662b).f8608q.f8919u);
    }
}
