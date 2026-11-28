package J4;

import C3.C1004w;
import C3.InterfaceC0997o;

/* JADX INFO: renamed from: J4.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1454r0 implements C1004w.a, InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f8978a;

    public /* synthetic */ C1454r0(float f10) {
        this.f8978a = f10;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        ((n4) obj).setVolume(this.f8978a);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onVolumeChanged(this.f8978a);
    }
}
