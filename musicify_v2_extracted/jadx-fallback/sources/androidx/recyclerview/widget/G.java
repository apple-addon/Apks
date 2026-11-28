package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G extends androidx.recyclerview.widget.RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f33052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.Scroller f33053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.recyclerview.widget.G.a f33054c;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.G f33056b;

        public a(androidx.recyclerview.widget.G r1) {
                r0 = this;
                r0.f33056b = r1
                r0.<init>()
                r1 = 0
                r0.f33055a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
                r0 = this;
                if (r2 != 0) goto Le
                boolean r1 = r0.f33055a
                if (r1 == 0) goto Le
                r1 = 0
                r0.f33055a = r1
                androidx.recyclerview.widget.G r0 = r0.f33056b
                r0.h()
            Le:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
                r0 = this;
                if (r2 != 0) goto L6
                if (r3 == 0) goto L5
                goto L6
            L5:
                return
            L6:
                r1 = 1
                r0.f33055a = r1
                return
        }
    }

    public G() {
            r1 = this;
            r1.<init>()
            androidx.recyclerview.widget.G$a r0 = new androidx.recyclerview.widget.G$a
            r0.<init>(r1)
            r1.f33054c = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final boolean a(int r4, int r5) {
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.f33052a
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 != 0) goto L9
            goto L37
        L9:
            androidx.recyclerview.widget.RecyclerView r1 = r3.f33052a
            androidx.recyclerview.widget.RecyclerView$f r1 = r1.getAdapter()
            if (r1 != 0) goto L12
            goto L37
        L12:
            androidx.recyclerview.widget.RecyclerView r1 = r3.f33052a
            int r1 = r1.getMinFlingVelocity()
            int r2 = java.lang.Math.abs(r5)
            if (r2 > r1) goto L24
            int r2 = java.lang.Math.abs(r4)
            if (r2 <= r1) goto L37
        L24:
            boolean r1 = r0 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            if (r1 != 0) goto L29
            goto L37
        L29:
            androidx.recyclerview.widget.RecyclerView$y r1 = r3.e(r0)
            if (r1 != 0) goto L30
            goto L37
        L30:
            int r3 = r3.g(r0, r4, r5)
            r4 = -1
            if (r3 != r4) goto L39
        L37:
            r3 = 0
            return r3
        L39:
            r1.f33290a = r3
            r0.S0(r1)
            r3 = 1
            return r3
    }

    public void b(androidx.recyclerview.widget.RecyclerView r4) throws java.lang.IllegalStateException {
            r3 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r3.f33052a
            if (r0 != r4) goto L5
            goto L44
        L5:
            androidx.recyclerview.widget.G$a r1 = r3.f33054c
            if (r0 == 0) goto L12
            r0.l0(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r3.f33052a
            r2 = 0
            r0.setOnFlingListener(r2)
        L12:
            r3.f33052a = r4
            if (r4 == 0) goto L44
            androidx.recyclerview.widget.RecyclerView$q r4 = r4.getOnFlingListener()
            if (r4 != 0) goto L3c
            androidx.recyclerview.widget.RecyclerView r4 = r3.f33052a
            r4.j(r1)
            androidx.recyclerview.widget.RecyclerView r4 = r3.f33052a
            r4.setOnFlingListener(r3)
            android.widget.Scroller r4 = new android.widget.Scroller
            androidx.recyclerview.widget.RecyclerView r0 = r3.f33052a
            android.content.Context r0 = r0.getContext()
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r1.<init>()
            r4.<init>(r0, r1)
            r3.f33053b = r4
            r3.h()
            return
        L3c:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "An instance of OnFlingListener already set."
            r3.<init>(r4)
            throw r3
        L44:
            return
    }

    public abstract int[] c(androidx.recyclerview.widget.RecyclerView.n r1, android.view.View r2);

    @android.annotation.SuppressLint({"UnknownNullness"})
    public int[] d(int r10, int r11) {
            r9 = this;
            android.widget.Scroller r0 = r9.f33053b
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            r2 = 0
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r3 = r10
            r4 = r11
            r0.fling(r1, r2, r3, r4, r5, r6, r7, r8)
            android.widget.Scroller r10 = r9.f33053b
            int r10 = r10.getFinalX()
            android.widget.Scroller r9 = r9.f33053b
            int r9 = r9.getFinalY()
            int[] r9 = new int[]{r10, r9}
            return r9
    }

    public androidx.recyclerview.widget.RecyclerView.y e(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            boolean r2 = r2 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            if (r2 != 0) goto L6
            r1 = 0
            return r1
        L6:
            androidx.recyclerview.widget.H r2 = new androidx.recyclerview.widget.H
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33052a
            android.content.Context r0 = r0.getContext()
            r2.<init>(r1, r0)
            return r2
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public abstract android.view.View f(androidx.recyclerview.widget.RecyclerView.n r1);

    @android.annotation.SuppressLint({"UnknownNullness"})
    public abstract int g(androidx.recyclerview.widget.RecyclerView.n r1, int r2, int r3);

    public final void h() {
            r5 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r5.f33052a
            if (r0 != 0) goto L5
            goto L22
        L5:
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            if (r0 != 0) goto Lc
            goto L22
        Lc:
            android.view.View r1 = r5.f(r0)
            if (r1 != 0) goto L13
            goto L22
        L13:
            int[] r0 = r5.c(r0, r1)
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            if (r2 != 0) goto L23
            r4 = r0[r3]
            if (r4 == 0) goto L22
            goto L23
        L22:
            return
        L23:
            androidx.recyclerview.widget.RecyclerView r5 = r5.f33052a
            r0 = r0[r3]
            r5.t0(r2, r0, r1)
            return
    }
}
