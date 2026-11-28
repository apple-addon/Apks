package p532Ze;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p491Xe.C7829b;
import p855rf.C22981u;
import p855rf.C22984x;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25117d;

/* JADX INFO: renamed from: Ze.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8279a extends Drawable implements C22981u.b {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Context> f28736a;

    /* JADX INFO: renamed from: b */
    public final C0385g f28737b;

    /* JADX INFO: renamed from: c */
    public final C22981u f28738c;

    /* JADX INFO: renamed from: d */
    public final Rect f28739d;

    /* JADX INFO: renamed from: e */
    public final C8280b f28740e;

    /* JADX INFO: renamed from: f */
    public float f28741f;

    /* JADX INFO: renamed from: g */
    public float f28742g;

    /* JADX INFO: renamed from: h */
    public final int f28743h;

    /* JADX INFO: renamed from: j */
    public float f28744j;

    /* JADX INFO: renamed from: k */
    public float f28745k;

    /* JADX INFO: renamed from: l */
    public float f28746l;

    /* JADX INFO: renamed from: x */
    public WeakReference<View> f28747x;

    /* JADX INFO: renamed from: y */
    public WeakReference<FrameLayout> f28748y;

    public C8279a(Context context, C8280b.a aVar) {
        C25117d c25117d;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f28736a = weakReference;
        C22984x.m29317c(context, C22984x.f76855b, "Theme.MaterialComponents");
        this.f28739d = new Rect();
        C22981u c22981u = new C22981u(this);
        this.f28738c = c22981u;
        TextPaint textPaint = c22981u.f76845a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        C8280b c8280b = new C8280b(context, aVar);
        this.f28740e = c8280b;
        boolean zM10817f = m10817f();
        C8280b.a aVar2 = c8280b.f28750b;
        C0385g c0385g = new C0385g(C0388j.m676a(context, zM10817f ? aVar2.f28783g.intValue() : aVar2.f28779e.intValue(), m10817f() ? aVar2.f28784h.intValue() : aVar2.f28781f.intValue()).m684a());
        this.f28737b = c0385g;
        m10819h();
        Context context2 = weakReference.get();
        if (context2 != null && c22981u.f76851g != (c25117d = new C25117d(context2, aVar2.f28777d.intValue()))) {
            c22981u.m29314b(c25117d, context2);
            textPaint.setColor(aVar2.f28775c.intValue());
            invalidateSelf();
            m10821j();
            invalidateSelf();
        }
        int i10 = aVar2.f28788x;
        if (i10 != -2) {
            this.f28743h = ((int) Math.pow(10.0d, ((double) i10) - 1.0d)) - 1;
        } else {
            this.f28743h = aVar2.f28789y;
        }
        c22981u.f76849e = true;
        m10821j();
        invalidateSelf();
        c22981u.f76849e = true;
        m10819h();
        m10821j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(aVar2.f28773b.intValue());
        if (c0385g.f1299a.f1315c != colorStateListValueOf) {
            c0385g.m667m(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(aVar2.f28775c.intValue());
        invalidateSelf();
        WeakReference<View> weakReference2 = this.f28747x;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = this.f28747x.get();
            WeakReference<FrameLayout> weakReference3 = this.f28748y;
            m10820i(view, weakReference3 != null ? weakReference3.get() : null);
        }
        m10821j();
        setVisible(aVar2.f28766V.booleanValue(), false);
    }

    @Override // p855rf.C22981u.b
    /* JADX INFO: renamed from: a */
    public final void mo10812a() {
        invalidateSelf();
    }

    /* JADX INFO: renamed from: b */
    public final String m10813b() {
        C8280b c8280b = this.f28740e;
        C8280b.a aVar = c8280b.f28750b;
        String str = aVar.f28786k;
        boolean z10 = str != null;
        WeakReference<Context> weakReference = this.f28736a;
        if (z10) {
            int i10 = aVar.f28788x;
            if (i10 == -2 || str == null || str.length() <= i10) {
                return str;
            }
            Context context = weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i10 - 1), "…");
        }
        if (!m10818g()) {
            return null;
        }
        int i11 = this.f28743h;
        C8280b.a aVar2 = c8280b.f28750b;
        if (i11 == -2 || m10816e() <= this.f28743h) {
            return NumberFormat.getInstance(aVar2.f28760H).format(m10816e());
        }
        Context context2 = weakReference.get();
        return context2 == null ? "" : String.format(aVar2.f28760H, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f28743h), "+");
    }

    /* JADX INFO: renamed from: c */
    public final CharSequence m10814c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        C8280b c8280b = this.f28740e;
        C8280b.a aVar = c8280b.f28750b;
        String str = aVar.f28786k;
        if (str != null) {
            String str2 = aVar.f28761L;
            return str2 != null ? str2 : str;
        }
        boolean zM10818g = m10818g();
        C8280b.a aVar2 = c8280b.f28750b;
        if (!zM10818g) {
            return aVar2.f28762M;
        }
        if (aVar2.f28763Q == 0 || (context = this.f28736a.get()) == null) {
            return null;
        }
        if (this.f28743h != -2) {
            int iM10816e = m10816e();
            int i10 = this.f28743h;
            if (iM10816e > i10) {
                return context.getString(aVar2.f28764T, Integer.valueOf(i10));
            }
        }
        return context.getResources().getQuantityString(aVar2.f28763Q, m10816e(), Integer.valueOf(m10816e()));
    }

    /* JADX INFO: renamed from: d */
    public final FrameLayout m10815d() {
        WeakReference<FrameLayout> weakReference = this.f28748y;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strM10813b;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f28737b.draw(canvas);
        if (!m10817f() || (strM10813b = m10813b()) == null) {
            return;
        }
        Rect rect = new Rect();
        C22981u c22981u = this.f28738c;
        c22981u.f76845a.getTextBounds(strM10813b, 0, strM10813b.length(), rect);
        float fExactCenterY = this.f28742g - rect.exactCenterY();
        canvas.drawText(strM10813b, this.f28741f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), c22981u.f76845a);
    }

    /* JADX INFO: renamed from: e */
    public final int m10816e() {
        int i10 = this.f28740e.f28750b.f28787l;
        if (i10 != -1) {
            return i10;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10817f() {
        return this.f28740e.f28750b.f28786k != null || m10818g();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10818g() {
        C8280b.a aVar = this.f28740e.f28750b;
        return aVar.f28786k == null && aVar.f28787l != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f28740e.f28750b.f28785j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f28739d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f28739d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: h */
    public final void m10819h() {
        Context context = this.f28736a.get();
        if (context == null) {
            return;
        }
        boolean zM10817f = m10817f();
        C8280b c8280b = this.f28740e;
        this.f28737b.setShapeAppearanceModel(C0388j.m676a(context, zM10817f ? c8280b.f28750b.f28783g.intValue() : c8280b.f28750b.f28779e.intValue(), m10817f() ? c8280b.f28750b.f28784h.intValue() : c8280b.f28750b.f28781f.intValue()).m684a());
        invalidateSelf();
    }

    /* JADX INFO: renamed from: i */
    public final void m10820i(View view, FrameLayout frameLayout) {
        this.f28747x = new WeakReference<>(view);
        this.f28748y = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        m10821j();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0220  */
    /* JADX WARN: Code duplicated, block: B:102:0x0238  */
    /* JADX WARN: Code duplicated, block: B:105:0x0241  */
    /* JADX WARN: Code duplicated, block: B:106:0x0259  */
    /* JADX WARN: Code duplicated, block: B:109:0x025e  */
    /* JADX WARN: Code duplicated, block: B:112:0x026b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0278  */
    /* JADX WARN: Code duplicated, block: B:118:0x0285  */
    /* JADX INFO: renamed from: j */
    public final void m10821j() {
        float y10;
        float x10;
        float y11;
        float x11;
        float height;
        float width;
        float f10;
        float f11;
        WeakReference<Context> weakReference = this.f28736a;
        Context context = weakReference.get();
        WeakReference<View> weakReference2 = this.f28747x;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f28739d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference<FrameLayout> weakReference3 = this.f28748y;
        FrameLayout frameLayout = weakReference3 != null ? weakReference3.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zM10817f = m10817f();
        C8280b c8280b = this.f28740e;
        float f12 = zM10817f ? c8280b.f28752d : c8280b.f28751c;
        this.f28744j = f12;
        if (f12 != -1.0f) {
            this.f28745k = f12;
            this.f28746l = f12;
        } else {
            this.f28745k = Math.round((m10817f() ? c8280b.f28755g : c8280b.f28753e) / 2.0f);
            this.f28746l = Math.round((m10817f() ? c8280b.f28756h : c8280b.f28754f) / 2.0f);
        }
        if (m10817f()) {
            String strM10813b = m10813b();
            float f13 = this.f28745k;
            C22981u c22981u = this.f28738c;
            if (c22981u.f76849e) {
                c22981u.m29313a(strM10813b);
                f10 = c22981u.f76847c;
            } else {
                f10 = c22981u.f76847c;
            }
            this.f28745k = Math.max(f13, (f10 / 2.0f) + c8280b.f28750b.f28767W.intValue());
            float f14 = this.f28746l;
            if (c22981u.f76849e) {
                c22981u.m29313a(strM10813b);
                f11 = c22981u.f76848d;
            } else {
                f11 = c22981u.f76848d;
            }
            float fMax = Math.max(f14, (f11 / 2.0f) + c8280b.f28750b.f28768X.intValue());
            this.f28746l = fMax;
            this.f28745k = Math.max(this.f28745k, fMax);
        }
        int iIntValue = c8280b.f28750b.f28770Z.intValue();
        boolean zM10817f2 = m10817f();
        C8280b.a aVar = c8280b.f28750b;
        if (zM10817f2) {
            iIntValue = aVar.f28774b0.intValue();
            Context context2 = weakReference.get();
            if (context2 != null) {
                iIntValue = C7829b.m10267c(C7829b.m10266b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - aVar.f28780e0.intValue());
            }
        }
        int i10 = c8280b.f28759k;
        if (i10 == 0) {
            iIntValue -= Math.round(this.f28746l);
        }
        int iIntValue2 = aVar.f28778d0.intValue() + iIntValue;
        int iIntValue3 = aVar.f28765U.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.f28742g = rect3.bottom - iIntValue2;
        } else {
            this.f28742g = rect3.top + iIntValue2;
        }
        int iIntValue4 = m10817f() ? aVar.f28772a0.intValue() : aVar.f28769Y.intValue();
        if (i10 == 1) {
            iIntValue4 += m10817f() ? c8280b.f28758j : c8280b.f28757i;
        }
        int iIntValue5 = aVar.f28776c0.intValue() + iIntValue4;
        int iIntValue6 = aVar.f28765U.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            this.f28741f = view.getLayoutDirection() == 0 ? (rect3.left - this.f28745k) + iIntValue5 : (rect3.right + this.f28745k) - iIntValue5;
        } else {
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            this.f28741f = view.getLayoutDirection() == 0 ? (rect3.right + this.f28745k) - iIntValue5 : (rect3.left - this.f28745k) + iIntValue5;
        }
        if (aVar.f28782f0.booleanValue()) {
            View viewM10815d = m10815d();
            if (viewM10815d != null) {
                FrameLayout frameLayoutM10815d = m10815d();
                if (frameLayoutM10815d == null || frameLayoutM10815d.getId() != R.id.mtrl_anchor_parent) {
                    y10 = 0.0f;
                    x10 = 0.0f;
                } else if (viewM10815d.getParent() instanceof View) {
                    y10 = viewM10815d.getY();
                    x10 = viewM10815d.getX();
                    viewM10815d = (View) viewM10815d.getParent();
                }
                y11 = viewM10815d.getY() + (this.f28742g - this.f28746l) + y10;
                x11 = viewM10815d.getX() + (this.f28741f - this.f28745k) + x10;
                if (viewM10815d.getParent() instanceof View) {
                    height = ((this.f28742g + this.f28746l) - (((View) viewM10815d.getParent()).getHeight() - viewM10815d.getY())) + y10;
                } else {
                    height = 0.0f;
                }
                if (viewM10815d.getParent() instanceof View) {
                    width = ((this.f28741f + this.f28745k) - (((View) viewM10815d.getParent()).getWidth() - viewM10815d.getX())) + x10;
                } else {
                    width = 0.0f;
                }
                if (y11 < 0.0f) {
                    this.f28742g = Math.abs(y11) + this.f28742g;
                }
                if (x11 < 0.0f) {
                    this.f28741f = Math.abs(x11) + this.f28741f;
                }
                if (height > 0.0f) {
                    this.f28742g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f28741f -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y12 = view.getY();
                x10 = view.getX();
                View view2 = (View) view.getParent();
                y10 = y12;
                viewM10815d = view2;
                y11 = viewM10815d.getY() + (this.f28742g - this.f28746l) + y10;
                x11 = viewM10815d.getX() + (this.f28741f - this.f28745k) + x10;
                if (viewM10815d.getParent() instanceof View) {
                    height = ((this.f28742g + this.f28746l) - (((View) viewM10815d.getParent()).getHeight() - viewM10815d.getY())) + y10;
                } else {
                    height = 0.0f;
                }
                if (viewM10815d.getParent() instanceof View) {
                    width = ((this.f28741f + this.f28745k) - (((View) viewM10815d.getParent()).getWidth() - viewM10815d.getX())) + x10;
                } else {
                    width = 0.0f;
                }
                if (y11 < 0.0f) {
                    this.f28742g = Math.abs(y11) + this.f28742g;
                }
                if (x11 < 0.0f) {
                    this.f28741f = Math.abs(x11) + this.f28741f;
                }
                if (height > 0.0f) {
                    this.f28742g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f28741f -= Math.abs(width);
                }
            }
        }
        float f15 = this.f28741f;
        float f16 = this.f28742g;
        float f17 = this.f28745k;
        float f18 = this.f28746l;
        rect2.set((int) (f15 - f17), (int) (f16 - f18), (int) (f15 + f17), (int) (f16 + f18));
        float f19 = this.f28744j;
        C0385g c0385g = this.f28737b;
        if (f19 != -1.0f) {
            C0388j.a aVarM682g = c0385g.f1299a.f1313a.m682g();
            aVarM682g.m685c(f19);
            c0385g.setShapeAppearanceModel(aVarM682g.m684a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        c0385g.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, p855rf.C22981u.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        C8280b c8280b = this.f28740e;
        c8280b.f28749a.f28785j = i10;
        c8280b.f28750b.f28785j = i10;
        this.f28738c.f76845a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
