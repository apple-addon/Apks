package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: androidx.recyclerview.widget.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9385G extends RecyclerView.AbstractC9416q {

    /* JADX INFO: renamed from: a */
    public RecyclerView f33553a;

    /* JADX INFO: renamed from: b */
    public Scroller f33554b;

    /* JADX INFO: renamed from: c */
    public final a f33555c = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.AbstractC9418s {

        /* JADX INFO: renamed from: a */
        public boolean f33556a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: a */
        public final void mo13322a(RecyclerView recyclerView, int i10) {
            if (i10 == 0 && this.f33556a) {
                this.f33556a = false;
                AbstractC9385G.this.m13321h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f33556a = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9416q
    /* JADX INFO: renamed from: a */
    public final boolean mo13318a(int i10, int i11) {
        RecyclerView.AbstractC9424y abstractC9424yMo13289e;
        int iMo13291g;
        RecyclerView.AbstractC9413n layoutManager = this.f33553a.getLayoutManager();
        if (layoutManager == null || this.f33553a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f33553a.getMinFlingVelocity();
        if ((Math.abs(i11) <= minFlingVelocity && Math.abs(i10) <= minFlingVelocity) || !(layoutManager instanceof RecyclerView.AbstractC9424y.b) || (abstractC9424yMo13289e = mo13289e(layoutManager)) == null || (iMo13291g = mo13291g(layoutManager, i10, i11)) == -1) {
            return false;
        }
        abstractC9424yMo13289e.f33795a = iMo13291g;
        layoutManager.m13587S0(abstractC9424yMo13289e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void mo13319b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f33553a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        a aVar = this.f33555c;
        if (recyclerView2 != null) {
            recyclerView2.m13482l0(aVar);
            this.f33553a.setOnFlingListener(null);
        }
        this.f33553a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f33553a.m13478j(aVar);
            this.f33553a.setOnFlingListener(this);
            this.f33554b = new Scroller(this.f33553a.getContext(), new DecelerateInterpolator());
            m13321h();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int[] mo13288c(RecyclerView.AbstractC9413n abstractC9413n, View view);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: d */
    public int[] mo13320d(int i10, int i11) {
        this.f33554b.fling(0, 0, i10, i11, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
        return new int[]{this.f33554b.getFinalX(), this.f33554b.getFinalY()};
    }

    /* JADX INFO: renamed from: e */
    public RecyclerView.AbstractC9424y mo13289e(RecyclerView.AbstractC9413n abstractC9413n) {
        if (abstractC9413n instanceof RecyclerView.AbstractC9424y.b) {
            return new C9389H(this, this.f33553a.getContext());
        }
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: f */
    public abstract View mo13290f(RecyclerView.AbstractC9413n abstractC9413n);

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public abstract int mo13291g(RecyclerView.AbstractC9413n abstractC9413n, int i10, int i11);

    /* JADX INFO: renamed from: h */
    public final void m13321h() {
        RecyclerView.AbstractC9413n layoutManager;
        View viewMo13290f;
        RecyclerView recyclerView = this.f33553a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo13290f = mo13290f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo13288c = mo13288c(layoutManager, viewMo13290f);
        int i10 = iArrMo13288c[0];
        if (i10 == 0 && iArrMo13288c[1] == 0) {
            return;
        }
        this.f33553a.m13497t0(i10, iArrMo13288c[1], false);
    }
}
