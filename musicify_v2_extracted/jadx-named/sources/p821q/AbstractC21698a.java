package p821q;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C8657a;
import com.apple.android.music.R;
import p133G3.C1491f;
import p701j.C19253a;
import p784o.C20922a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.InterfaceC24874S;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21698a extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final a f70485a;

    /* JADX INFO: renamed from: b */
    public final Context f70486b;

    /* JADX INFO: renamed from: c */
    public ActionMenuView f70487c;

    /* JADX INFO: renamed from: d */
    public C8657a f70488d;

    /* JADX INFO: renamed from: e */
    public int f70489e;

    /* JADX INFO: renamed from: f */
    public C24873Q f70490f;

    /* JADX INFO: renamed from: g */
    public boolean f70491g;

    /* JADX INFO: renamed from: h */
    public boolean f70492h;

    /* JADX INFO: renamed from: q.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC24874S {

        /* JADX INFO: renamed from: a */
        public boolean f70493a = false;

        /* JADX INFO: renamed from: b */
        public int f70494b;

        public a() {
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: b */
        public final void mo11379b() {
            if (this.f70493a) {
                return;
            }
            AbstractC21698a abstractC21698a = AbstractC21698a.this;
            abstractC21698a.f70490f = null;
            AbstractC21698a.super.setVisibility(this.f70494b);
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: c */
        public final void mo6877c() {
            this.f70493a = true;
        }

        @Override // p943x2.InterfaceC24874S
        /* JADX INFO: renamed from: d */
        public final void mo6878d() {
            AbstractC21698a.super.setVisibility(0);
            this.f70493a = false;
        }
    }

    public AbstractC21698a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: c */
    public static int m28388c(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, i10 - view.getMeasuredWidth());
    }

    /* JADX INFO: renamed from: d */
    public static int m28389d(int i10, int i11, int i12, View view, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iM2560a = C1491f.m2560a(i12, measuredHeight, 2, i11);
        if (z10) {
            view.layout(i10 - measuredWidth, iM2560a, i10, measuredHeight + iM2560a);
        } else {
            view.layout(i10, iM2560a, i10 + measuredWidth, measuredHeight + iM2560a);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: e */
    public final C24873Q m28390e(int i10, long j10) {
        C24873Q c24873q = this.f70490f;
        if (c24873q != null) {
            c24873q.m30971b();
        }
        a aVar = this.f70485a;
        if (i10 != 0) {
            C24873Q c24873qM30917b = C24861E.m30917b(this);
            c24873qM30917b.m30970a(0.0f);
            c24873qM30917b.m30972c(j10);
            AbstractC21698a.this.f70490f = c24873qM30917b;
            aVar.f70494b = i10;
            c24873qM30917b.m30973d(aVar);
            return c24873qM30917b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C24873Q c24873qM30917b2 = C24861E.m30917b(this);
        c24873qM30917b2.m30970a(1.0f);
        c24873qM30917b2.m30972c(j10);
        AbstractC21698a.this.f70490f = c24873qM30917b2;
        aVar.f70494b = i10;
        c24873qM30917b2.m30973d(aVar);
        return c24873qM30917b2;
    }

    public int getAnimatedVisibility() {
        return this.f70490f != null ? this.f70485a.f70494b : getVisibility();
    }

    public int getContentHeight() {
        return this.f70489e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C19253a.f61512a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        C8657a c8657a = this.f70488d;
        if (c8657a != null) {
            c8657a.f30226Q = C20922a.m27501a(c8657a.f29794b).m27502b();
            C8606f c8606f = c8657a.f29795c;
            if (c8606f != null) {
                c8606f.mo11248p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f70492h = false;
        }
        if (!this.f70492h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f70492h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f70492h = false;
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f70491g = false;
        }
        if (!this.f70491g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f70491g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f70491g = false;
        return true;
    }

    public void setContentHeight(int i10) {
        this.f70489e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C24873Q c24873q = this.f70490f;
            if (c24873q != null) {
                c24873q.m30971b();
            }
            super.setVisibility(i10);
        }
    }

    public AbstractC21698a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f70485a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f70486b = context;
        } else {
            this.f70486b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
