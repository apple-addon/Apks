package p579c8;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.AbstractC9457z;
import androidx.recyclerview.widget.C9451t;
import androidx.recyclerview.widget.C9455x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.Carousel;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p837qi.C22829a;

/* JADX INFO: renamed from: c8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10154e extends C10156g {

    /* JADX INFO: renamed from: h */
    public Context f37190h;

    /* JADX INFO: renamed from: i */
    public Scroller f37191i;

    /* JADX INFO: renamed from: j */
    public Carousel f37192j;

    /* JADX INFO: renamed from: k */
    public boolean f37193k;

    /* JADX INFO: renamed from: c8.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C9451t {

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ RecyclerView.AbstractC9413n f37195q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecyclerView.AbstractC9413n abstractC9413n, Context context) {
            super(context);
            this.f37195q = abstractC9413n;
        }

        @Override // androidx.recyclerview.widget.C9451t, androidx.recyclerview.widget.RecyclerView.AbstractC9424y
        /* JADX INFO: renamed from: e */
        public final void mo13294e(View targetView, RecyclerView.C9425z state, RecyclerView.AbstractC9424y.a aVar) {
            C19981l.m26525g(targetView, "targetView");
            C19981l.m26525g(state, "state");
            int[] iArrMo13288c = C10154e.this.mo13288c(this.f37195q, targetView);
            int i10 = iArrMo13288c[0];
            aVar.m13636b(i10, iArrMo13288c[1], Math.max(1, Math.min(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, m13781k(Math.abs(i10)))), this.f34104i);
        }

        @Override // androidx.recyclerview.widget.C9451t
        /* JADX INFO: renamed from: j */
        public final float mo13295j(DisplayMetrics displayMetrics) {
            C19981l.m26525g(displayMetrics, "displayMetrics");
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: b */
    public final void mo13319b(RecyclerView recyclerView) {
        this.f37190h = recyclerView.getContext();
        Context context = this.f37190h;
        if (context == null) {
            C19981l.m26531m("mCtx");
            throw null;
        }
        this.f37191i = new Scroller(context, new DecelerateInterpolator());
        Context context2 = this.f37190h;
        if (context2 == null) {
            C19981l.m26531m("mCtx");
            throw null;
        }
        this.f37193k = context2.getResources().getBoolean(R.bool.isrtl);
        this.f37192j = (Carousel) recyclerView;
        super.mo13319b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.C9452u, androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: c */
    public final int[] mo13288c(RecyclerView.AbstractC9413n layoutManager, View targetView) {
        int right;
        int iMo13793g;
        C19981l.m26525g(layoutManager, "layoutManager");
        C19981l.m26525g(targetView, "targetView");
        int[] iArr = new int[2];
        if (this.f37193k) {
            AbstractC9457z abstractC9457zM14702n = m14702n(layoutManager);
            right = targetView.getRight();
            iMo13793g = abstractC9457zM14702n.mo13793g();
        } else {
            AbstractC9457z abstractC9457zM14702n2 = m14702n(layoutManager);
            right = targetView.getLeft();
            iMo13793g = ((C9455x) abstractC9457zM14702n2).f34116a.getPaddingLeft();
        }
        iArr[0] = right - iMo13793g;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: d */
    public final int[] mo13320d(int i10, int i11) {
        int[] iArr = new int[2];
        C9455x c9455x = this.f37197g;
        if (c9455x == null) {
            return iArr;
        }
        Carousel carousel = this.f37192j;
        int iMo13793g = (c9455x.mo13793g() - c9455x.f34116a.getPaddingLeft()) / Math.max(carousel != null ? C22829a.m29134b(carousel.getNumViewsToShowOnScreen()) : 2, 1);
        Scroller scroller = this.f37191i;
        if (scroller == null) {
            C19981l.m26531m("mScroller");
            throw null;
        }
        scroller.fling(0, 0, i10, i11, -iMo13793g, iMo13793g, 0, 0);
        Scroller scroller2 = this.f37191i;
        if (scroller2 == null) {
            C19981l.m26531m("mScroller");
            throw null;
        }
        iArr[0] = scroller2.getFinalX();
        Scroller scroller3 = this.f37191i;
        if (scroller3 != null) {
            iArr[1] = scroller3.getFinalY();
            return iArr;
        }
        C19981l.m26531m("mScroller");
        throw null;
    }

    @Override // androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: e */
    public final RecyclerView.AbstractC9424y mo13289e(RecyclerView.AbstractC9413n abstractC9413n) {
        if (!(abstractC9413n instanceof RecyclerView.AbstractC9424y.b)) {
            return super.mo13289e(abstractC9413n);
        }
        Context context = this.f37190h;
        if (context != null) {
            return new a(abstractC9413n, context);
        }
        C19981l.m26531m("mCtx");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[PHI: r7
      0x006b: PHI (r7v4 int) = (r7v3 int), (r7v7 int) binds: [B:29:0x0077, B:26:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r3.m13398e1() == r3.m13400f1()) goto L18;
     */
    @Override // androidx.recyclerview.widget.C9452u, androidx.recyclerview.widget.AbstractC9385G
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View mo13290f(RecyclerView.AbstractC9413n abstractC9413n) {
        int iAbs;
        AbstractC9457z abstractC9457zM14702n = m14702n(abstractC9413n);
        int iM13579J = abstractC9413n.m13579J();
        View view = null;
        if (iM13579J != 0) {
            if (abstractC9413n instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC9413n;
                View viewM13403h1 = linearLayoutManager.m13403h1(linearLayoutManager.m13579J() - 1, -1, true, false);
                if ((viewM13403h1 != null ? RecyclerView.AbstractC9413n.m13566V(viewM13403h1) : -1) != linearLayoutManager.m13588T() - 1) {
                    if (linearLayoutManager.m13400f1() == linearLayoutManager.m13588T() - 1) {
                    }
                }
            }
            int paddingLeft = ((C9455x) abstractC9457zM14702n).f34116a.getPaddingLeft();
            int iMo13793g = abstractC9457zM14702n.mo13793g();
            int i10 = Log.LOG_LEVEL_OFF;
            for (int i11 = 0; i11 < iM13579J; i11++) {
                View viewM13578I = abstractC9413n.m13578I(i11);
                if (viewM13578I != null) {
                    if (this.f37193k) {
                        iAbs = Math.abs(viewM13578I.getRight() - iMo13793g);
                        if (iAbs < i10) {
                            view = viewM13578I;
                            i10 = iAbs;
                        }
                    } else {
                        iAbs = Math.abs(viewM13578I.getLeft() - paddingLeft);
                        if (iAbs < i10) {
                            view = viewM13578I;
                            i10 = iAbs;
                        }
                    }
                }
            }
            return view;
        }
        return null;
    }
}
