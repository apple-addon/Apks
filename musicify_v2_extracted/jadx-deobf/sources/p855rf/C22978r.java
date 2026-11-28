package p855rf;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p472We.C7477a;
import p771n2.C20728b;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: rf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C22978r extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Drawable f76821a;

    /* JADX INFO: renamed from: b */
    public Rect f76822b;

    /* JADX INFO: renamed from: c */
    public final Rect f76823c;

    /* JADX INFO: renamed from: d */
    public boolean f76824d;

    /* JADX INFO: renamed from: e */
    public boolean f76825e;

    /* JADX INFO: renamed from: f */
    public boolean f76826f;

    /* JADX INFO: renamed from: g */
    public boolean f76827g;

    /* JADX INFO: renamed from: rf.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC24895q {
        public a() {
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            C22978r c22978r = C22978r.this;
            if (c22978r.f76822b == null) {
                c22978r.f76822b = new Rect();
            }
            c22978r.f76822b.set(c24877v.m30980b(), c24877v.m30982d(), c24877v.m30981c(), c24877v.m30979a());
            c22978r.mo22445e(c24877v);
            C24877V.k kVar = c24877v.f84666a;
            c22978r.setWillNotDraw(kVar.mo31001l().equals(C20728b.f67325e) || c22978r.f76821a == null);
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            c22978r.postInvalidateOnAnimation();
            return kVar.mo31012c();
        }
    }

    public C22978r(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f76822b == null || this.f76821a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z10 = this.f76824d;
        Rect rect = this.f76823c;
        if (z10) {
            rect.set(0, 0, width, this.f76822b.top);
            this.f76821a.setBounds(rect);
            this.f76821a.draw(canvas);
        }
        if (this.f76825e) {
            rect.set(0, height - this.f76822b.bottom, width, height);
            this.f76821a.setBounds(rect);
            this.f76821a.draw(canvas);
        }
        if (this.f76826f) {
            Rect rect2 = this.f76822b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f76821a.setBounds(rect);
            this.f76821a.draw(canvas);
        }
        if (this.f76827g) {
            Rect rect3 = this.f76822b;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f76821a.setBounds(rect);
            this.f76821a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f76821a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f76821a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.f76825e = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.f76826f = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.f76827g = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.f76824d = z10;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f76821a = drawable;
    }

    public C22978r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C22978r(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f76823c = new Rect();
        this.f76824d = true;
        this.f76825e = true;
        this.f76826f = true;
        this.f76827g = true;
        TypedArray typedArrayM29318d = C22984x.m29318d(context, attributeSet, C7477a.f25353N, i10, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f76821a = typedArrayM29318d.getDrawable(0);
        typedArrayM29318d.recycle();
        setWillNotDraw(true);
        a aVar = new a();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.d.m30944m(this, aVar);
    }

    /* JADX INFO: renamed from: e */
    public void mo22445e(C24877V c24877v) {
    }
}
