package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G extends RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f33052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Scroller f33053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f33054c = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33055a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0 && this.f33055a) {
                this.f33055a = false;
                G.this.h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f33055a = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final boolean a(int i10, int i11) {
        RecyclerView.y yVarE;
        int iG;
        RecyclerView.n layoutManager = this.f33052a.getLayoutManager();
        if (layoutManager == null || this.f33052a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f33052a.getMinFlingVelocity();
        if ((Math.abs(i11) <= minFlingVelocity && Math.abs(i10) <= minFlingVelocity) || !(layoutManager instanceof RecyclerView.y.b) || (yVarE = e(layoutManager)) == null || (iG = g(layoutManager, i10, i11)) == -1) {
            return false;
        }
        yVarE.f33290a = iG;
        layoutManager.S0(yVarE);
        return true;
    }

    public void b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f33052a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        a aVar = this.f33054c;
        if (recyclerView2 != null) {
            recyclerView2.l0(aVar);
            this.f33052a.setOnFlingListener(null);
        }
        this.f33052a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f33052a.j(aVar);
            this.f33052a.setOnFlingListener(this);
            this.f33053b = new Scroller(this.f33052a.getContext(), new DecelerateInterpolator());
            h();
        }
    }

    public abstract int[] c(RecyclerView.n nVar, View view);

    @SuppressLint({"UnknownNullness"})
    public int[] d(int i10, int i11) {
        this.f33053b.fling(0, 0, i10, i11, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF);
        return new int[]{this.f33053b.getFinalX(), this.f33053b.getFinalY()};
    }

    public RecyclerView.y e(RecyclerView.n nVar) {
        if (nVar instanceof RecyclerView.y.b) {
            return new H(this, this.f33052a.getContext());
        }
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract View f(RecyclerView.n nVar);

    @SuppressLint({"UnknownNullness"})
    public abstract int g(RecyclerView.n nVar, int i10, int i11);

    public final void h() {
        RecyclerView.n layoutManager;
        View viewF;
        RecyclerView recyclerView = this.f33052a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f33052a.t0(i10, iArrC[1], false);
    }
}
