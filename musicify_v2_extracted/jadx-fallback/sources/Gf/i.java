package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i extends Bf.g {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f5420b0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Gf.i.a f5421a0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Bf.g.b {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final android.graphics.RectF f5422s;

        public a(Bf.j r1, android.graphics.RectF r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f5422s = r2
                return
        }

        public a(Gf.i.a r1) {
                r0 = this;
                r0.<init>(r1)
                android.graphics.RectF r1 = r1.f5422s
                r0.f5422s = r1
                return
        }

        @Override // Bf.g.b, android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r1 = this;
                Gf.i$b r0 = new Gf.i$b
                r0.<init>(r1)
                r0.f5421a0 = r1
                r0.invalidateSelf()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.TargetApi(18)
    public static class b extends Gf.i {
        @Override // Bf.g
        public final void f(android.graphics.Canvas r2) {
                r1 = this;
                Gf.i$a r0 = r1.f5421a0
                android.graphics.RectF r0 = r0.f5422s
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le
                super.f(r2)
                return
            Le:
                r2.save()
                Gf.i$a r0 = r1.f5421a0
                android.graphics.RectF r0 = r0.f5422s
                r2.clipOutRect(r0)
                super.f(r2)
                r2.restore()
                return
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable mutate() {
            r2 = this;
            Gf.i$a r0 = new Gf.i$a
            Gf.i$a r1 = r2.f5421a0
            r0.<init>(r1)
            r2.f5421a0 = r0
            return r2
    }

    public final void v(float r3, float r4, float r5, float r6) {
            r2 = this;
            Gf.i$a r0 = r2.f5421a0
            android.graphics.RectF r0 = r0.f5422s
            float r1 = r0.left
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L1e
            float r1 = r0.top
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L1e
            float r1 = r0.right
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 != 0) goto L1e
            float r1 = r0.bottom
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 == 0) goto L1d
            goto L1e
        L1d:
            return
        L1e:
            r0.set(r3, r4, r5, r6)
            r2.invalidateSelf()
            return
    }
}
