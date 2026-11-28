package com.apple.android.music.library;

import N6.k;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import java.util.HashMap;
import java.util.Vector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FastScroller extends LinearLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static boolean f43640H = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f43641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f43642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f43643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView f43644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f43645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Vector<k> f43647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f43648h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public GestureDetector f43649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f43650k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f43651x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p120f9.b f43652y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean zOnTouchEvent = FastScroller.this.f43649j.onTouchEvent(motionEvent);
            if (!zOnTouchEvent && motionEvent.getAction() == 1) {
                FastScroller.f43640H = false;
            }
            return zOnTouchEvent;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                FastScroller.f43640H = true;
                motionEvent.getY();
                FastScroller fastScroller = FastScroller.this;
                fastScroller.getClass();
                FastScroller.c(fastScroller);
                if (fastScroller.f43643c.getVisibility() != 0) {
                    fastScroller.f43643c.setVisibility(0);
                }
                fastScroller.l = true;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            FastScroller fastScroller = FastScroller.this;
            fastScroller.getClass();
            fastScroller.setPosition(motionEvent2.getY());
            fastScroller.setRecyclerViewPosition(motionEvent2.getY());
            FastScroller.c(fastScroller);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclerView f43656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FastScroller f43657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f43658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Handler f43659d = new Handler();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f43660e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final a f43661f = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d dVar = d.this;
                dVar.f43659d.removeCallbacks(this);
                dVar.f43657b.setVisibility(8);
            }
        }

        public d(RecyclerView recyclerView, FastScroller fastScroller) {
            this.f43656a = recyclerView;
            this.f43657b = fastScroller;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(RecyclerView recyclerView, int i10) {
            this.f43660e = true;
            a aVar = this.f43661f;
            Handler handler = this.f43659d;
            if (i10 == 0) {
                handler.postDelayed(aVar, 1200L);
                return;
            }
            handler.removeCallbacks(aVar);
            FastScroller fastScroller = this.f43657b;
            if (fastScroller.isActivated()) {
                fastScroller.setVisibility(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            FastScroller fastScroller = this.f43657b;
            if (fastScroller.f43651x || !this.f43660e) {
                return;
            }
            if (fastScroller.isActivated()) {
                fastScroller.setVisibility(0);
            }
            fastScroller.getScrollBase().setVisibility(0);
            fastScroller.getBubble().setVisibility(0);
            RecyclerView recyclerView2 = this.f43656a;
            int iM = RecyclerView.M(recyclerView2.getChildAt(0));
            int childCount = recyclerView2.getChildCount() + iM;
            int iD = recyclerView2.getAdapter().d();
            if (iM == 0) {
                iM = 0;
            } else {
                int i12 = iD - 1;
                if (childCount == i12) {
                    iM = i12;
                }
            }
            float f10 = iM / iD;
            if (FastScroller.f43640H) {
                FastScroller.c(fastScroller);
                fastScroller.getScrollBase().setVisibility(0);
            } else {
                fastScroller.setPosition(this.f43658c * f10);
                fastScroller.getScrollBase().setVisibility(4);
            }
        }
    }

    public FastScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43648h = new HashMap();
        this.f43651x = false;
        f(context);
    }

    public static void c(FastScroller fastScroller) {
        Vector<k> vector = fastScroller.f43647g;
        if (vector == null || vector.size() <= 0 || fastScroller.f43642b.getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = fastScroller.f43642b;
        view.setPivotX(view.getWidth());
        View view2 = fastScroller.f43642b;
        view2.setPivotY(view2.getHeight());
        fastScroller.f43642b.setVisibility(0);
        animatorSet.playTogether(ObjectAnimator.ofFloat(fastScroller.f43642b, "scaleX", 0.0f, 1.0f).setDuration(100L), ObjectAnimator.ofFloat(fastScroller.f43642b, "scaleY", 0.0f, 1.0f).setDuration(100L), ObjectAnimator.ofFloat(fastScroller.f43642b, "alpha", 0.0f, 1.0f).setDuration(100L));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPosition(float f10) {
        int i10 = this.f43646f;
        if (i10 != 0) {
            float f11 = f10 / i10;
            int height = this.f43641a.getHeight();
            this.f43641a.setVisibility(0);
            int i11 = this.f43646f - height;
            this.f43641a.setY(Math.min(Math.max(0, (int) (i11 * f11)), i11));
            int height2 = this.f43642b.getHeight();
            View view = this.f43642b;
            int i12 = this.f43646f - height2;
            view.setY(Math.min(Math.max(0, (int) (i12 * f11)), i12));
            if (!f43640H) {
                this.f43642b.setVisibility(4);
            }
            Vector<k> vector = this.f43647g;
            if (vector == null || vector.size() <= 0) {
                this.f43642b.setVisibility(4);
                return;
            }
            if (f43640H) {
                Vector<k> vector2 = this.f43647g;
                String str = this.f43647g.get(vector2 == null ? 0 : e(f11, 0, vector2.size() - 1)).f13203a;
                if (!str.equals(this.f43650k)) {
                    this.f43650k = str;
                    ((TextView) this.f43642b).setText(str);
                }
                this.f43642b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerViewPosition(float f10) {
        RecyclerView recyclerView = this.f43644d;
        if (recyclerView != null) {
            int iD = recyclerView.getAdapter().d();
            float f11 = 0.0f;
            if (this.f43641a.getY() > 0.0f) {
                float y10 = this.f43641a.getY() + this.f43641a.getHeight();
                int i10 = this.f43646f;
                f11 = y10 >= ((float) (i10 + (-5))) ? 1.0f : f10 / i10;
            }
            this.f43644d.q0(Math.min(Math.max(0, (int) (f11 * iD)), iD - 1));
        }
    }

    public final void d() {
        p120f9.b bVar = this.f43652y;
        if (bVar == null) {
            return;
        }
        int itemCount = bVar.getItemCount();
        for (int i10 = 0; i10 < this.f43647g.size(); i10++) {
            this.f43648h.put(Integer.valueOf(i10), Float.valueOf((this.f43647g.get(i10).f13204b + this.f43647g.get(i10).f13205c) / itemCount));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.f43642b.setVisibility(4);
            this.l = false;
            f43640H = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && this.l) {
            this.f43643c.dispatchTouchEvent(motionEvent);
            return true;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        boolean z10 = AppleMusicApplication.a.a().getResources().getBoolean(R.bool.isrtl);
        if (motionEvent.getAction() != 0 || ((z10 || motionEvent.getX() <= this.f43641a.getX()) && (!z10 || motionEvent.getX() >= this.f43641a.getX()))) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f43643c.dispatchTouchEvent(motionEvent);
        this.f43641a.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final int e(float f10, int i10, int i11) {
        int i12 = i11 - i10;
        HashMap map = this.f43648h;
        if (i12 <= 1) {
            return f10 < ((Float) map.get(Integer.valueOf(i10))).floatValue() ? i10 : i11;
        }
        int iCeil = (int) Math.ceil(((double) (i10 + i11)) / 2.0d);
        return f10 < ((Float) map.get(Integer.valueOf(iCeil))).floatValue() ? e(f10, i10, iCeil) : e(f10, iCeil, i11);
    }

    public final void f(Context context) {
        setActivated(true);
        setOrientation(0);
        setClipChildren(false);
        LayoutInflater.from(context).inflate(R.layout.fastscroller, this);
        this.f43641a = findViewById(R.id.fastscroller_bubble);
        this.f43642b = findViewById(R.id.fastscroller_handle);
        this.f43643c = findViewById(R.id.scrollbase);
        this.f43649j = new GestureDetector(context, new c());
        this.f43643c.setOnTouchListener(new a());
        this.f43641a.setOnTouchListener(new b());
    }

    public View getBubble() {
        return this.f43641a;
    }

    public View getHandle() {
        return this.f43642b;
    }

    public View getScrollBase() {
        return this.f43643c;
    }

    public d getScrollListener() {
        return this.f43645e;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f43646f = i11;
        d dVar = this.f43645e;
        if (dVar != null) {
            dVar.f43658c = i11;
        }
    }

    public void setDataSource(p120f9.b bVar) {
        this.f43652y = bVar;
        if (bVar != null) {
            l lVar = bVar.f58023c;
            this.f43647g = lVar != null ? lVar.n() : null;
        }
        Vector<k> vector = this.f43647g;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        d();
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.f43644d = recyclerView;
    }

    public void setScrollListener(d dVar) {
        this.f43645e = dVar;
    }

    public void setSectionsData(Vector<k> vector) {
        this.f43647g = vector;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        d();
    }

    public FastScroller(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43648h = new HashMap();
        this.f43651x = false;
        f(context);
    }
}
