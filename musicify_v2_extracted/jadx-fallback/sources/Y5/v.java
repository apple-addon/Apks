package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.n implements p308oi.l<Y5.b.AbstractC0289b, Y5.b.AbstractC0289b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z0.c f26786c;

    public v(Z0.c r1, Z0.c r2, Z0.c r3) {
            r0 = this;
            r0.f26784a = r1
            r0.f26785b = r2
            r0.f26786c = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final Y5.b.AbstractC0289b invoke(Y5.b.AbstractC0289b r3) {
            r2 = this;
            Y5.b$b r3 = (Y5.b.AbstractC0289b) r3
            boolean r0 = r3 instanceof Y5.b.AbstractC0289b.c
            if (r0 == 0) goto L15
            Z0.c r2 = r2.f26784a
            Y5.b$b$c r3 = (Y5.b.AbstractC0289b.c) r3
            if (r2 == 0) goto L14
            r3.getClass()
            Y5.b$b$c r3 = new Y5.b$b$c
            r3.<init>(r2)
        L14:
            return r3
        L15:
            boolean r0 = r3 instanceof Y5.b.AbstractC0289b.C0290b
            if (r0 == 0) goto L36
            Y5.b$b$b r3 = (Y5.b.AbstractC0289b.C0290b) r3
            i6.e r0 = r3.f26729b
            java.lang.Throwable r1 = r0.f59582c
            boolean r1 = r1 instanceof p178i6.j
            if (r1 == 0) goto L2d
            Z0.c r2 = r2.f26785b
            if (r2 == 0) goto L36
            Y5.b$b$b r3 = new Y5.b$b$b
            r3.<init>(r2, r0)
            return r3
        L2d:
            Z0.c r2 = r2.f26786c
            if (r2 == 0) goto L36
            Y5.b$b$b r3 = new Y5.b$b$b
            r3.<init>(r2, r0)
        L36:
            return r3
    }
}
