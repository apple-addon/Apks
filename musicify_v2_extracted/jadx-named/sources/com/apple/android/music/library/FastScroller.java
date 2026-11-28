package com.apple.android.music.library;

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
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import java.util.HashMap;
import java.util.Vector;
import p280N6.C3923k;
import p638f9.C18423b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FastScroller extends LinearLayout {

    /* JADX INFO: renamed from: H */
    public static boolean f44865H = false;

    /* JADX INFO: renamed from: a */
    public View f44866a;

    /* JADX INFO: renamed from: b */
    public View f44867b;

    /* JADX INFO: renamed from: c */
    public View f44868c;

    /* JADX INFO: renamed from: d */
    public RecyclerView f44869d;

    /* JADX INFO: renamed from: e */
    public C12572d f44870e;

    /* JADX INFO: renamed from: f */
    public int f44871f;

    /* JADX INFO: renamed from: g */
    public Vector<C3923k> f44872g;

    /* JADX INFO: renamed from: h */
    public final HashMap f44873h;

    /* JADX INFO: renamed from: j */
    public GestureDetector f44874j;

    /* JADX INFO: renamed from: k */
    public String f44875k;

    /* JADX INFO: renamed from: l */
    public boolean f44876l;

    /* JADX INFO: renamed from: x */
    public boolean f44877x;

    /* JADX INFO: renamed from: y */
    public C18423b f44878y;

    /* JADX INFO: renamed from: com.apple.android.music.library.FastScroller$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnTouchListenerC12569a implements View.OnTouchListener {
        public ViewOnTouchListenerC12569a() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            boolean zOnTouchEvent = FastScroller.this.f44874j.onTouchEvent(motionEvent);
            if (!zOnTouchEvent && motionEvent.getAction() == 1) {
                FastScroller.f44865H = false;
            }
            return zOnTouchEvent;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.FastScroller$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnTouchListenerC12570b implements View.OnTouchListener {
        public ViewOnTouchListenerC12570b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() == 0) {
                FastScroller.f44865H = true;
                motionEvent.getY();
                FastScroller fastScroller = FastScroller.this;
                fastScroller.getClass();
                FastScroller.m16404c(fastScroller);
                if (fastScroller.f44868c.getVisibility() != 0) {
                    fastScroller.f44868c.setVisibility(0);
                }
                fastScroller.f44876l = true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.FastScroller$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12571c extends GestureDetector.SimpleOnGestureListener {
        public C12571c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            FastScroller fastScroller = FastScroller.this;
            fastScroller.getClass();
            fastScroller.setPosition(motionEvent2.getY());
            fastScroller.setRecyclerViewPosition(motionEvent2.getY());
            FastScroller.m16404c(fastScroller);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.FastScroller$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12572d extends RecyclerView.AbstractC9418s {

        /* JADX INFO: renamed from: a */
        public final RecyclerView f44882a;

        /* JADX INFO: renamed from: b */
        public final FastScroller f44883b;

        /* JADX INFO: renamed from: c */
        public int f44884c;

        /* JADX INFO: renamed from: d */
        public final Handler f44885d = new Handler();

        /* JADX INFO: renamed from: e */
        public boolean f44886e = false;

        /* JADX INFO: renamed from: f */
        public final a f44887f = new a();

        /* JADX INFO: renamed from: com.apple.android.music.library.FastScroller$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C12572d c12572d = C12572d.this;
                c12572d.f44885d.removeCallbacks(this);
                c12572d.f44883b.setVisibility(8);
            }
        }

        public C12572d(RecyclerView recyclerView, FastScroller fastScroller) {
            this.f44882a = recyclerView;
            this.f44883b = fastScroller;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: a */
        public final void mo13322a(RecyclerView recyclerView, int i10) {
            this.f44886e = true;
            a aVar = this.f44887f;
            Handler handler = this.f44885d;
            if (i10 == 0) {
                handler.postDelayed(aVar, 1200L);
                return;
            }
            handler.removeCallbacks(aVar);
            FastScroller fastScroller = this.f44883b;
            if (fastScroller.isActivated()) {
                fastScroller.setVisibility(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            FastScroller fastScroller = this.f44883b;
            if (fastScroller.f44877x || !this.f44886e) {
                return;
            }
            if (fastScroller.isActivated()) {
                fastScroller.setVisibility(0);
            }
            fastScroller.getScrollBase().setVisibility(0);
            fastScroller.getBubble().setVisibility(0);
            RecyclerView recyclerView2 = this.f44882a;
            int iM13434M = RecyclerView.m13434M(recyclerView2.getChildAt(0));
            int childCount = recyclerView2.getChildCount() + iM13434M;
            int iMo8627d = recyclerView2.getAdapter().mo8627d();
            if (iM13434M == 0) {
                iM13434M = 0;
            } else {
                int i12 = iMo8627d - 1;
                if (childCount == i12) {
                    iM13434M = i12;
                }
            }
            float f10 = iM13434M / iMo8627d;
            if (FastScroller.f44865H) {
                FastScroller.m16404c(fastScroller);
                fastScroller.getScrollBase().setVisibility(0);
            } else {
                fastScroller.setPosition(this.f44884c * f10);
                fastScroller.getScrollBase().setVisibility(4);
            }
        }
    }

    public FastScroller(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f44873h = new HashMap();
        this.f44877x = false;
        m16407f(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m16404c(FastScroller fastScroller) {
        Vector<C3923k> vector = fastScroller.f44872g;
        if (vector == null || vector.size() <= 0 || fastScroller.f44867b.getVisibility() == 0) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        View view = fastScroller.f44867b;
        view.setPivotX(view.getWidth());
        View view2 = fastScroller.f44867b;
        view2.setPivotY(view2.getHeight());
        fastScroller.f44867b.setVisibility(0);
        animatorSet.playTogether(ObjectAnimator.ofFloat(fastScroller.f44867b, "scaleX", 0.0f, 1.0f).setDuration(100L), ObjectAnimator.ofFloat(fastScroller.f44867b, "scaleY", 0.0f, 1.0f).setDuration(100L), ObjectAnimator.ofFloat(fastScroller.f44867b, "alpha", 0.0f, 1.0f).setDuration(100L));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPosition(float f10) {
        int i10 = this.f44871f;
        if (i10 != 0) {
            float f11 = f10 / i10;
            int height = this.f44866a.getHeight();
            this.f44866a.setVisibility(0);
            int i11 = this.f44871f - height;
            this.f44866a.setY(Math.min(Math.max(0, (int) (i11 * f11)), i11));
            int height2 = this.f44867b.getHeight();
            View view = this.f44867b;
            int i12 = this.f44871f - height2;
            view.setY(Math.min(Math.max(0, (int) (i12 * f11)), i12));
            if (!f44865H) {
                this.f44867b.setVisibility(4);
            }
            Vector<C3923k> vector = this.f44872g;
            if (vector == null || vector.size() <= 0) {
                this.f44867b.setVisibility(4);
                return;
            }
            if (f44865H) {
                Vector<C3923k> vector2 = this.f44872g;
                String str = this.f44872g.get(vector2 == null ? 0 : m16406e(f11, 0, vector2.size() - 1)).f13370a;
                if (!str.equals(this.f44875k)) {
                    this.f44875k = str;
                    ((TextView) this.f44867b).setText(str);
                }
                this.f44867b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecyclerViewPosition(float f10) {
        RecyclerView recyclerView = this.f44869d;
        if (recyclerView != null) {
            int iMo8627d = recyclerView.getAdapter().mo8627d();
            float f11 = 0.0f;
            if (this.f44866a.getY() > 0.0f) {
                float y10 = this.f44866a.getY() + this.f44866a.getHeight();
                int i10 = this.f44871f;
                f11 = y10 >= ((float) (i10 + (-5))) ? 1.0f : f10 / i10;
            }
            this.f44869d.m13491q0(Math.min(Math.max(0, (int) (f11 * iMo8627d)), iMo8627d - 1));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16405d() {
        C18423b c18423b = this.f44878y;
        if (c18423b == null) {
            return;
        }
        int itemCount = c18423b.getItemCount();
        for (int i10 = 0; i10 < this.f44872g.size(); i10++) {
            this.f44873h.put(Integer.valueOf(i10), Float.valueOf((this.f44872g.get(i10).f13371b + this.f44872g.get(i10).f13372c) / itemCount));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.f44867b.setVisibility(4);
            this.f44876l = false;
            f44865H = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && this.f44876l) {
            this.f44868c.dispatchTouchEvent(motionEvent);
            return true;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        boolean z10 = AppleMusicApplication.C10541a.m15193a().getResources().getBoolean(R.bool.isrtl);
        if (motionEvent.getAction() != 0 || ((z10 || motionEvent.getX() <= this.f44866a.getX()) && (!z10 || motionEvent.getX() >= this.f44866a.getX()))) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.f44868c.dispatchTouchEvent(motionEvent);
        this.f44866a.dispatchTouchEvent(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final int m16406e(float f10, int i10, int i11) {
        int i12 = i11 - i10;
        HashMap map = this.f44873h;
        if (i12 <= 1) {
            return f10 < ((Float) map.get(Integer.valueOf(i10))).floatValue() ? i10 : i11;
        }
        int iCeil = (int) Math.ceil(((double) (i10 + i11)) / 2.0d);
        return f10 < ((Float) map.get(Integer.valueOf(iCeil))).floatValue() ? m16406e(f10, i10, iCeil) : m16406e(f10, iCeil, i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m16407f(Context context) {
        setActivated(true);
        setOrientation(0);
        setClipChildren(false);
        LayoutInflater.from(context).inflate(R.layout.fastscroller, this);
        this.f44866a = findViewById(R.id.fastscroller_bubble);
        this.f44867b = findViewById(R.id.fastscroller_handle);
        this.f44868c = findViewById(R.id.scrollbase);
        this.f44874j = new GestureDetector(context, new C12571c());
        this.f44868c.setOnTouchListener(new ViewOnTouchListenerC12569a());
        this.f44866a.setOnTouchListener(new ViewOnTouchListenerC12570b());
    }

    public View getBubble() {
        return this.f44866a;
    }

    public View getHandle() {
        return this.f44867b;
    }

    public View getScrollBase() {
        return this.f44868c;
    }

    public C12572d getScrollListener() {
        return this.f44870e;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f44871f = i11;
        C12572d c12572d = this.f44870e;
        if (c12572d != null) {
            c12572d.f44884c = i11;
        }
    }

    public void setDataSource(C18423b c18423b) {
        this.f44878y = c18423b;
        if (c18423b != null) {
            AbstractC10525l abstractC10525l = c18423b.f59566c;
            this.f44872g = abstractC10525l != null ? abstractC10525l.mo15153n() : null;
        }
        Vector<C3923k> vector = this.f44872g;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        m16405d();
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        this.f44869d = recyclerView;
    }

    public void setScrollListener(C12572d c12572d) {
        this.f44870e = c12572d;
    }

    public void setSectionsData(Vector<C3923k> vector) {
        this.f44872g = vector;
        if (vector == null || vector.size() <= 0) {
            return;
        }
        m16405d();
    }

    public FastScroller(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f44873h = new HashMap();
        this.f44877x = false;
        m16407f(context);
    }
}
