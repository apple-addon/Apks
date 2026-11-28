package p054c8;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import androidx.recyclerview.widget.x;
import androidx.recyclerview.widget.z;
import com.airbnb.epoxy.Carousel;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f36620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Scroller f36621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Carousel f36622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36623k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends t {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.n f36625q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerView.n nVar, Context context) {
            super(context);
            this.f36625q = nVar;
        }

        @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
        public final void e(View targetView, RecyclerView.z state, RecyclerView.y.a aVar) {
            l.g(targetView, "targetView");
            l.g(state, "state");
            int[] iArrC = e.this.c(this.f36625q, targetView);
            int i10 = iArrC[0];
            aVar.b(i10, iArrC[1], Math.max(1, Math.min(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, k(Math.abs(i10)))), this.f33592i);
        }

        @Override // androidx.recyclerview.widget.t
        public final float j(DisplayMetrics displayMetrics) {
            l.g(displayMetrics, "displayMetrics");
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // androidx.recyclerview.widget.G
    public final void b(RecyclerView recyclerView) {
        this.f36620h = recyclerView.getContext();
        Context context = this.f36620h;
        if (context == null) {
            l.m("mCtx");
            throw null;
        }
        this.f36621i = new Scroller(context, new DecelerateInterpolator());
        Context context2 = this.f36620h;
        if (context2 == null) {
            l.m("mCtx");
            throw null;
        }
        this.f36623k = context2.getResources().getBoolean(R.bool.isrtl);
        this.f36622j = (Carousel) recyclerView;
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    public final int[] c(RecyclerView.n layoutManager, View targetView) {
        int right;
        int iG;
        l.g(layoutManager, "layoutManager");
        l.g(targetView, "targetView");
        int[] iArr = new int[2];
        if (this.f36623k) {
            z zVarN = n(layoutManager);
            right = targetView.getRight();
            iG = zVarN.g();
        } else {
            z zVarN2 = n(layoutManager);
            right = targetView.getLeft();
            iG = ((x) zVarN2).f33603a.getPaddingLeft();
        }
        iArr[0] = right - iG;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.G
    public final int[] d(int i10, int i11) {
        int[] iArr = new int[2];
        x xVar = this.f36627g;
        if (xVar == null) {
            return iArr;
        }
        Carousel carousel = this.f36622j;
        int iG = (xVar.g() - xVar.f33603a.getPaddingLeft()) / Math.max(carousel != null ? p347qi.a.b(carousel.getNumViewsToShowOnScreen()) : 2, 1);
        Scroller scroller = this.f36621i;
        if (scroller == null) {
            l.m("mScroller");
            throw null;
        }
        scroller.fling(0, 0, i10, i11, -iG, iG, 0, 0);
        Scroller scroller2 = this.f36621i;
        if (scroller2 == null) {
            l.m("mScroller");
            throw null;
        }
        iArr[0] = scroller2.getFinalX();
        Scroller scroller3 = this.f36621i;
        if (scroller3 != null) {
            iArr[1] = scroller3.getFinalY();
            return iArr;
        }
        l.m("mScroller");
        throw null;
    }

    @Override // androidx.recyclerview.widget.G
    public final RecyclerView.y e(RecyclerView.n nVar) {
        if (!(nVar instanceof RecyclerView.y.b)) {
            return super.e(nVar);
        }
        Context context = this.f36620h;
        if (context != null) {
            return new a(nVar, context);
        }
        l.m("mCtx");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[PHI: r7
      0x006b: PHI (r7v4 int) = (r7v3 int), (r7v7 int) binds: [B:29:0x0077, B:26:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r3.e1() == r3.f1()) goto L18;
     */
    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View f(androidx.recyclerview.widget.RecyclerView.n r9) {
        /*
            r8 = this;
            androidx.recyclerview.widget.z r0 = r8.n(r9)
            int r1 = r9.J()
            r2 = 0
            if (r1 != 0) goto Lc
            goto L43
        Lc:
            boolean r3 = r9 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r4 = 0
            if (r3 == 0) goto L44
            r3 = r9
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r5 = r3.J()
            r6 = 1
            int r5 = r5 - r6
            r7 = -1
            android.view.View r5 = r3.h1(r5, r7, r6, r4)
            if (r5 != 0) goto L22
            goto L26
        L22:
            int r7 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
        L26:
            int r5 = r3.T()
            int r5 = r5 - r6
            if (r7 != r5) goto L2e
            goto L43
        L2e:
            int r5 = r3.f1()
            int r7 = r3.T()
            int r7 = r7 - r6
            if (r5 != r7) goto L44
            int r5 = r3.e1()
            int r3 = r3.f1()
            if (r5 != r3) goto L44
        L43:
            return r2
        L44:
            r3 = r0
            androidx.recyclerview.widget.x r3 = (androidx.recyclerview.widget.x) r3
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.f33603a
            int r3 = r3.getPaddingLeft()
            int r0 = r0.g()
            r5 = 2147483647(0x7fffffff, float:NaN)
        L54:
            if (r4 >= r1) goto L7d
            android.view.View r6 = r9.I(r4)
            if (r6 == 0) goto L7a
            boolean r7 = r8.f36623k
            if (r7 != 0) goto L6e
            int r7 = r6.getLeft()
            int r7 = r7 - r3
            int r7 = java.lang.Math.abs(r7)
            if (r7 >= r5) goto L7a
        L6b:
            r2 = r6
            r5 = r7
            goto L7a
        L6e:
            int r7 = r6.getRight()
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r7 >= r5) goto L7a
            goto L6b
        L7a:
            int r4 = r4 + 1
            goto L54
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p054c8.e.f(androidx.recyclerview.widget.RecyclerView$n):android.view.View");
    }
}
