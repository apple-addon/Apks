package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.C8606f;
import com.google.android.exoplayer2.C16311C;
import p722k.C19615j;
import p722k.LayoutInflaterFactory2C19613h;
import p821q.InterfaceC21676D;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public TypedValue f30028a;

    /* JADX INFO: renamed from: b */
    public TypedValue f30029b;

    /* JADX INFO: renamed from: c */
    public TypedValue f30030c;

    /* JADX INFO: renamed from: d */
    public TypedValue f30031d;

    /* JADX INFO: renamed from: e */
    public TypedValue f30032e;

    /* JADX INFO: renamed from: f */
    public TypedValue f30033f;

    /* JADX INFO: renamed from: g */
    public final Rect f30034g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8626a f30035h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8626a {
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f30032e == null) {
            this.f30032e = new TypedValue();
        }
        return this.f30032e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f30033f == null) {
            this.f30033f = new TypedValue();
        }
        return this.f30033f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f30030c == null) {
            this.f30030c = new TypedValue();
        }
        return this.f30030c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f30031d == null) {
            this.f30031d = new TypedValue();
        }
        return this.f30031d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f30028a == null) {
            this.f30028a = new TypedValue();
        }
        return this.f30028a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f30029b == null) {
            this.f30029b = new TypedValue();
        }
        return this.f30029b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC8626a interfaceC8626a = this.f30035h;
        if (interfaceC8626a != null) {
            interfaceC8626a.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC8626a interfaceC8626a = this.f30035h;
        if (interfaceC8626a != null) {
            LayoutInflaterFactory2C19613h layoutInflaterFactory2C19613h = ((C19615j) interfaceC8626a).f63255a;
            InterfaceC21676D interfaceC21676D = layoutInflaterFactory2C19613h.f63181T;
            if (interfaceC21676D != null) {
                interfaceC21676D.mo11286l();
            }
            if (layoutInflaterFactory2C19613h.f63186Y != null) {
                layoutInflaterFactory2C19613h.f63213x.getDecorView().removeCallbacks(layoutInflaterFactory2C19613h.f63187Z);
                if (layoutInflaterFactory2C19613h.f63186Y.isShowing()) {
                    try {
                        layoutInflaterFactory2C19613h.f63186Y.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C19613h.f63186Y = null;
            }
            C24873Q c24873q = layoutInflaterFactory2C19613h.f63188a0;
            if (c24873q != null) {
                c24873q.m30971b();
            }
            C8606f c8606f = layoutInflaterFactory2C19613h.m26132F(0).f63244h;
            if (c8606f != null) {
                c8606f.m11235c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec;
        boolean z10;
        int iMakeMeasureSpec2;
        int i12;
        int i13;
        float fraction;
        int i14;
        int i15;
        float fraction2;
        int i16;
        int i17;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z11 = true;
        boolean z12 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        Rect rect = this.f30034g;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i10;
            z10 = false;
        } else {
            TypedValue typedValue = z12 ? this.f30031d : this.f30030c;
            if (typedValue == null || (i16 = typedValue.type) == 0) {
                iMakeMeasureSpec = i10;
                z10 = false;
            } else {
                if (i16 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i16 == 6) {
                        int i18 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i18, i18);
                    } else {
                        i17 = 0;
                    }
                    if (i17 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.left + rect.right), View.MeasureSpec.getSize(i10)), C16311C.BUFFER_FLAG_ENCRYPTED);
                        z10 = true;
                    } else {
                        iMakeMeasureSpec = i10;
                        z10 = false;
                    }
                }
                i17 = (int) fraction3;
                if (i17 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.left + rect.right), View.MeasureSpec.getSize(i10)), C16311C.BUFFER_FLAG_ENCRYPTED);
                    z10 = true;
                } else {
                    iMakeMeasureSpec = i10;
                    z10 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i11;
        } else {
            TypedValue typedValue2 = z12 ? this.f30032e : this.f30033f;
            if (typedValue2 == null || (i14 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i11;
            } else {
                if (i14 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i14 == 6) {
                        int i19 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i19, i19);
                    } else {
                        i15 = 0;
                    }
                    if (i15 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i11)), C16311C.BUFFER_FLAG_ENCRYPTED);
                    } else {
                        iMakeMeasureSpec2 = i11;
                    }
                }
                i15 = (int) fraction2;
                if (i15 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i11)), C16311C.BUFFER_FLAG_ENCRYPTED);
                } else {
                    iMakeMeasureSpec2 = i11;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED);
        if (z10 || mode != Integer.MIN_VALUE) {
            z11 = false;
        } else {
            TypedValue typedValue3 = z12 ? this.f30029b : this.f30028a;
            if (typedValue3 == null || (i12 = typedValue3.type) == 0) {
                z11 = false;
            } else {
                if (i12 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i12 == 6) {
                        int i20 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i20, i20);
                    } else {
                        i13 = 0;
                    }
                    if (i13 > 0) {
                        i13 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i13) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED);
                    } else {
                        z11 = false;
                    }
                }
                i13 = (int) fraction;
                if (i13 > 0) {
                    i13 -= rect.left + rect.right;
                }
                if (measuredWidth < i13) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED);
                } else {
                    z11 = false;
                }
            }
        }
        if (z11) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(InterfaceC8626a interfaceC8626a) {
        this.f30035h = interfaceC8626a;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30034g = new Rect();
    }
}
