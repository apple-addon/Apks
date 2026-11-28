package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends Ki.x implements Ui.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ki.G f11220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.annotation.Annotation[] f11221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f11222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11223d;

    public I(Ki.G r2, java.lang.annotation.Annotation[] r3, java.lang.String r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "reflectAnnotations"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f11220a = r2
            r1.f11221b = r3
            r1.f11222c = r4
            r1.f11223d = r5
            return
    }

    @Override // Ui.z
    public final boolean d() {
            r0 = this;
            boolean r0 = r0.f11223d
            return r0
    }

    @Override // Ui.d
    public final java.util.Collection getAnnotations() {
            r0 = this;
            java.lang.annotation.Annotation[] r0 = r0.f11221b
            java.util.ArrayList r0 = B3.h.k(r0)
            return r0
    }

    @Override // Ui.z
    public final p087dj.f getName() {
            r0 = this;
            java.lang.String r0 = r0.f11222c
            if (r0 == 0) goto L9
            dj.f r0 = p087dj.f.n(r0)
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // Ui.z
    public final Ui.w getType() {
            r0 = this;
            Ki.G r0 = r0.f11220a
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ki.I> r1 = Ki.I.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            boolean r1 = r3.f11223d
            if (r1 == 0) goto L13
            java.lang.String r1 = "vararg "
            goto L15
        L13:
            java.lang.String r1 = ""
        L15:
            r0.append(r1)
            dj.f r1 = r3.getName()
            r0.append(r1)
            r0.append(r2)
            Ki.G r3 = r3.f11220a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.annotation.Annotation[] r1 = r1.f11221b
            Ki.g r1 = B3.h.j(r1, r2)
            return r1
    }
}
