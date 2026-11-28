package p365rf;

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
import p272n2.b;
import p468x2.E;
import p468x2.InterfaceC6773q;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class r extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f75096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f75097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f75098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f75100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f75101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f75102g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC6773q {
        public a() {
        }

        @Override // p468x2.InterfaceC6773q
        public final V f(View view, V v9) {
            r rVar = r.this;
            if (rVar.f75097b == null) {
                rVar.f75097b = new Rect();
            }
            rVar.f75097b.set(v9.b(), v9.d(), v9.c(), v9.a());
            rVar.e(v9);
            V.k kVar = v9.f82818a;
            rVar.setWillNotDraw(kVar.l().equals(b.f65669e) || rVar.f75096a == null);
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            rVar.postInvalidateOnAnimation();
            return kVar.c();
        }
    }

    public r(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f75097b == null || this.f75096a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z10 = this.f75099d;
        Rect rect = this.f75098c;
        if (z10) {
            rect.set(0, 0, width, this.f75097b.top);
            this.f75096a.setBounds(rect);
            this.f75096a.draw(canvas);
        }
        if (this.f75100e) {
            rect.set(0, height - this.f75097b.bottom, width, height);
            this.f75096a.setBounds(rect);
            this.f75096a.draw(canvas);
        }
        if (this.f75101f) {
            Rect rect2 = this.f75097b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f75096a.setBounds(rect);
            this.f75096a.draw(canvas);
        }
        if (this.f75102g) {
            Rect rect3 = this.f75097b;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f75096a.setBounds(rect);
            this.f75096a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f75096a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f75096a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.f75100e = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.f75101f = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.f75102g = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.f75099d = z10;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f75096a = drawable;
    }

    public r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public r(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f75098c = new Rect();
        this.f75099d = true;
        this.f75100e = true;
        this.f75101f = true;
        this.f75102g = true;
        TypedArray typedArrayD = x.d(context, attributeSet, We.a.f25018N, i10, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f75096a = typedArrayD.getDrawable(0);
        typedArrayD.recycle();
        setWillNotDraw(true);
        a aVar = new a();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.m(this, aVar);
    }

    public void e(V v9) {
    }
}
