package p196J4;

import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2771r0 implements C0549w.a, InterfaceC0540o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f9086a;

    public /* synthetic */ C2771r0(float f10) {
        this.f9086a = f10;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        ((C2751n4) obj).setVolume(this.f9086a);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onVolumeChanged(this.f9086a);
    }
}
