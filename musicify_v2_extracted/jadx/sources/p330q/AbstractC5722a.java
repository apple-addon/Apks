package p330q;

import G3.f;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a;
import com.apple.android.music.R;
import p468x2.E;
import p468x2.Q;
import p468x2.S;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5722a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0807a f68790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f68791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f68792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f68793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q f68795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f68796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68797h;

    /* JADX INFO: renamed from: q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0807a implements S {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f68798a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f68799b;

        public C0807a() {
        }

        @Override // p468x2.S
        public final void b() {
            if (this.f68798a) {
                return;
            }
            AbstractC5722a abstractC5722a = AbstractC5722a.this;
            abstractC5722a.f68795f = null;
            AbstractC5722a.super.setVisibility(this.f68799b);
        }

        @Override // p468x2.S
        public final void c() {
            this.f68798a = true;
        }

        @Override // p468x2.S
        public final void d() {
            AbstractC5722a.super.setVisibility(0);
            this.f68798a = false;
        }
    }

    public AbstractC5722a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int c(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, i10 - view.getMeasuredWidth());
    }

    public static int d(int i10, int i11, int i12, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iA = f.a(i12, measuredHeight, 2, i11);
        if (z10) {
            view.layout(i10 - measuredWidth, iA, i10, measuredHeight + iA);
        } else {
            view.layout(i10, iA, i10 + measuredWidth, measuredHeight + iA);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final Q e(int i10, long j10) {
        Q q2 = this.f68795f;
        if (q2 != null) {
            q2.b();
        }
        C0807a c0807a = this.f68790a;
        if (i10 != 0) {
            Q qB = E.b(this);
            qB.a(0.0f);
            qB.c(j10);
            AbstractC5722a.this.f68795f = qB;
            c0807a.f68799b = i10;
            qB.d(c0807a);
            return qB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        Q qB2 = E.b(this);
        qB2.a(1.0f);
        qB2.c(j10);
        AbstractC5722a.this.f68795f = qB2;
        c0807a.f68799b = i10;
        qB2.d(c0807a);
        return qB2;
    }

    public int getAnimatedVisibility() {
        return this.f68795f != null ? this.f68790a.f68799b : getVisibility();
    }

    public int getContentHeight() {
        return this.f68794e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p191j.a.f59944a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        a aVar = this.f68793d;
        if (aVar != null) {
            aVar.f29793Q = p289o.a.a(aVar.f29372b).b();
            androidx.appcompat.view.menu.f fVar = aVar.f29373c;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f68797h = false;
        }
        if (!this.f68797h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f68797h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f68797h = false;
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f68796g = false;
        }
        if (!this.f68796g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f68796g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f68796g = false;
        return true;
    }

    public void setContentHeight(int i10) {
        this.f68794e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            Q q2 = this.f68795f;
            if (q2 != null) {
                q2.b();
            }
            super.setVisibility(i10);
        }
    }

    public AbstractC5722a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f68790a = new C0807a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f68791b = context;
        } else {
            this.f68791b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
