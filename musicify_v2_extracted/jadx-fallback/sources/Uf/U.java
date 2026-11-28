package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends Uf.AbstractC2483i<java.lang.Object, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Map.Entry f22724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uf.Y.b f22725b;

    public U(java.util.Map.Entry r1, Uf.Y.b r2) {
            r0 = this;
            r0.<init>()
            r0.f22724a = r1
            r0.f22725b = r2
            return
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r0 = this;
            java.util.Map$Entry r0 = r0.f22724a
            java.lang.Object r0 = r0.getKey()
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r2 = this;
            java.util.Map$Entry r0 = r2.f22724a
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            Uf.Y$b r2 = r2.f22725b
            java.lang.Object r2 = r2.a(r1, r0)
            return r2
    }
}
