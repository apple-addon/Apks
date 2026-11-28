package androidx.recyclerview.widget;

import I6.P;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import com.apple.android.music.R;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p468x2.C6762f;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class p extends RecyclerView.m implements RecyclerView.p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Rect f33530A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f33531B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f33541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f33542k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f33543m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33545o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f33548r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public VelocityTracker f33550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f33551u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f33552v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C6762f f33553x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e f33554y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33532a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33533b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView.D f33534c = null;
    public int l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33544n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f33546p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f33549s = new a();
    public View w = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f33555z = new b();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
        @Override // java.lang.Runnable
        public final void run() {
            int iK;
            int iK2;
            p pVar = p.this;
            if (pVar.f33534c != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = pVar.f33531B;
                long j11 = j10 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j10;
                RecyclerView.n layoutManager = pVar.f33548r.getLayoutManager();
                if (pVar.f33530A == null) {
                    pVar.f33530A = new Rect();
                }
                layoutManager.q(pVar.f33530A, pVar.f33534c.f33215a);
                if (layoutManager.r()) {
                    int i10 = (int) (pVar.f33541j + pVar.f33539h);
                    int paddingLeft = (i10 - pVar.f33530A.left) - pVar.f33548r.getPaddingLeft();
                    float f10 = pVar.f33539h;
                    if ((f10 >= 0.0f || paddingLeft >= 0) && (f10 <= 0.0f || (paddingLeft = ((pVar.f33534c.f33215a.getWidth() + i10) + pVar.f33530A.right) - (pVar.f33548r.getWidth() - pVar.f33548r.getPaddingRight())) <= 0)) {
                        iK = 0;
                    } else {
                        iK = paddingLeft;
                    }
                } else {
                    iK = 0;
                }
                if (layoutManager.s()) {
                    int i11 = (int) (pVar.f33542k + pVar.f33540i);
                    iK2 = (i11 - pVar.f33530A.top) - pVar.f33548r.getPaddingTop();
                    float f11 = pVar.f33540i;
                    if ((f11 >= 0.0f || iK2 >= 0) && (f11 <= 0.0f || (iK2 = ((pVar.f33534c.f33215a.getHeight() + i11) + pVar.f33530A.bottom) - (pVar.f33548r.getHeight() - pVar.f33548r.getPaddingBottom())) <= 0)) {
                        iK2 = 0;
                    }
                } else {
                    iK2 = 0;
                }
                if (iK != 0) {
                    iK = pVar.f33543m.k(pVar.f33548r, pVar.f33534c.f33215a.getWidth(), iK, pVar.f33548r.getWidth(), j11);
                }
                int i12 = iK;
                if (iK2 != 0) {
                    iK2 = pVar.f33543m.k(pVar.f33548r, pVar.f33534c.f33215a.getHeight(), iK2, pVar.f33548r.getHeight(), j11);
                }
                if (i12 == 0 && iK2 == 0) {
                    pVar.f33531B = Long.MIN_VALUE;
                    return;
                }
                if (pVar.f33531B == Long.MIN_VALUE) {
                    pVar.f33531B = jCurrentTimeMillis;
                }
                pVar.f33548r.scrollBy(i12, iK2);
                RecyclerView.D d10 = pVar.f33534c;
                if (d10 != null) {
                    pVar.q(d10);
                }
                pVar.f33548r.removeCallbacks(pVar.f33549s);
                RecyclerView recyclerView = pVar.f33548r;
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements RecyclerView.r {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
            p pVar = p.this;
            pVar.f33553x.f82864a.onTouchEvent(motionEvent);
            VelocityTracker velocityTracker = pVar.f33550t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (pVar.l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(pVar.l);
            if (iFindPointerIndex >= 0) {
                pVar.k(actionMasked, iFindPointerIndex, motionEvent);
            }
            RecyclerView.D d10 = pVar.f33534c;
            if (d10 == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        pVar.u(pVar.f33545o, iFindPointerIndex, motionEvent);
                        pVar.q(d10);
                        RecyclerView recyclerView2 = pVar.f33548r;
                        a aVar = pVar.f33549s;
                        recyclerView2.removeCallbacks(aVar);
                        aVar.run();
                        pVar.f33548r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == pVar.l) {
                        pVar.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        pVar.u(pVar.f33545o, actionIndex, motionEvent);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = pVar.f33550t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            pVar.s(null, 0);
            pVar.l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            p pVar = p.this;
            pVar.f33553x.f82864a.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            f fVar = null;
            if (actionMasked == 0) {
                pVar.l = motionEvent.getPointerId(0);
                pVar.f33535d = motionEvent.getX();
                pVar.f33536e = motionEvent.getY();
                VelocityTracker velocityTracker = pVar.f33550t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                pVar.f33550t = VelocityTracker.obtain();
                if (pVar.f33534c == null) {
                    ArrayList arrayList = pVar.f33546p;
                    if (!arrayList.isEmpty()) {
                        View viewN = pVar.n(motionEvent);
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            f fVar2 = (f) arrayList.get(size);
                            if (fVar2.f33570e.f33215a == viewN) {
                                fVar = fVar2;
                                break;
                            }
                        }
                    }
                    if (fVar != null) {
                        pVar.f33535d -= fVar.f33574j;
                        pVar.f33536e -= fVar.f33575k;
                        RecyclerView.D d10 = fVar.f33570e;
                        pVar.m(d10, true);
                        if (pVar.f33532a.remove(d10.f33215a)) {
                            pVar.f33543m.c(pVar.f33548r, d10);
                        }
                        pVar.s(d10, fVar.f33571f);
                        pVar.u(pVar.f33545o, 0, motionEvent);
                    }
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                pVar.l = -1;
                pVar.s(null, 0);
            } else {
                int i10 = pVar.l;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    pVar.k(actionMasked, iFindPointerIndex, motionEvent);
                }
            }
            VelocityTracker velocityTracker2 = pVar.f33550t;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return pVar.f33534c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
            if (z10) {
                p.this.s(null, 0);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends f {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ int f33558H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ RecyclerView.D f33559L;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView.D d10, int i10, float f10, float f11, float f12, float f13, int i11, RecyclerView.D d11) {
            super(d10, i10, f10, f11, f12, f13);
            this.f33558H = i11;
            this.f33559L = d11;
        }

        @Override // androidx.recyclerview.widget.p.f, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.l) {
                return;
            }
            int i10 = this.f33558H;
            RecyclerView.D d10 = this.f33559L;
            p pVar = p.this;
            if (i10 <= 0) {
                pVar.f33543m.c(pVar.f33548r, d10);
            } else {
                pVar.f33532a.add(d10.f33215a);
                this.f33573h = true;
                if (i10 > 0) {
                    pVar.f33548r.post(new q(pVar, this, i10));
                }
            }
            View view = pVar.w;
            View view2 = d10.f33215a;
            if (view == view2) {
                pVar.r(view2);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33564a = true;

        public e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            p pVar;
            View viewN;
            RecyclerView.D dN;
            if (!this.f33564a || (viewN = (pVar = p.this).n(motionEvent)) == null || (dN = pVar.f33548r.N(viewN)) == null) {
                return;
            }
            d dVar = pVar.f33543m;
            RecyclerView recyclerView = pVar.f33548r;
            int iG = dVar.g(recyclerView, dN);
            WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
            if ((d.d(iG, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i10 = pVar.l;
                if (pointerId == i10) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    pVar.f33535d = x10;
                    pVar.f33536e = y10;
                    pVar.f33540i = 0.0f;
                    pVar.f33539h = 0.0f;
                    if (pVar.f33543m.m()) {
                        pVar.s(dN, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void f(View view, View view2);
    }

    public p(d dVar) {
        this.f33543m = dVar;
    }

    public static boolean p(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(View view) {
        r(view);
        RecyclerView.D dN = this.f33548r.N(view);
        if (dN == null) {
            return;
        }
        RecyclerView.D d10 = this.f33534c;
        if (d10 != null && dN == d10) {
            s(null, 0);
            return;
        }
        m(dN, false);
        if (this.f33532a.remove(dN.f33215a)) {
            this.f33543m.c(this.f33548r, dN);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @SuppressLint({"UnknownNullness"})
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @SuppressLint({"UnknownNullness"})
    public final void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
        float f10;
        float f11;
        if (this.f33534c != null) {
            float[] fArr = this.f33533b;
            o(fArr);
            float f12 = fArr[0];
            f10 = fArr[1];
            f11 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        RecyclerView.D d10 = this.f33534c;
        ArrayList arrayList = this.f33546p;
        int i10 = this.f33544n;
        d dVar = this.f33543m;
        dVar.getClass();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            float f13 = fVar.f33566a;
            float f14 = fVar.f33568c;
            RecyclerView.D d11 = fVar.f33570e;
            if (f13 == f14) {
                fVar.f33574j = d11.f33215a.getTranslationX();
            } else {
                fVar.f33574j = P.a(f14, f13, fVar.f33577y, f13);
            }
            float f15 = fVar.f33567b;
            float f16 = fVar.f33569d;
            if (f15 == f16) {
                fVar.f33575k = d11.f33215a.getTranslationY();
            } else {
                fVar.f33575k = P.a(f16, f15, fVar.f33577y, f15);
            }
            int iSave = canvas.save();
            dVar.o(canvas, recyclerView, fVar.f33570e, fVar.f33574j, fVar.f33575k, fVar.f33571f, false);
            canvas.restoreToCount(iSave);
        }
        if (d10 != null) {
            int iSave2 = canvas.save();
            dVar.o(canvas, recyclerView, d10, f11, f10, i10, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        float f10;
        boolean z10 = false;
        if (this.f33534c != null) {
            float[] fArr = this.f33533b;
            o(fArr);
            float f11 = fArr[0];
            f10 = fArr[1];
        } else {
            f10 = 0.0f;
        }
        float f12 = f10;
        RecyclerView.D d10 = this.f33534c;
        ArrayList arrayList = this.f33546p;
        int i10 = this.f33544n;
        d dVar = this.f33543m;
        dVar.getClass();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            int iSave = canvas.save();
            dVar.p(canvas, recyclerView, fVar.f33570e, fVar.f33575k, fVar.f33571f, false);
            canvas.restoreToCount(iSave);
        }
        if (d10 != null) {
            int iSave2 = canvas.save();
            dVar.p(canvas, recyclerView, d10, f12, i10, true);
            canvas.restoreToCount(iSave2);
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            f fVar2 = (f) arrayList.get(i12);
            boolean z11 = fVar2.f33576x;
            if (z11 && !fVar2.f33573h) {
                arrayList.remove(i12);
            } else if (!z11) {
                z10 = true;
            }
        }
        if (z10) {
            recyclerView.invalidate();
        }
    }

    public final void i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f33548r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        b bVar = this.f33555z;
        if (recyclerView2 != null) {
            recyclerView2.i0(this);
            this.f33548r.k0(bVar);
            ArrayList arrayList = this.f33548r.f33185i0;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.f33546p;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                f fVar = (f) arrayList2.get(0);
                fVar.f33572g.cancel();
                this.f33543m.c(this.f33548r, fVar.f33570e);
            }
            arrayList2.clear();
            this.w = null;
            VelocityTracker velocityTracker = this.f33550t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f33550t = null;
            }
            e eVar = this.f33554y;
            if (eVar != null) {
                eVar.f33564a = false;
                this.f33554y = null;
            }
            if (this.f33553x != null) {
                this.f33553x = null;
            }
        }
        this.f33548r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f33537f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.f33538g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            this.f33547q = ViewConfiguration.get(this.f33548r.getContext()).getScaledTouchSlop();
            this.f33548r.g(this);
            this.f33548r.i(bVar);
            this.f33548r.h(this);
            this.f33554y = new e();
            this.f33553x = new C6762f(this.f33548r.getContext(), this.f33554y);
        }
    }

    public final int j(RecyclerView.D d10, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f33539h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f33550t;
        d dVar = this.f33543m;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, dVar.j(this.f33538g));
            float xVelocity = this.f33550t.getXVelocity(this.l);
            float yVelocity = this.f33550t.getYVelocity(this.l);
            int i12 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && fAbs >= dVar.h(this.f33537f) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float fI = dVar.i(d10) * this.f33548r.getWidth();
        if ((i10 & i11) == 0 || Math.abs(this.f33539h) <= fI) {
            return 0;
        }
        return i11;
    }

    public final void k(int i10, int i11, MotionEvent motionEvent) {
        View viewN;
        if (this.f33534c == null && i10 == 2 && this.f33544n != 2) {
            d dVar = this.f33543m;
            if (dVar.l() && this.f33548r.getScrollState() != 1) {
                RecyclerView.n layoutManager = this.f33548r.getLayoutManager();
                int i12 = this.l;
                RecyclerView.D dN = null;
                if (i12 != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i12);
                    float x10 = motionEvent.getX(iFindPointerIndex) - this.f33535d;
                    float y10 = motionEvent.getY(iFindPointerIndex) - this.f33536e;
                    float fAbs = Math.abs(x10);
                    float fAbs2 = Math.abs(y10);
                    float f10 = this.f33547q;
                    if ((fAbs >= f10 || fAbs2 >= f10) && ((fAbs <= fAbs2 || !layoutManager.r()) && ((fAbs2 <= fAbs || !layoutManager.s()) && (viewN = n(motionEvent)) != null))) {
                        dN = this.f33548r.N(viewN);
                    }
                }
                if (dN == null) {
                    return;
                }
                RecyclerView recyclerView = this.f33548r;
                int iG = dVar.g(recyclerView, dN);
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                int iD = (d.d(iG, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (iD == 0) {
                    return;
                }
                float x11 = motionEvent.getX(i11);
                float y11 = motionEvent.getY(i11);
                float f11 = x11 - this.f33535d;
                float f12 = y11 - this.f33536e;
                float fAbs3 = Math.abs(f11);
                float fAbs4 = Math.abs(f12);
                float f13 = this.f33547q;
                if (fAbs3 >= f13 || fAbs4 >= f13) {
                    if (fAbs3 > fAbs4) {
                        if (f11 < 0.0f && (iD & 4) == 0) {
                            return;
                        }
                        if (f11 > 0.0f && (iD & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f12 < 0.0f && (iD & 1) == 0) {
                            return;
                        }
                        if (f12 > 0.0f && (iD & 2) == 0) {
                            return;
                        }
                    }
                    this.f33540i = 0.0f;
                    this.f33539h = 0.0f;
                    this.l = motionEvent.getPointerId(0);
                    s(dN, 1);
                }
            }
        }
    }

    public final int l(RecyclerView.D d10, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f33540i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f33550t;
        d dVar = this.f33543m;
        if (velocityTracker != null && this.l > -1) {
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, dVar.j(this.f33538g));
            float xVelocity = this.f33550t.getXVelocity(this.l);
            float yVelocity = this.f33550t.getYVelocity(this.l);
            int i12 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && fAbs >= dVar.h(this.f33537f) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float fI = dVar.i(d10) * this.f33548r.getHeight();
        if ((i10 & i11) == 0 || Math.abs(this.f33540i) <= fI) {
            return 0;
        }
        return i11;
    }

    public final void m(RecyclerView.D d10, boolean z10) {
        ArrayList arrayList = this.f33546p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f fVar = (f) arrayList.get(size);
            if (fVar.f33570e == d10) {
                fVar.l |= z10;
                if (!fVar.f33576x) {
                    fVar.f33572g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.D d10 = this.f33534c;
        if (d10 != null) {
            float f10 = this.f33541j + this.f33539h;
            float f11 = this.f33542k + this.f33540i;
            View view = d10.f33215a;
            if (p(view, x10, y10, f10, f11)) {
                return view;
            }
        }
        ArrayList arrayList = this.f33546p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f fVar = (f) arrayList.get(size);
            View view2 = fVar.f33570e.f33215a;
            if (p(view2, x10, y10, fVar.f33574j, fVar.f33575k)) {
                return view2;
            }
        }
        return this.f33548r.E(x10, y10);
    }

    public final void o(float[] fArr) {
        if ((this.f33545o & 12) != 0) {
            fArr[0] = (this.f33541j + this.f33539h) - this.f33534c.f33215a.getLeft();
        } else {
            fArr[0] = this.f33534c.f33215a.getTranslationX();
        }
        if ((this.f33545o & 3) != 0) {
            fArr[1] = (this.f33542k + this.f33540i) - this.f33534c.f33215a.getTop();
        } else {
            fArr[1] = this.f33534c.f33215a.getTranslationY();
        }
    }

    public final void q(RecyclerView.D d10) {
        int i10;
        int i11;
        View view;
        if (!this.f33548r.isLayoutRequested() && this.f33544n == 2) {
            d dVar = this.f33543m;
            dVar.f(d10);
            int i12 = (int) (this.f33541j + this.f33539h);
            int i13 = (int) (this.f33542k + this.f33540i);
            float fAbs = Math.abs(i13 - d10.f33215a.getTop());
            View view2 = d10.f33215a;
            if (fAbs >= view2.getHeight() * 0.5f || Math.abs(i12 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
                ArrayList arrayList = this.f33551u;
                if (arrayList == null) {
                    this.f33551u = new ArrayList();
                    this.f33552v = new ArrayList();
                } else {
                    arrayList.clear();
                    this.f33552v.clear();
                }
                int iRound = Math.round(this.f33541j + this.f33539h);
                int iRound2 = Math.round(this.f33542k + this.f33540i);
                int width = view2.getWidth() + iRound;
                int height = view2.getHeight() + iRound2;
                int i14 = (iRound + width) / 2;
                int i15 = (iRound2 + height) / 2;
                RecyclerView.n layoutManager = this.f33548r.getLayoutManager();
                int iJ = layoutManager.J();
                int i16 = 0;
                while (i16 < iJ) {
                    View viewI = layoutManager.I(i16);
                    if (viewI == view2) {
                        i10 = i16;
                    } else {
                        i10 = i16;
                        if (viewI.getBottom() >= iRound2 && viewI.getTop() <= height && viewI.getRight() >= iRound && viewI.getLeft() <= width) {
                            RecyclerView.D dN = this.f33548r.N(viewI);
                            i11 = iRound;
                            view = view2;
                            if (dVar.a(this.f33548r, this.f33534c, dN)) {
                                int iAbs = Math.abs(i14 - ((viewI.getRight() + viewI.getLeft()) / 2));
                                int iAbs2 = Math.abs(i15 - ((viewI.getBottom() + viewI.getTop()) / 2));
                                int i17 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                                int size = this.f33551u.size();
                                int i18 = 0;
                                int i19 = 0;
                                while (i19 < size) {
                                    int i20 = size;
                                    if (i17 <= ((Integer) this.f33552v.get(i19)).intValue()) {
                                        break;
                                    }
                                    i18++;
                                    i19++;
                                    size = i20;
                                }
                                this.f33551u.add(i18, dN);
                                this.f33552v.add(i18, Integer.valueOf(i17));
                            }
                            i16 = i10 + 1;
                            iRound = i11;
                            view2 = view;
                            iRound2 = iRound2;
                        }
                        i16 = i10 + 1;
                        iRound = i11;
                        view2 = view;
                        iRound2 = iRound2;
                    }
                    i11 = iRound;
                    view = view2;
                    i16 = i10 + 1;
                    iRound = i11;
                    view2 = view;
                    iRound2 = iRound2;
                }
                ArrayList arrayList2 = this.f33551u;
                if (arrayList2.size() == 0) {
                    return;
                }
                RecyclerView.D dB = dVar.b(d10, arrayList2, i12, i13);
                if (dB == null) {
                    this.f33551u.clear();
                    this.f33552v.clear();
                    return;
                }
                int iB = dB.b();
                int iB2 = d10.b();
                if (dVar.q(this.f33548r, d10, dB)) {
                    this.f33543m.r(this.f33548r, d10, iB2, dB, iB, i12, i13);
                }
            }
        }
    }

    public final void r(View view) {
        if (view == this.w) {
            this.w = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.recyclerview.widget.p$d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r21v0, types: [androidx.recyclerview.widget.p] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.recyclerview.widget.RecyclerView$D] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.recyclerview.widget.p$d] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.recyclerview.widget.p$d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s(RecyclerView.D d10, int i10) {
        ?? r10;
        ?? r13;
        boolean z10;
        ?? r14;
        ?? r11;
        int iL;
        char c10;
        float fSignum;
        Object obj;
        long j10;
        if (d10 == this.f33534c && i10 == this.f33544n) {
            return;
        }
        this.f33531B = Long.MIN_VALUE;
        int i11 = this.f33544n;
        m(d10, true);
        this.f33544n = i10;
        if (i10 == 2) {
            if (d10 == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.w = d10.f33215a;
        }
        int i12 = (1 << ((i10 * 8) + 8)) - 1;
        ?? r12 = this.f33534c;
        ?? r15 = this.f33543m;
        if (r12 != 0) {
            View view = r12.f33215a;
            if (view.getParent() != null) {
                if (i11 == 2 || this.f33544n == 2) {
                    iL = 0;
                } else {
                    int iG = r15.g(this.f33548r, r12);
                    RecyclerView recyclerView = this.f33548r;
                    WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                    int iD = (d.d(iG, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (iD == 0) {
                        iL = 0;
                    } else {
                        int i13 = (iG & 65280) >> 8;
                        if (Math.abs(this.f33539h) > Math.abs(this.f33540i)) {
                            iL = j(r12, iD);
                            if (iL <= 0) {
                                iL = l(r12, iD);
                                if (iL <= 0) {
                                    iL = 0;
                                }
                            } else if ((i13 & iL) == 0) {
                                iL = d.e(iL, this.f33548r.getLayoutDirection());
                            }
                        } else {
                            iL = l(r12, iD);
                            if (iL <= 0) {
                                iL = j(r12, iD);
                                if (iL <= 0) {
                                    iL = 0;
                                } else if ((i13 & iL) == 0) {
                                    iL = d.e(iL, this.f33548r.getLayoutDirection());
                                }
                            }
                        }
                    }
                }
                VelocityTracker velocityTracker = this.f33550t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f33550t = null;
                }
                char c11 = 4;
                float fSignum2 = 0.0f;
                if (iL == 1 || iL == 2) {
                    c10 = 0;
                    fSignum = Math.signum(this.f33540i) * this.f33548r.getHeight();
                    obj = null;
                } else if (iL == 4 || iL == 8 || iL == 16 || iL == 32) {
                    c10 = 0;
                    obj = null;
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f33539h) * this.f33548r.getWidth();
                } else {
                    obj = null;
                    c10 = 0;
                    fSignum = 0.0f;
                }
                if (i11 == 2) {
                    c11 = '\b';
                } else if (iL > 0) {
                    c11 = 2;
                }
                float[] fArr = this.f33533b;
                o(fArr);
                char c12 = c11;
                ?? r16 = c10;
                c cVar = new c(r12, i11, fArr[c10], fArr[1], fSignum2, fSignum, iL, r12);
                RecyclerView recyclerView2 = this.f33548r;
                r15.getClass();
                RecyclerView.k itemAnimator = recyclerView2.getItemAnimator();
                if (itemAnimator == null) {
                    j10 = c12 == '\b' ? 200L : 250L;
                } else {
                    j10 = c12 == '\b' ? itemAnimator.f33244e : itemAnimator.f33243d;
                }
                ValueAnimator valueAnimator = cVar.f33572g;
                valueAnimator.setDuration(j10);
                this.f33546p.add(cVar);
                r12.p(r16);
                valueAnimator.start();
                r11 = r15;
                z10 = true;
                r14 = r16;
            } else {
                r14 = 0;
                r(view);
                ?? r17 = r15;
                r17.c(this.f33548r, r12);
                z10 = false;
                r11 = r17;
            }
            this.f33534c = null;
            r10 = r11;
            r13 = r14;
        } else {
            r10 = r15;
            r13 = 0;
            z10 = false;
        }
        if (d10 != null) {
            RecyclerView recyclerView3 = this.f33548r;
            int iG2 = r10.g(recyclerView3, d10);
            WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
            this.f33545o = (d.d(iG2, recyclerView3.getLayoutDirection()) & i12) >> (this.f33544n * 8);
            View view2 = d10.f33215a;
            this.f33541j = view2.getLeft();
            this.f33542k = view2.getTop();
            this.f33534c = d10;
            if (i10 == 2) {
                view2.performHapticFeedback(r13 == true ? 1 : 0);
            }
        }
        ?? parent = this.f33548r.getParent();
        if (parent != 0) {
            ?? r18 = r13;
            if (this.f33534c != null) {
                r18 = 1;
            }
            parent.requestDisallowInterceptTouchEvent(r18);
        }
        if (!z10) {
            this.f33548r.getLayoutManager().f33256f = true;
        }
        r10.s(this.f33534c, this.f33544n);
        this.f33548r.invalidate();
    }

    public final void t(RecyclerView.D d10) {
        d dVar = this.f33543m;
        RecyclerView recyclerView = this.f33548r;
        int iG = dVar.g(recyclerView, d10);
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        if ((d.d(iG, recyclerView.getLayoutDirection()) & 16711680) == 0 || d10.f33215a.getParent() != this.f33548r) {
            return;
        }
        VelocityTracker velocityTracker = this.f33550t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f33550t = VelocityTracker.obtain();
        this.f33540i = 0.0f;
        this.f33539h = 0.0f;
        s(d10, 2);
    }

    public final void u(int i10, int i11, MotionEvent motionEvent) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f33535d;
        this.f33539h = f10;
        this.f33540i = y10 - this.f33536e;
        if ((i10 & 4) == 0) {
            this.f33539h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f33539h = Math.min(0.0f, this.f33539h);
        }
        if ((i10 & 1) == 0) {
            this.f33540i = Math.max(0.0f, this.f33540i);
        }
        if ((i10 & 2) == 0) {
            this.f33540i = Math.min(0.0f, this.f33540i);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f33561b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f33562c = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33563a = -1;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int d(int i10, int i11) {
            int i12;
            int i13 = i10 & 3158064;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= (-3158065) & i15;
                i12 = (i15 & 3158064) >> 2;
            }
            return i14 | i12;
        }

        public static int e(int i10, int i11) {
            int i12;
            int i13 = i10 & 789516;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= (-789517) & i15;
                i12 = (i15 & 789516) << 2;
            }
            return i14 | i12;
        }

        public static int n(int i10, int i11) {
            int i12 = i11 | i10;
            return (i10 << 16) | (i11 << 8) | i12;
        }

        public boolean a(RecyclerView recyclerView, RecyclerView.D d10, RecyclerView.D d11) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.D b(RecyclerView.D d10, ArrayList arrayList, int i10, int i11) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = d10.f33215a.getWidth() + i10;
            View view = d10.f33215a;
            int height = view.getHeight() + i11;
            int left2 = i10 - view.getLeft();
            int top2 = i11 - view.getTop();
            int size = arrayList.size();
            RecyclerView.D d11 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.D d12 = (RecyclerView.D) arrayList.get(i13);
                if (left2 > 0 && (right = d12.f33215a.getRight() - width) < 0 && d12.f33215a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i12) {
                    d11 = d12;
                    i12 = iAbs4;
                }
                if (left2 < 0 && (left = d12.f33215a.getLeft() - i10) > 0 && d12.f33215a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i12) {
                    d11 = d12;
                    i12 = iAbs3;
                }
                if (top2 < 0 && (top = d12.f33215a.getTop() - i11) > 0 && d12.f33215a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    d11 = d12;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = d12.f33215a.getBottom() - height) < 0 && d12.f33215a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    d11 = d12;
                    i12 = iAbs;
                }
            }
            return d11;
        }

        public void c(RecyclerView recyclerView, RecyclerView.D d10) {
            View view = d10.f33215a;
            Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
            if (tag instanceof Float) {
                float fFloatValue = ((Float) tag).floatValue();
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                x2.E.d.k(view, fFloatValue);
            }
            view.setTag(R.id.item_touch_helper_previous_elevation, null);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        public abstract int g(RecyclerView recyclerView, RecyclerView.D d10);

        public float i(RecyclerView.D d10) {
            return 0.5f;
        }

        public int k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            if (this.f33563a == -1) {
                this.f33563a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            int interpolation = (int) (f33561b.getInterpolation(j10 <= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS ? j10 / 2000.0f : 1.0f) * ((int) (f33562c.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)) * ((int) Math.signum(i11)) * this.f33563a)));
            if (interpolation == 0) {
                return i11 > 0 ? 1 : -1;
            }
            return interpolation;
        }

        public boolean l() {
            return !(this instanceof p077d9.e);
        }

        public boolean m() {
            return !(this instanceof p077d9.e);
        }

        public void o(Canvas canvas, RecyclerView recyclerView, RecyclerView.D d10, float f10, float f11, int i10, boolean z10) {
            View view = d10.f33215a;
            if (z10 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                Float fValueOf = Float.valueOf(x2.E.d.d(view));
                int childCount = recyclerView.getChildCount();
                float f12 = 0.0f;
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = recyclerView.getChildAt(i11);
                    if (childAt != view) {
                        WeakHashMap<View, Q> weakHashMap2 = p468x2.E.f82782a;
                        float fD = x2.E.d.d(childAt);
                        if (fD > f12) {
                            f12 = fD;
                        }
                    }
                }
                x2.E.d.k(view, f12 + 1.0f);
                view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
            }
            view.setTranslationX(f10);
            view.setTranslationY(f11);
        }

        public void p(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.D d10, float f10, int i10, boolean z10) {
            View view = d10.f33215a;
        }

        public abstract boolean q(RecyclerView recyclerView, RecyclerView.D d10, RecyclerView.D d11);

        /* JADX WARN: Multi-variable type inference failed */
        public void r(RecyclerView recyclerView, RecyclerView.D d10, int i10, RecyclerView.D d11, int i11, int i12, int i13) {
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            boolean z10 = layoutManager instanceof g;
            View view = d11.f33215a;
            if (z10) {
                ((g) layoutManager).f(d10.f33215a, view);
                return;
            }
            if (layoutManager.r()) {
                if (RecyclerView.n.O(view) <= recyclerView.getPaddingLeft()) {
                    recyclerView.q0(i11);
                }
                if (RecyclerView.n.R(view) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.q0(i11);
                }
            }
            if (layoutManager.s()) {
                if (RecyclerView.n.S(view) <= recyclerView.getPaddingTop()) {
                    recyclerView.q0(i11);
                }
                if (RecyclerView.n.M(view) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.q0(i11);
                }
            }
        }

        public abstract void t(RecyclerView.D d10, int i10);

        public void f(RecyclerView.D d10) {
        }

        public float h(float f10) {
            return f10;
        }

        public float j(float f10) {
            return f10;
        }

        public void s(RecyclerView.D d10, int i10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f33567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f33568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f33569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RecyclerView.D f33570e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f33571f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ValueAnimator f33572g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33573h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f33574j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f33575k;
        public boolean l = false;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f33576x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f33577y;

        public f(RecyclerView.D d10, int i10, float f10, float f11, float f12, float f13) {
            this.f33571f = i10;
            this.f33570e = d10;
            this.f33566a = f10;
            this.f33567b = f11;
            this.f33568c = f12;
            this.f33569d = f13;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f33572g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new r(this));
            valueAnimatorOfFloat.setTarget(d10.f33215a);
            valueAnimatorOfFloat.addListener(this);
            this.f33577y = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f33577y = 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f33576x) {
                this.f33570e.p(true);
            }
            this.f33576x = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(View view) {
    }
}
