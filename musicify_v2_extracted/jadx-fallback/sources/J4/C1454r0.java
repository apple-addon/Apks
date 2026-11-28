package J4;

/* JADX INFO: renamed from: J4.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1454r0 implements C3.C1004w.a, C3.InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f8978a;

    public /* synthetic */ C1454r0(float r1) {
            r0 = this;
            r0.f8978a = r1
            r0.<init>()
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            float r0 = r0.f8978a
            r1.setVolume(r0)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            float r0 = r0.f8978a
            r1.onVolumeChanged(r0)
            return
    }
}
