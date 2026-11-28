package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p1.E.a f67786a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<E1.E, E1.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.E.a f67787a = null;

        static {
                p1.E$a r0 = new p1.E$a
                r1 = 1
                r0.<init>(r1)
                p1.E.a.f67787a = r0
                return
        }

        @Override // p308oi.l
        public final E1.E invoke(E1.E r1) {
                r0 = this;
                E1.E r1 = (E1.E) r1
                return r1
        }
    }

    static {
            p1.E$a r0 = p1.E.a.f67787a
            p312p1.E.f67786a = r0
            return
    }

    public static final boolean a(android.view.View r1, android.view.View r2) {
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L7
            goto L16
        L7:
            android.view.ViewParent r2 = r2.getParent()
        Lb:
            if (r2 == 0) goto L16
            if (r2 != r1) goto L11
            r1 = 1
            return r1
        L11:
            android.view.ViewParent r2 = r2.getParent()
            goto Lb
        L16:
            r1 = 0
            return r1
    }

    public static final float b(int r3, float[] r4, float[] r5, int r6) {
            r0 = 4
            int r3 = r3 * r0
            r1 = r4[r3]
            r2 = r5[r6]
            float r1 = r1 * r2
            int r2 = r3 + 1
            r2 = r4[r2]
            int r0 = r0 + r6
            r0 = r5[r0]
            float r2 = r2 * r0
            float r2 = r2 + r1
            int r0 = r3 + 2
            r0 = r4[r0]
            r1 = 8
            int r1 = r1 + r6
            r1 = r5[r1]
            float r0 = r0 * r1
            float r0 = r0 + r2
            int r3 = r3 + 3
            r3 = r4[r3]
            r4 = 12
            int r4 = r4 + r6
            r4 = r5[r4]
            float r3 = r3 * r4
            float r3 = r3 + r0
            return r3
    }
}
