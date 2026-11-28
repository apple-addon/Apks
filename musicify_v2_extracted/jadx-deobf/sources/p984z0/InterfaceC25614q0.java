package p984z0;

/* JADX INFO: renamed from: z0.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25614q0 extends InterfaceC25557W, InterfaceC25623t0<Float> {
    @Override // p984z0.InterfaceC25557W
    /* JADX INFO: renamed from: a */
    float mo31756a();

    /* JADX INFO: renamed from: l */
    default void m31948l(float f10) {
        mo31896o(f10);
    }

    /* JADX INFO: renamed from: o */
    void mo31896o(float f10);

    @Override // p984z0.InterfaceC25623t0
    /* bridge */ /* synthetic */ default void setValue(Float f10) {
        m31948l(f10.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p984z0.InterfaceC25516D1
    default Float getValue() {
        return Float.valueOf(mo31756a());
    }
}
