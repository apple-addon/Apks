package Ki;

/* JADX INFO: renamed from: Ki.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1637j extends Ki.AbstractC1635h implements Ui.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object[] f11247b;

    public C1637j(p087dj.f r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f11247b = r2
            return
    }

    @Override // Ui.e
    public final java.util.ArrayList b() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.lang.Object[] r6 = r6.f11247b
            int r1 = r6.length
            r0.<init>(r1)
            int r1 = r6.length
            r2 = 0
        La:
            if (r2 >= r1) goto L57
            r3 = r6[r2]
            kotlin.jvm.internal.l.d(r3)
            java.lang.Class r4 = r3.getClass()
            java.util.List<vi.d<? extends java.lang.Object>> r5 = Ki.C1633f.f11240a
            java.lang.Class<java.lang.Enum> r5 = java.lang.Enum.class
            boolean r4 = r5.isAssignableFrom(r4)
            r5 = 0
            if (r4 == 0) goto L28
            Ki.y r4 = new Ki.y
            java.lang.Enum r3 = (java.lang.Enum) r3
            r4.<init>(r5, r3)
            goto L51
        L28:
            boolean r4 = r3 instanceof java.lang.annotation.Annotation
            if (r4 == 0) goto L34
            Ki.i r4 = new Ki.i
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            r4.<init>(r5, r3)
            goto L51
        L34:
            boolean r4 = r3 instanceof java.lang.Object[]
            if (r4 == 0) goto L40
            Ki.j r4 = new Ki.j
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r4.<init>(r5, r3)
            goto L51
        L40:
            boolean r4 = r3 instanceof java.lang.Class
            if (r4 == 0) goto L4c
            Ki.u r4 = new Ki.u
            java.lang.Class r3 = (java.lang.Class) r3
            r4.<init>(r5, r3)
            goto L51
        L4c:
            Ki.A r4 = new Ki.A
            r4.<init>(r5, r3)
        L51:
            r0.add(r4)
            int r2 = r2 + 1
            goto La
        L57:
            return r0
    }
}
