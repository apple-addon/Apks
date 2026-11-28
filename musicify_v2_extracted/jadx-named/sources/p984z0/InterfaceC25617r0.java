package p984z0;

/* JADX INFO: renamed from: z0.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25617r0 extends InterfaceC25623t0<Integer>, InterfaceC25516D1<Integer> {
    /* JADX INFO: renamed from: f */
    void mo31949f(int i10);

    /* JADX INFO: renamed from: k */
    default void m31951k(int i10) {
        mo31949f(i10);
    }

    /* JADX INFO: renamed from: p */
    int mo31950p();

    @Override // p984z0.InterfaceC25623t0
    /* bridge */ /* synthetic */ default void setValue(Integer num) {
        m31951k(num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p984z0.InterfaceC25516D1
    default Integer getValue() {
        return Integer.valueOf(mo31950p());
    }
}
