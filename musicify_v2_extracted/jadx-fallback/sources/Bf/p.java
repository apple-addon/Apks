package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends Bf.o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1420g;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.view.ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bf.p f1421a;

        public a(Bf.p r1) {
                r0 = this;
                r0.f1421a = r1
                r0.<init>()
                return
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r8, android.graphics.Outline r9) {
                r7 = this;
                Bf.p r7 = r7.f1421a
                Bf.j r8 = r7.f1416c
                if (r8 == 0) goto L22
                android.graphics.RectF r8 = r7.f1417d
                boolean r8 = r8.isEmpty()
                if (r8 != 0) goto L22
                android.graphics.RectF r8 = r7.f1417d
                float r0 = r8.left
                int r2 = (int) r0
                float r0 = r8.top
                int r3 = (int) r0
                float r0 = r8.right
                int r4 = (int) r0
                float r8 = r8.bottom
                int r5 = (int) r8
                float r6 = r7.f1420g
                r1 = r9
                r1.setRoundRect(r2, r3, r4, r5, r6)
            L22:
                return
        }
    }

    public p(com.google.android.material.navigation.NavigationView r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f1419f = r0
            r0 = 0
            r1.f1420g = r0
            r1.d(r2)
            return
    }

    private void d(android.view.View r2) {
            r1 = this;
            Bf.p$a r0 = new Bf.p$a
            r0.<init>(r1)
            r2.setOutlineProvider(r0)
            return
    }

    @Override // Bf.o
    public final void a(com.google.android.material.navigation.NavigationView r10) {
            r9 = this;
            Bf.j r0 = r9.f1416c
            r1 = 0
            if (r0 == 0) goto L11
            android.graphics.RectF r2 = r9.f1417d
            if (r2 != 0) goto La
            goto L11
        La:
            Bf.c r0 = r0.f1353f
            float r0 = r0.a(r2)
            goto L12
        L11:
            r0 = r1
        L12:
            r9.f1420g = r0
            android.graphics.RectF r0 = r9.f1417d
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 != 0) goto L29
            Bf.j r0 = r9.f1416c
            if (r0 != 0) goto L22
            goto L29
        L22:
            android.graphics.RectF r3 = r9.f1417d
            boolean r0 = r0.f(r3)
            goto L2a
        L29:
            r0 = r2
        L2a:
            r3 = 1
            if (r0 != 0) goto Lf6
            android.graphics.RectF r0 = r9.f1417d
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf7
            Bf.j r0 = r9.f1416c
            if (r0 == 0) goto Lf7
            boolean r4 = r9.f1415b
            if (r4 == 0) goto Lf7
            android.graphics.RectF r4 = r9.f1417d
            boolean r0 = r0.f(r4)
            if (r0 != 0) goto Lf7
            Bf.j r0 = r9.f1416c
            Bf.d r4 = r0.f1348a
            boolean r4 = r4 instanceof Bf.i
            if (r4 == 0) goto Lf7
            Bf.d r4 = r0.f1349b
            boolean r4 = r4 instanceof Bf.i
            if (r4 == 0) goto Lf7
            Bf.d r4 = r0.f1351d
            boolean r4 = r4 instanceof Bf.i
            if (r4 == 0) goto Lf7
            Bf.d r4 = r0.f1350c
            boolean r4 = r4 instanceof Bf.i
            if (r4 == 0) goto Lf7
            android.graphics.RectF r4 = r9.f1417d
            Bf.c r0 = r0.f1352e
            float r0 = r0.a(r4)
            Bf.j r4 = r9.f1416c
            Bf.c r4 = r4.f1353f
            android.graphics.RectF r5 = r9.f1417d
            float r4 = r4.a(r5)
            Bf.j r5 = r9.f1416c
            Bf.c r5 = r5.f1355h
            android.graphics.RectF r6 = r9.f1417d
            float r5 = r5.a(r6)
            Bf.j r6 = r9.f1416c
            Bf.c r6 = r6.f1354g
            android.graphics.RectF r7 = r9.f1417d
            float r6 = r6.a(r7)
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 != 0) goto La2
            int r8 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r8 != 0) goto La2
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto La2
            android.graphics.RectF r0 = r9.f1417d
            float r1 = r0.left
            float r1 = r1 - r4
            float r2 = r0.top
            float r5 = r0.right
            float r6 = r0.bottom
            r0.set(r1, r2, r5, r6)
            r9.f1420g = r4
            goto Lf6
        La2:
            if (r7 != 0) goto Lbd
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto Lbd
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 != 0) goto Lbd
            android.graphics.RectF r0 = r9.f1417d
            float r1 = r0.left
            float r2 = r0.top
            float r2 = r2 - r5
            float r4 = r0.right
            float r6 = r0.bottom
            r0.set(r1, r2, r4, r6)
            r9.f1420g = r5
            goto Lf6
        Lbd:
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto Lda
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 != 0) goto Lda
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 != 0) goto Lda
            android.graphics.RectF r1 = r9.f1417d
            float r2 = r1.left
            float r4 = r1.top
            float r5 = r1.right
            float r5 = r5 + r0
            float r6 = r1.bottom
            r1.set(r2, r4, r5, r6)
            r9.f1420g = r0
            goto Lf6
        Lda:
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto Lf7
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto Lf7
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 != 0) goto Lf7
            android.graphics.RectF r1 = r9.f1417d
            float r2 = r1.left
            float r4 = r1.top
            float r5 = r1.right
            float r6 = r1.bottom
            float r6 = r6 + r0
            r1.set(r2, r4, r5, r6)
            r9.f1420g = r0
        Lf6:
            r2 = r3
        Lf7:
            r9.f1419f = r2
            boolean r0 = r9.b()
            r0 = r0 ^ r3
            r10.setClipToOutline(r0)
            boolean r9 = r9.b()
            if (r9 == 0) goto L10b
            r10.invalidate()
            return
        L10b:
            r10.invalidateOutline()
            return
    }

    @Override // Bf.o
    public final boolean b() {
            r1 = this;
            boolean r0 = r1.f1419f
            if (r0 == 0) goto Lb
            boolean r1 = r1.f1414a
            if (r1 == 0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }
}
