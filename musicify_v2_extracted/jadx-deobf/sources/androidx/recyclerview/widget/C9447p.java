package androidx.recyclerview.widget;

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
import p177I6.C2282P;
import p600d9.C18070e;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24884f;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9447p extends RecyclerView.AbstractC9412m implements RecyclerView.InterfaceC9415p {

    /* JADX INFO: renamed from: A */
    public Rect f34039A;

    /* JADX INFO: renamed from: B */
    public long f34040B;

    /* JADX INFO: renamed from: d */
    public float f34044d;

    /* JADX INFO: renamed from: e */
    public float f34045e;

    /* JADX INFO: renamed from: f */
    public float f34046f;

    /* JADX INFO: renamed from: g */
    public float f34047g;

    /* JADX INFO: renamed from: h */
    public float f34048h;

    /* JADX INFO: renamed from: i */
    public float f34049i;

    /* JADX INFO: renamed from: j */
    public float f34050j;

    /* JADX INFO: renamed from: k */
    public float f34051k;

    /* JADX INFO: renamed from: m */
    public final d f34053m;

    /* JADX INFO: renamed from: o */
    public int f34055o;

    /* JADX INFO: renamed from: q */
    public int f34057q;

    /* JADX INFO: renamed from: r */
    public RecyclerView f34058r;

    /* JADX INFO: renamed from: t */
    public VelocityTracker f34060t;

    /* JADX INFO: renamed from: u */
    public ArrayList f34061u;

    /* JADX INFO: renamed from: v */
    public ArrayList f34062v;

    /* JADX INFO: renamed from: x */
    public C24884f f34064x;

    /* JADX INFO: renamed from: y */
    public e f34065y;

    /* JADX INFO: renamed from: a */
    public final ArrayList f34041a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final float[] f34042b = new float[2];

    /* JADX INFO: renamed from: c */
    public RecyclerView.AbstractC9399D f34043c = null;

    /* JADX INFO: renamed from: l */
    public int f34052l = -1;

    /* JADX INFO: renamed from: n */
    public int f34054n = 0;

    /* JADX INFO: renamed from: p */
    public final ArrayList f34056p = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final a f34059s = new a();

    /* JADX INFO: renamed from: w */
    public View f34063w = null;

    /* JADX INFO: renamed from: z */
    public final b f34066z = new b();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
        @Override // java.lang.Runnable
        public final void run() {
            int iMo13772k;
            int iMo13772k2;
            C9447p c9447p = C9447p.this;
            if (c9447p.f34043c != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j10 = c9447p.f34040B;
                long j11 = j10 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j10;
                RecyclerView.AbstractC9413n layoutManager = c9447p.f34058r.getLayoutManager();
                if (c9447p.f34039A == null) {
                    c9447p.f34039A = new Rect();
                }
                layoutManager.m13600q(c9447p.f34039A, c9447p.f34043c.f33718a);
                if (layoutManager.mo13412r()) {
                    int i10 = (int) (c9447p.f34050j + c9447p.f34048h);
                    int paddingLeft = (i10 - c9447p.f34039A.left) - c9447p.f34058r.getPaddingLeft();
                    float f10 = c9447p.f34048h;
                    if ((f10 >= 0.0f || paddingLeft >= 0) && (f10 <= 0.0f || (paddingLeft = ((c9447p.f34043c.f33718a.getWidth() + i10) + c9447p.f34039A.right) - (c9447p.f34058r.getWidth() - c9447p.f34058r.getPaddingRight())) <= 0)) {
                        iMo13772k = 0;
                    } else {
                        iMo13772k = paddingLeft;
                    }
                } else {
                    iMo13772k = 0;
                }
                if (layoutManager.mo13414s()) {
                    int i11 = (int) (c9447p.f34051k + c9447p.f34049i);
                    iMo13772k2 = (i11 - c9447p.f34039A.top) - c9447p.f34058r.getPaddingTop();
                    float f11 = c9447p.f34049i;
                    if ((f11 >= 0.0f || iMo13772k2 >= 0) && (f11 <= 0.0f || (iMo13772k2 = ((c9447p.f34043c.f33718a.getHeight() + i11) + c9447p.f34039A.bottom) - (c9447p.f34058r.getHeight() - c9447p.f34058r.getPaddingBottom())) <= 0)) {
                        iMo13772k2 = 0;
                    }
                } else {
                    iMo13772k2 = 0;
                }
                if (iMo13772k != 0) {
                    iMo13772k = c9447p.f34053m.mo13772k(c9447p.f34058r, c9447p.f34043c.f33718a.getWidth(), iMo13772k, c9447p.f34058r.getWidth(), j11);
                }
                int i12 = iMo13772k;
                if (iMo13772k2 != 0) {
                    iMo13772k2 = c9447p.f34053m.mo13772k(c9447p.f34058r, c9447p.f34043c.f33718a.getHeight(), iMo13772k2, c9447p.f34058r.getHeight(), j11);
                }
                if (i12 == 0 && iMo13772k2 == 0) {
                    c9447p.f34040B = Long.MIN_VALUE;
                    return;
                }
                if (c9447p.f34040B == Long.MIN_VALUE) {
                    c9447p.f34040B = jCurrentTimeMillis;
                }
                c9447p.f34058r.scrollBy(i12, iMo13772k2);
                RecyclerView.AbstractC9399D abstractC9399D = c9447p.f34043c;
                if (abstractC9399D != null) {
                    c9447p.m13759q(abstractC9399D);
                }
                c9447p.f34058r.removeCallbacks(c9447p.f34059s);
                RecyclerView recyclerView = c9447p.f34058r;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements RecyclerView.InterfaceC9417r {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent motionEvent) {
            C9447p c9447p = C9447p.this;
            c9447p.f34064x.f84713a.onTouchEvent(motionEvent);
            VelocityTracker velocityTracker = c9447p.f34060t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (c9447p.f34052l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(c9447p.f34052l);
            if (iFindPointerIndex >= 0) {
                c9447p.m13754k(actionMasked, iFindPointerIndex, motionEvent);
            }
            RecyclerView.AbstractC9399D abstractC9399D = c9447p.f34043c;
            if (abstractC9399D == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        c9447p.m13763u(c9447p.f34055o, iFindPointerIndex, motionEvent);
                        c9447p.m13759q(abstractC9399D);
                        RecyclerView recyclerView2 = c9447p.f34058r;
                        a aVar = c9447p.f34059s;
                        recyclerView2.removeCallbacks(aVar);
                        aVar.run();
                        c9447p.f34058r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == c9447p.f34052l) {
                        c9447p.f34052l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        c9447p.m13763u(c9447p.f34055o, actionIndex, motionEvent);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = c9447p.f34060t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            c9447p.m13761s(null, 0);
            c9447p.f34052l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView recyclerView, MotionEvent motionEvent) {
            int iFindPointerIndex;
            C9447p c9447p = C9447p.this;
            c9447p.f34064x.f84713a.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            f fVar = null;
            if (actionMasked == 0) {
                c9447p.f34052l = motionEvent.getPointerId(0);
                c9447p.f34044d = motionEvent.getX();
                c9447p.f34045e = motionEvent.getY();
                VelocityTracker velocityTracker = c9447p.f34060t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                c9447p.f34060t = VelocityTracker.obtain();
                if (c9447p.f34043c == null) {
                    ArrayList arrayList = c9447p.f34056p;
                    if (!arrayList.isEmpty()) {
                        View viewM13757n = c9447p.m13757n(motionEvent);
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            f fVar2 = (f) arrayList.get(size);
                            if (fVar2.f34081e.f33718a == viewM13757n) {
                                fVar = fVar2;
                                break;
                            }
                        }
                    }
                    if (fVar != null) {
                        c9447p.f34044d -= fVar.f34085j;
                        c9447p.f34045e -= fVar.f34086k;
                        RecyclerView.AbstractC9399D abstractC9399D = fVar.f34081e;
                        c9447p.m13756m(abstractC9399D, true);
                        if (c9447p.f34041a.remove(abstractC9399D.f33718a)) {
                            c9447p.f34053m.mo13769c(c9447p.f34058r, abstractC9399D);
                        }
                        c9447p.m13761s(abstractC9399D, fVar.f34082f);
                        c9447p.m13763u(c9447p.f34055o, 0, motionEvent);
                    }
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                c9447p.f34052l = -1;
                c9447p.m13761s(null, 0);
            } else {
                int i10 = c9447p.f34052l;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    c9447p.m13754k(actionMasked, iFindPointerIndex, motionEvent);
                }
            }
            VelocityTracker velocityTracker2 = c9447p.f34060t;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return c9447p.f34043c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
            if (z10) {
                C9447p.this.m13761s(null, 0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends f {

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ int f34069H;

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ RecyclerView.AbstractC9399D f34070L;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView.AbstractC9399D abstractC9399D, int i10, float f10, float f11, float f12, float f13, int i11, RecyclerView.AbstractC9399D abstractC9399D2) {
            super(abstractC9399D, i10, f10, f11, f12, f13);
            this.f34069H = i11;
            this.f34070L = abstractC9399D2;
        }

        @Override // androidx.recyclerview.widget.C9447p.f, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f34087l) {
                return;
            }
            int i10 = this.f34069H;
            RecyclerView.AbstractC9399D abstractC9399D = this.f34070L;
            C9447p c9447p = C9447p.this;
            if (i10 <= 0) {
                c9447p.f34053m.mo13769c(c9447p.f34058r, abstractC9399D);
            } else {
                c9447p.f34041a.add(abstractC9399D.f33718a);
                this.f34084h = true;
                if (i10 > 0) {
                    c9447p.f34058r.post(new RunnableC9448q(c9447p, this, i10));
                }
            }
            View view = c9447p.f34063w;
            View view2 = abstractC9399D.f33718a;
            if (view == view2) {
                c9447p.m13760r(view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a */
        public boolean f34075a = true;

        public e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            C9447p c9447p;
            View viewM13757n;
            RecyclerView.AbstractC9399D abstractC9399DM13453N;
            if (!this.f34075a || (viewM13757n = (c9447p = C9447p.this).m13757n(motionEvent)) == null || (abstractC9399DM13453N = c9447p.f34058r.m13453N(viewM13757n)) == null) {
                return;
            }
            d dVar = c9447p.f34053m;
            RecyclerView recyclerView = c9447p.f34058r;
            int iMo3723g = dVar.mo3723g(recyclerView, abstractC9399DM13453N);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if ((d.m13764d(iMo3723g, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i10 = c9447p.f34052l;
                if (pointerId == i10) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    c9447p.f34044d = x10;
                    c9447p.f34045e = y10;
                    c9447p.f34049i = 0.0f;
                    c9447p.f34048h = 0.0f;
                    if (c9447p.f34053m.mo13774m()) {
                        c9447p.m13761s(abstractC9399DM13453N, 2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        /* JADX INFO: renamed from: f */
        void mo13399f(View view, View view2);
    }

    public C9447p(d dVar) {
        this.f34053m = dVar;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m13751p(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: b */
    public final void mo506b(View view) {
        m13760r(view);
        RecyclerView.AbstractC9399D abstractC9399DM13453N = this.f34058r.m13453N(view);
        if (abstractC9399DM13453N == null) {
            return;
        }
        RecyclerView.AbstractC9399D abstractC9399D = this.f34043c;
        if (abstractC9399D != null && abstractC9399DM13453N == abstractC9399D) {
            m13761s(null, 0);
            return;
        }
        m13756m(abstractC9399DM13453N, false);
        if (this.f34041a.remove(abstractC9399DM13453N.f33718a)) {
            this.f34053m.mo13769c(this.f34058r, abstractC9399DM13453N);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        rect.setEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public final void mo9555g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        float f10;
        float f11;
        if (this.f34043c != null) {
            float[] fArr = this.f34042b;
            m13758o(fArr);
            float f12 = fArr[0];
            f10 = fArr[1];
            f11 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        RecyclerView.AbstractC9399D abstractC9399D = this.f34043c;
        ArrayList arrayList = this.f34056p;
        int i10 = this.f34054n;
        d dVar = this.f34053m;
        dVar.getClass();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            float f13 = fVar.f34077a;
            float f14 = fVar.f34079c;
            RecyclerView.AbstractC9399D abstractC9399D2 = fVar.f34081e;
            if (f13 == f14) {
                fVar.f34085j = abstractC9399D2.f33718a.getTranslationX();
            } else {
                fVar.f34085j = C2282P.m3637a(f14, f13, fVar.f34089y, f13);
            }
            float f15 = fVar.f34078b;
            float f16 = fVar.f34080d;
            if (f15 == f16) {
                fVar.f34086k = abstractC9399D2.f33718a.getTranslationY();
            } else {
                fVar.f34086k = C2282P.m3637a(f16, f15, fVar.f34089y, f15);
            }
            int iSave = canvas.save();
            dVar.mo3724o(canvas, recyclerView, fVar.f34081e, fVar.f34085j, fVar.f34086k, fVar.f34082f, false);
            canvas.restoreToCount(iSave);
        }
        if (abstractC9399D != null) {
            int iSave2 = canvas.save();
            dVar.mo3724o(canvas, recyclerView, abstractC9399D, f11, f10, i10, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: h */
    public final void mo13265h(Canvas canvas, RecyclerView recyclerView) {
        float f10;
        boolean z10 = false;
        if (this.f34043c != null) {
            float[] fArr = this.f34042b;
            m13758o(fArr);
            float f11 = fArr[0];
            f10 = fArr[1];
        } else {
            f10 = 0.0f;
        }
        float f12 = f10;
        RecyclerView.AbstractC9399D abstractC9399D = this.f34043c;
        ArrayList arrayList = this.f34056p;
        int i10 = this.f34054n;
        d dVar = this.f34053m;
        dVar.getClass();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            int iSave = canvas.save();
            dVar.mo13775p(canvas, recyclerView, fVar.f34081e, fVar.f34086k, fVar.f34082f, false);
            canvas.restoreToCount(iSave);
        }
        if (abstractC9399D != null) {
            int iSave2 = canvas.save();
            dVar.mo13775p(canvas, recyclerView, abstractC9399D, f12, i10, true);
            canvas.restoreToCount(iSave2);
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            f fVar2 = (f) arrayList.get(i12);
            boolean z11 = fVar2.f34088x;
            if (z11 && !fVar2.f34084h) {
                arrayList.remove(i12);
            } else if (!z11) {
                z10 = true;
            }
        }
        if (z10) {
            recyclerView.invalidate();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m13752i(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f34058r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        b bVar = this.f34066z;
        if (recyclerView2 != null) {
            recyclerView2.m13477i0(this);
            this.f34058r.m13481k0(bVar);
            ArrayList arrayList = this.f34058r.f33687i0;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            ArrayList arrayList2 = this.f34056p;
            int size = arrayList2.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                f fVar = (f) arrayList2.get(0);
                fVar.f34083g.cancel();
                this.f34053m.mo13769c(this.f34058r, fVar.f34081e);
            }
            arrayList2.clear();
            this.f34063w = null;
            VelocityTracker velocityTracker = this.f34060t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f34060t = null;
            }
            e eVar = this.f34065y;
            if (eVar != null) {
                eVar.f34075a = false;
                this.f34065y = null;
            }
            if (this.f34064x != null) {
                this.f34064x = null;
            }
        }
        this.f34058r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f34046f = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_velocity);
            this.f34047g = resources.getDimension(R.dimen.item_touch_helper_swipe_escape_max_velocity);
            this.f34057q = ViewConfiguration.get(this.f34058r.getContext()).getScaledTouchSlop();
            this.f34058r.m13472g(this);
            this.f34058r.m13476i(bVar);
            this.f34058r.m13474h(this);
            this.f34065y = new e();
            this.f34064x = new C24884f(this.f34058r.getContext(), this.f34065y);
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m13753j(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f34048h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f34060t;
        d dVar = this.f34053m;
        if (velocityTracker != null && this.f34052l > -1) {
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, dVar.mo3716j(this.f34047g));
            float xVelocity = this.f34060t.getXVelocity(this.f34052l);
            float yVelocity = this.f34060t.getYVelocity(this.f34052l);
            int i12 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && fAbs >= dVar.mo3715h(this.f34046f) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float fMo13771i = dVar.mo13771i(abstractC9399D) * this.f34058r.getWidth();
        if ((i10 & i11) == 0 || Math.abs(this.f34048h) <= fMo13771i) {
            return 0;
        }
        return i11;
    }

    /* JADX INFO: renamed from: k */
    public final void m13754k(int i10, int i11, MotionEvent motionEvent) {
        View viewM13757n;
        if (this.f34043c == null && i10 == 2 && this.f34054n != 2) {
            d dVar = this.f34053m;
            if (dVar.mo13773l() && this.f34058r.getScrollState() != 1) {
                RecyclerView.AbstractC9413n layoutManager = this.f34058r.getLayoutManager();
                int i12 = this.f34052l;
                RecyclerView.AbstractC9399D abstractC9399DM13453N = null;
                if (i12 != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i12);
                    float x10 = motionEvent.getX(iFindPointerIndex) - this.f34044d;
                    float y10 = motionEvent.getY(iFindPointerIndex) - this.f34045e;
                    float fAbs = Math.abs(x10);
                    float fAbs2 = Math.abs(y10);
                    float f10 = this.f34057q;
                    if ((fAbs >= f10 || fAbs2 >= f10) && ((fAbs <= fAbs2 || !layoutManager.mo13412r()) && ((fAbs2 <= fAbs || !layoutManager.mo13414s()) && (viewM13757n = m13757n(motionEvent)) != null))) {
                        abstractC9399DM13453N = this.f34058r.m13453N(viewM13757n);
                    }
                }
                if (abstractC9399DM13453N == null) {
                    return;
                }
                RecyclerView recyclerView = this.f34058r;
                int iMo3723g = dVar.mo3723g(recyclerView, abstractC9399DM13453N);
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                int iM13764d = (d.m13764d(iMo3723g, recyclerView.getLayoutDirection()) & 65280) >> 8;
                if (iM13764d == 0) {
                    return;
                }
                float x11 = motionEvent.getX(i11);
                float y11 = motionEvent.getY(i11);
                float f11 = x11 - this.f34044d;
                float f12 = y11 - this.f34045e;
                float fAbs3 = Math.abs(f11);
                float fAbs4 = Math.abs(f12);
                float f13 = this.f34057q;
                if (fAbs3 >= f13 || fAbs4 >= f13) {
                    if (fAbs3 > fAbs4) {
                        if (f11 < 0.0f && (iM13764d & 4) == 0) {
                            return;
                        }
                        if (f11 > 0.0f && (iM13764d & 8) == 0) {
                            return;
                        }
                    } else {
                        if (f12 < 0.0f && (iM13764d & 1) == 0) {
                            return;
                        }
                        if (f12 > 0.0f && (iM13764d & 2) == 0) {
                            return;
                        }
                    }
                    this.f34049i = 0.0f;
                    this.f34048h = 0.0f;
                    this.f34052l = motionEvent.getPointerId(0);
                    m13761s(abstractC9399DM13453N, 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m13755l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f34049i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f34060t;
        d dVar = this.f34053m;
        if (velocityTracker != null && this.f34052l > -1) {
            velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, dVar.mo3716j(this.f34047g));
            float xVelocity = this.f34060t.getXVelocity(this.f34052l);
            float yVelocity = this.f34060t.getYVelocity(this.f34052l);
            int i12 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && fAbs >= dVar.mo3715h(this.f34046f) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float fMo13771i = dVar.mo13771i(abstractC9399D) * this.f34058r.getHeight();
        if ((i10 & i11) == 0 || Math.abs(this.f34049i) <= fMo13771i) {
            return 0;
        }
        return i11;
    }

    /* JADX INFO: renamed from: m */
    public final void m13756m(RecyclerView.AbstractC9399D abstractC9399D, boolean z10) {
        ArrayList arrayList = this.f34056p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f fVar = (f) arrayList.get(size);
            if (fVar.f34081e == abstractC9399D) {
                fVar.f34087l |= z10;
                if (!fVar.f34088x) {
                    fVar.f34083g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final View m13757n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.AbstractC9399D abstractC9399D = this.f34043c;
        if (abstractC9399D != null) {
            float f10 = this.f34050j + this.f34048h;
            float f11 = this.f34051k + this.f34049i;
            View view = abstractC9399D.f33718a;
            if (m13751p(view, x10, y10, f10, f11)) {
                return view;
            }
        }
        ArrayList arrayList = this.f34056p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f fVar = (f) arrayList.get(size);
            View view2 = fVar.f34081e.f33718a;
            if (m13751p(view2, x10, y10, fVar.f34085j, fVar.f34086k)) {
                return view2;
            }
        }
        return this.f34058r.m13446E(x10, y10);
    }

    /* JADX INFO: renamed from: o */
    public final void m13758o(float[] fArr) {
        if ((this.f34055o & 12) != 0) {
            fArr[0] = (this.f34050j + this.f34048h) - this.f34043c.f33718a.getLeft();
        } else {
            fArr[0] = this.f34043c.f33718a.getTranslationX();
        }
        if ((this.f34055o & 3) != 0) {
            fArr[1] = (this.f34051k + this.f34049i) - this.f34043c.f33718a.getTop();
        } else {
            fArr[1] = this.f34043c.f33718a.getTranslationY();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m13759q(RecyclerView.AbstractC9399D abstractC9399D) {
        int i10;
        int i11;
        View view;
        if (!this.f34058r.isLayoutRequested() && this.f34054n == 2) {
            d dVar = this.f34053m;
            dVar.mo13770f(abstractC9399D);
            int i12 = (int) (this.f34050j + this.f34048h);
            int i13 = (int) (this.f34051k + this.f34049i);
            float fAbs = Math.abs(i13 - abstractC9399D.f33718a.getTop());
            View view2 = abstractC9399D.f33718a;
            if (fAbs >= view2.getHeight() * 0.5f || Math.abs(i12 - view2.getLeft()) >= view2.getWidth() * 0.5f) {
                ArrayList arrayList = this.f34061u;
                if (arrayList == null) {
                    this.f34061u = new ArrayList();
                    this.f34062v = new ArrayList();
                } else {
                    arrayList.clear();
                    this.f34062v.clear();
                }
                int iRound = Math.round(this.f34050j + this.f34048h);
                int iRound2 = Math.round(this.f34051k + this.f34049i);
                int width = view2.getWidth() + iRound;
                int height = view2.getHeight() + iRound2;
                int i14 = (iRound + width) / 2;
                int i15 = (iRound2 + height) / 2;
                RecyclerView.AbstractC9413n layoutManager = this.f34058r.getLayoutManager();
                int iM13579J = layoutManager.m13579J();
                int i16 = 0;
                while (i16 < iM13579J) {
                    View viewM13578I = layoutManager.m13578I(i16);
                    if (viewM13578I == view2) {
                        i10 = i16;
                    } else {
                        i10 = i16;
                        if (viewM13578I.getBottom() >= iRound2 && viewM13578I.getTop() <= height && viewM13578I.getRight() >= iRound && viewM13578I.getLeft() <= width) {
                            RecyclerView.AbstractC9399D abstractC9399DM13453N = this.f34058r.m13453N(viewM13578I);
                            i11 = iRound;
                            view = view2;
                            if (dVar.mo13767a(this.f34058r, this.f34043c, abstractC9399DM13453N)) {
                                int iAbs = Math.abs(i14 - ((viewM13578I.getRight() + viewM13578I.getLeft()) / 2));
                                int iAbs2 = Math.abs(i15 - ((viewM13578I.getBottom() + viewM13578I.getTop()) / 2));
                                int i17 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                                int size = this.f34061u.size();
                                int i18 = 0;
                                int i19 = 0;
                                while (i19 < size) {
                                    int i20 = size;
                                    if (i17 <= ((Integer) this.f34062v.get(i19)).intValue()) {
                                        break;
                                    }
                                    i18++;
                                    i19++;
                                    size = i20;
                                }
                                this.f34061u.add(i18, abstractC9399DM13453N);
                                this.f34062v.add(i18, Integer.valueOf(i17));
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
                ArrayList arrayList2 = this.f34061u;
                if (arrayList2.size() == 0) {
                    return;
                }
                RecyclerView.AbstractC9399D abstractC9399DMo13768b = dVar.mo13768b(abstractC9399D, arrayList2, i12, i13);
                if (abstractC9399DMo13768b == null) {
                    this.f34061u.clear();
                    this.f34062v.clear();
                    return;
                }
                int iM13513b = abstractC9399DMo13768b.m13513b();
                int iM13513b2 = abstractC9399D.m13513b();
                if (dVar.mo3725q(this.f34058r, abstractC9399D, abstractC9399DMo13768b)) {
                    this.f34053m.mo13776r(this.f34058r, abstractC9399D, iM13513b2, abstractC9399DMo13768b, iM13513b, i12, i13);
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m13760r(View view) {
        if (view == this.f34063w) {
            this.f34063w = null;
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
    /* JADX INFO: renamed from: s */
    public final void m13761s(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        ?? r10;
        ?? r13;
        boolean z10;
        ?? r14;
        ?? r11;
        int iM13755l;
        char c10;
        float fSignum;
        Object obj;
        long j10;
        if (abstractC9399D == this.f34043c && i10 == this.f34054n) {
            return;
        }
        this.f34040B = Long.MIN_VALUE;
        int i11 = this.f34054n;
        m13756m(abstractC9399D, true);
        this.f34054n = i10;
        if (i10 == 2) {
            if (abstractC9399D == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f34063w = abstractC9399D.f33718a;
        }
        int i12 = (1 << ((i10 * 8) + 8)) - 1;
        ?? r12 = this.f34043c;
        ?? r15 = this.f34053m;
        if (r12 != 0) {
            View view = r12.f33718a;
            if (view.getParent() != null) {
                if (i11 == 2 || this.f34054n == 2) {
                    iM13755l = 0;
                } else {
                    int iMo3723g = r15.mo3723g(this.f34058r, r12);
                    RecyclerView recyclerView = this.f34058r;
                    WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                    int iM13764d = (d.m13764d(iMo3723g, recyclerView.getLayoutDirection()) & 65280) >> 8;
                    if (iM13764d == 0) {
                        iM13755l = 0;
                    } else {
                        int i13 = (iMo3723g & 65280) >> 8;
                        if (Math.abs(this.f34048h) > Math.abs(this.f34049i)) {
                            iM13755l = m13753j(r12, iM13764d);
                            if (iM13755l <= 0) {
                                iM13755l = m13755l(r12, iM13764d);
                                if (iM13755l <= 0) {
                                    iM13755l = 0;
                                }
                            } else if ((i13 & iM13755l) == 0) {
                                iM13755l = d.m13765e(iM13755l, this.f34058r.getLayoutDirection());
                            }
                        } else {
                            iM13755l = m13755l(r12, iM13764d);
                            if (iM13755l <= 0) {
                                iM13755l = m13753j(r12, iM13764d);
                                if (iM13755l <= 0) {
                                    iM13755l = 0;
                                } else if ((i13 & iM13755l) == 0) {
                                    iM13755l = d.m13765e(iM13755l, this.f34058r.getLayoutDirection());
                                }
                            }
                        }
                    }
                }
                VelocityTracker velocityTracker = this.f34060t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f34060t = null;
                }
                char c11 = 4;
                float fSignum2 = 0.0f;
                if (iM13755l == 1 || iM13755l == 2) {
                    c10 = 0;
                    fSignum = Math.signum(this.f34049i) * this.f34058r.getHeight();
                    obj = null;
                } else if (iM13755l == 4 || iM13755l == 8 || iM13755l == 16 || iM13755l == 32) {
                    c10 = 0;
                    obj = null;
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f34048h) * this.f34058r.getWidth();
                } else {
                    obj = null;
                    c10 = 0;
                    fSignum = 0.0f;
                }
                if (i11 == 2) {
                    c11 = '\b';
                } else if (iM13755l > 0) {
                    c11 = 2;
                }
                float[] fArr = this.f34042b;
                m13758o(fArr);
                char c12 = c11;
                ?? r16 = c10;
                c cVar = new c(r12, i11, fArr[c10], fArr[1], fSignum2, fSignum, iM13755l, r12);
                RecyclerView recyclerView2 = this.f34058r;
                r15.getClass();
                RecyclerView.AbstractC9410k itemAnimator = recyclerView2.getItemAnimator();
                if (itemAnimator == null) {
                    j10 = c12 == '\b' ? 200L : 250L;
                } else {
                    j10 = c12 == '\b' ? itemAnimator.f33748e : itemAnimator.f33747d;
                }
                ValueAnimator valueAnimator = cVar.f34083g;
                valueAnimator.setDuration(j10);
                this.f34056p.add(cVar);
                r12.m13527p(r16);
                valueAnimator.start();
                r11 = r15;
                z10 = true;
                r14 = r16;
            } else {
                r14 = 0;
                m13760r(view);
                ?? r17 = r15;
                r17.mo13769c(this.f34058r, r12);
                z10 = false;
                r11 = r17;
            }
            this.f34043c = null;
            r10 = r11;
            r13 = r14;
        } else {
            r10 = r15;
            r13 = 0;
            z10 = false;
        }
        if (abstractC9399D != null) {
            RecyclerView recyclerView3 = this.f34058r;
            int iMo3723g2 = r10.mo3723g(recyclerView3, abstractC9399D);
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            this.f34055o = (d.m13764d(iMo3723g2, recyclerView3.getLayoutDirection()) & i12) >> (this.f34054n * 8);
            View view2 = abstractC9399D.f33718a;
            this.f34050j = view2.getLeft();
            this.f34051k = view2.getTop();
            this.f34043c = abstractC9399D;
            if (i10 == 2) {
                view2.performHapticFeedback(r13 == true ? 1 : 0);
            }
        }
        ?? parent = this.f34058r.getParent();
        if (parent != 0) {
            ?? r18 = r13;
            if (this.f34043c != null) {
                r18 = 1;
            }
            parent.requestDisallowInterceptTouchEvent(r18);
        }
        if (!z10) {
            this.f34058r.getLayoutManager().f33760f = true;
        }
        r10.mo13777s(this.f34043c, this.f34054n);
        this.f34058r.invalidate();
    }

    /* JADX INFO: renamed from: t */
    public final void m13762t(RecyclerView.AbstractC9399D abstractC9399D) {
        d dVar = this.f34053m;
        RecyclerView recyclerView = this.f34058r;
        int iMo3723g = dVar.mo3723g(recyclerView, abstractC9399D);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if ((d.m13764d(iMo3723g, recyclerView.getLayoutDirection()) & 16711680) == 0 || abstractC9399D.f33718a.getParent() != this.f34058r) {
            return;
        }
        VelocityTracker velocityTracker = this.f34060t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f34060t = VelocityTracker.obtain();
        this.f34049i = 0.0f;
        this.f34048h = 0.0f;
        m13761s(abstractC9399D, 2);
    }

    /* JADX INFO: renamed from: u */
    public final void m13763u(int i10, int i11, MotionEvent motionEvent) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f34044d;
        this.f34048h = f10;
        this.f34049i = y10 - this.f34045e;
        if ((i10 & 4) == 0) {
            this.f34048h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f34048h = Math.min(0.0f, this.f34048h);
        }
        if ((i10 & 1) == 0) {
            this.f34049i = Math.max(0.0f, this.f34049i);
        }
        if ((i10 & 2) == 0) {
            this.f34049i = Math.min(0.0f, this.f34049i);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {

        /* JADX INFO: renamed from: b */
        public static final a f34072b = new a();

        /* JADX INFO: renamed from: c */
        public static final b f34073c = new b();

        /* JADX INFO: renamed from: a */
        public int f34074a = -1;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.p$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.p$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        /* JADX INFO: renamed from: d */
        public static int m13764d(int i10, int i11) {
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

        /* JADX INFO: renamed from: e */
        public static int m13765e(int i10, int i11) {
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

        /* JADX INFO: renamed from: n */
        public static int m13766n(int i10, int i11) {
            int i12 = i11 | i10;
            return (i10 << 16) | (i11 << 8) | i12;
        }

        /* JADX INFO: renamed from: a */
        public boolean mo13767a(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC9399D mo13768b(RecyclerView.AbstractC9399D abstractC9399D, ArrayList arrayList, int i10, int i11) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = abstractC9399D.f33718a.getWidth() + i10;
            View view = abstractC9399D.f33718a;
            int height = view.getHeight() + i11;
            int left2 = i10 - view.getLeft();
            int top2 = i11 - view.getTop();
            int size = arrayList.size();
            RecyclerView.AbstractC9399D abstractC9399D2 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.AbstractC9399D abstractC9399D3 = (RecyclerView.AbstractC9399D) arrayList.get(i13);
                if (left2 > 0 && (right = abstractC9399D3.f33718a.getRight() - width) < 0 && abstractC9399D3.f33718a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs4;
                }
                if (left2 < 0 && (left = abstractC9399D3.f33718a.getLeft() - i10) > 0 && abstractC9399D3.f33718a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs3;
                }
                if (top2 < 0 && (top = abstractC9399D3.f33718a.getTop() - i11) > 0 && abstractC9399D3.f33718a.getTop() < view.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = abstractC9399D3.f33718a.getBottom() - height) < 0 && abstractC9399D3.f33718a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    abstractC9399D2 = abstractC9399D3;
                    i12 = iAbs;
                }
            }
            return abstractC9399D2;
        }

        /* JADX INFO: renamed from: c */
        public void mo13769c(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D) {
            View view = abstractC9399D.f33718a;
            Object tag = view.getTag(R.id.item_touch_helper_previous_elevation);
            if (tag instanceof Float) {
                float fFloatValue = ((Float) tag).floatValue();
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.d.m30942k(view, fFloatValue);
            }
            view.setTag(R.id.item_touch_helper_previous_elevation, null);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }

        /* JADX INFO: renamed from: g */
        public abstract int mo3723g(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D);

        /* JADX INFO: renamed from: i */
        public float mo13771i(RecyclerView.AbstractC9399D abstractC9399D) {
            return 0.5f;
        }

        /* JADX INFO: renamed from: k */
        public int mo13772k(RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            if (this.f34074a == -1) {
                this.f34074a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
            }
            int interpolation = (int) (f34072b.getInterpolation(j10 <= AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS ? j10 / 2000.0f : 1.0f) * ((int) (f34073c.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)) * ((int) Math.signum(i11)) * this.f34074a)));
            if (interpolation == 0) {
                return i11 > 0 ? 1 : -1;
            }
            return interpolation;
        }

        /* JADX INFO: renamed from: l */
        public boolean mo13773l() {
            return !(this instanceof C18070e);
        }

        /* JADX INFO: renamed from: m */
        public boolean mo13774m() {
            return !(this instanceof C18070e);
        }

        /* JADX INFO: renamed from: o */
        public void mo3724o(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, float f10, float f11, int i10, boolean z10) {
            View view = abstractC9399D.f33718a;
            if (z10 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                Float fValueOf = Float.valueOf(C24861E.d.m30935d(view));
                int childCount = recyclerView.getChildCount();
                float f12 = 0.0f;
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = recyclerView.getChildAt(i11);
                    if (childAt != view) {
                        WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                        float fM30935d = C24861E.d.m30935d(childAt);
                        if (fM30935d > f12) {
                            f12 = fM30935d;
                        }
                    }
                }
                C24861E.d.m30942k(view, f12 + 1.0f);
                view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
            }
            view.setTranslationX(f10);
            view.setTranslationY(f11);
        }

        /* JADX INFO: renamed from: p */
        public void mo13775p(Canvas canvas, RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.AbstractC9399D abstractC9399D, float f10, int i10, boolean z10) {
            View view = abstractC9399D.f33718a;
        }

        /* JADX INFO: renamed from: q */
        public abstract boolean mo3725q(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, RecyclerView.AbstractC9399D abstractC9399D2);

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: r */
        public void mo13776r(RecyclerView recyclerView, RecyclerView.AbstractC9399D abstractC9399D, int i10, RecyclerView.AbstractC9399D abstractC9399D2, int i11, int i12, int i13) {
            RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
            boolean z10 = layoutManager instanceof g;
            View view = abstractC9399D2.f33718a;
            if (z10) {
                ((g) layoutManager).mo13399f(abstractC9399D.f33718a, view);
                return;
            }
            if (layoutManager.mo13412r()) {
                if (RecyclerView.AbstractC9413n.m13561O(view) <= recyclerView.getPaddingLeft()) {
                    recyclerView.m13491q0(i11);
                }
                if (RecyclerView.AbstractC9413n.m13564R(view) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.m13491q0(i11);
                }
            }
            if (layoutManager.mo13414s()) {
                if (RecyclerView.AbstractC9413n.m13565S(view) <= recyclerView.getPaddingTop()) {
                    recyclerView.m13491q0(i11);
                }
                if (RecyclerView.AbstractC9413n.m13560M(view) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.m13491q0(i11);
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public abstract void mo3726t(RecyclerView.AbstractC9399D abstractC9399D, int i10);

        /* JADX INFO: renamed from: f */
        public void mo13770f(RecyclerView.AbstractC9399D abstractC9399D) {
        }

        /* JADX INFO: renamed from: h */
        public float mo3715h(float f10) {
            return f10;
        }

        /* JADX INFO: renamed from: j */
        public float mo3716j(float f10) {
            return f10;
        }

        /* JADX INFO: renamed from: s */
        public void mo13777s(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        public final float f34077a;

        /* JADX INFO: renamed from: b */
        public final float f34078b;

        /* JADX INFO: renamed from: c */
        public final float f34079c;

        /* JADX INFO: renamed from: d */
        public final float f34080d;

        /* JADX INFO: renamed from: e */
        public final RecyclerView.AbstractC9399D f34081e;

        /* JADX INFO: renamed from: f */
        public final int f34082f;

        /* JADX INFO: renamed from: g */
        public final ValueAnimator f34083g;

        /* JADX INFO: renamed from: h */
        public boolean f34084h;

        /* JADX INFO: renamed from: j */
        public float f34085j;

        /* JADX INFO: renamed from: k */
        public float f34086k;

        /* JADX INFO: renamed from: l */
        public boolean f34087l = false;

        /* JADX INFO: renamed from: x */
        public boolean f34088x = false;

        /* JADX INFO: renamed from: y */
        public float f34089y;

        public f(RecyclerView.AbstractC9399D abstractC9399D, int i10, float f10, float f11, float f12, float f13) {
            this.f34082f = i10;
            this.f34081e = abstractC9399D;
            this.f34077a = f10;
            this.f34078b = f11;
            this.f34079c = f12;
            this.f34080d = f13;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f34083g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new C9449r(this));
            valueAnimatorOfFloat.setTarget(abstractC9399D.f33718a);
            valueAnimatorOfFloat.addListener(this);
            this.f34089y = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f34089y = 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f34088x) {
                this.f34081e.m13527p(true);
            }
            this.f34088x = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: d */
    public final void mo507d(View view) {
    }
}
