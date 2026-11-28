package Ze;

import Bf.g;
import Bf.j;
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
import p365rf.u;
import p365rf.x;
import p468x2.E;
import p468x2.Q;
import p480xf.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable implements u.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f28332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f28333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f28334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f28335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f28336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f28337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f28338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28339h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f28341k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public WeakReference<View> f28342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public WeakReference<FrameLayout> f28343y;

    public a(Context context, b.a aVar) {
        d dVar;
        WeakReference<Context> weakReference = new WeakReference<>(context);
        this.f28332a = weakReference;
        x.c(context, x.f75129b, "Theme.MaterialComponents");
        this.f28335d = new Rect();
        u uVar = new u(this);
        this.f28334c = uVar;
        TextPaint textPaint = uVar.f75119a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        b bVar = new b(context, aVar);
        this.f28336e = bVar;
        boolean zF = f();
        b.a aVar2 = bVar.f28345b;
        g gVar = new g(j.a(context, zF ? aVar2.f28378g.intValue() : aVar2.f28374e.intValue(), f() ? aVar2.f28379h.intValue() : aVar2.f28376f.intValue()).a());
        this.f28333b = gVar;
        h();
        Context context2 = weakReference.get();
        if (context2 != null && uVar.f75125g != (dVar = new d(context2, aVar2.f28372d.intValue()))) {
            uVar.b(dVar, context2);
            textPaint.setColor(aVar2.f28370c.intValue());
            invalidateSelf();
            j();
            invalidateSelf();
        }
        int i10 = aVar2.f28382x;
        if (i10 != -2) {
            this.f28339h = ((int) Math.pow(10.0d, ((double) i10) - 1.0d)) - 1;
        } else {
            this.f28339h = aVar2.f28383y;
        }
        uVar.f75123e = true;
        j();
        invalidateSelf();
        uVar.f75123e = true;
        h();
        j();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(aVar2.f28368b.intValue());
        if (gVar.f1316a.f1331c != colorStateListValueOf) {
            gVar.m(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(aVar2.f28370c.intValue());
        invalidateSelf();
        WeakReference<View> weakReference2 = this.f28342x;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = this.f28342x.get();
            WeakReference<FrameLayout> weakReference3 = this.f28343y;
            i(view, weakReference3 != null ? weakReference3.get() : null);
        }
        j();
        setVisible(aVar2.f28361V.booleanValue(), false);
    }

    @Override // rf.u.b
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        b bVar = this.f28336e;
        b.a aVar = bVar.f28345b;
        String str = aVar.f28381k;
        boolean z10 = str != null;
        WeakReference<Context> weakReference = this.f28332a;
        if (z10) {
            int i10 = aVar.f28382x;
            if (i10 == -2 || str == null || str.length() <= i10) {
                return str;
            }
            Context context = weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i10 - 1), "…");
        }
        if (!g()) {
            return null;
        }
        int i11 = this.f28339h;
        b.a aVar2 = bVar.f28345b;
        if (i11 == -2 || e() <= this.f28339h) {
            return NumberFormat.getInstance(aVar2.f28355H).format(e());
        }
        Context context2 = weakReference.get();
        return context2 == null ? "" : String.format(aVar2.f28355H, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f28339h), "+");
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        b bVar = this.f28336e;
        b.a aVar = bVar.f28345b;
        String str = aVar.f28381k;
        if (str != null) {
            String str2 = aVar.f28356L;
            return str2 != null ? str2 : str;
        }
        boolean zG = g();
        b.a aVar2 = bVar.f28345b;
        if (!zG) {
            return aVar2.f28357M;
        }
        if (aVar2.f28358Q == 0 || (context = this.f28332a.get()) == null) {
            return null;
        }
        if (this.f28339h != -2) {
            int iE = e();
            int i10 = this.f28339h;
            if (iE > i10) {
                return context.getString(aVar2.f28359T, Integer.valueOf(i10));
            }
        }
        return context.getResources().getQuantityString(aVar2.f28358Q, e(), Integer.valueOf(e()));
    }

    public final FrameLayout d() {
        WeakReference<FrameLayout> weakReference = this.f28343y;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f28333b.draw(canvas);
        if (!f() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        u uVar = this.f28334c;
        uVar.f75119a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.f28338g - rect.exactCenterY();
        canvas.drawText(strB, this.f28337f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), uVar.f75119a);
    }

    public final int e() {
        int i10 = this.f28336e.f28345b.l;
        if (i10 != -1) {
            return i10;
        }
        return 0;
    }

    public final boolean f() {
        return this.f28336e.f28345b.f28381k != null || g();
    }

    public final boolean g() {
        b.a aVar = this.f28336e.f28345b;
        return aVar.f28381k == null && aVar.l != -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f28336e.f28345b.f28380j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f28335d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f28335d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        Context context = this.f28332a.get();
        if (context == null) {
            return;
        }
        boolean zF = f();
        b bVar = this.f28336e;
        this.f28333b.setShapeAppearanceModel(j.a(context, zF ? bVar.f28345b.f28378g.intValue() : bVar.f28345b.f28374e.intValue(), f() ? bVar.f28345b.f28379h.intValue() : bVar.f28345b.f28376f.intValue()).a());
        invalidateSelf();
    }

    public final void i(View view, FrameLayout frameLayout) {
        this.f28342x = new WeakReference<>(view);
        this.f28343y = new WeakReference<>(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        j();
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
    public final void j() {
        float y10;
        float x10;
        float y11;
        float x11;
        float height;
        float width;
        float f10;
        float f11;
        WeakReference<Context> weakReference = this.f28332a;
        Context context = weakReference.get();
        WeakReference<View> weakReference2 = this.f28342x;
        View view = weakReference2 != null ? weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f28335d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference<FrameLayout> weakReference3 = this.f28343y;
        FrameLayout frameLayout = weakReference3 != null ? weakReference3.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zF = f();
        b bVar = this.f28336e;
        float f12 = zF ? bVar.f28347d : bVar.f28346c;
        this.f28340j = f12;
        if (f12 != -1.0f) {
            this.f28341k = f12;
            this.l = f12;
        } else {
            this.f28341k = Math.round((f() ? bVar.f28350g : bVar.f28348e) / 2.0f);
            this.l = Math.round((f() ? bVar.f28351h : bVar.f28349f) / 2.0f);
        }
        if (f()) {
            String strB = b();
            float f13 = this.f28341k;
            u uVar = this.f28334c;
            if (uVar.f75123e) {
                uVar.a(strB);
                f10 = uVar.f75121c;
            } else {
                f10 = uVar.f75121c;
            }
            this.f28341k = Math.max(f13, (f10 / 2.0f) + bVar.f28345b.f28362W.intValue());
            float f14 = this.l;
            if (uVar.f75123e) {
                uVar.a(strB);
                f11 = uVar.f75122d;
            } else {
                f11 = uVar.f75122d;
            }
            float fMax = Math.max(f14, (f11 / 2.0f) + bVar.f28345b.f28363X.intValue());
            this.l = fMax;
            this.f28341k = Math.max(this.f28341k, fMax);
        }
        int iIntValue = bVar.f28345b.f28365Z.intValue();
        boolean zF2 = f();
        b.a aVar = bVar.f28345b;
        if (zF2) {
            iIntValue = aVar.f28369b0.intValue();
            Context context2 = weakReference.get();
            if (context2 != null) {
                iIntValue = Xe.b.c(Xe.b.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - aVar.f28375e0.intValue());
            }
        }
        int i10 = bVar.f28354k;
        if (i10 == 0) {
            iIntValue -= Math.round(this.l);
        }
        int iIntValue2 = aVar.f28373d0.intValue() + iIntValue;
        int iIntValue3 = aVar.f28360U.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.f28338g = rect3.bottom - iIntValue2;
        } else {
            this.f28338g = rect3.top + iIntValue2;
        }
        int iIntValue4 = f() ? aVar.f28367a0.intValue() : aVar.f28364Y.intValue();
        if (i10 == 1) {
            iIntValue4 += f() ? bVar.f28353j : bVar.f28352i;
        }
        int iIntValue5 = aVar.f28371c0.intValue() + iIntValue4;
        int iIntValue6 = aVar.f28360U.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            this.f28337f = view.getLayoutDirection() == 0 ? (rect3.left - this.f28341k) + iIntValue5 : (rect3.right + this.f28341k) - iIntValue5;
        } else {
            WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
            this.f28337f = view.getLayoutDirection() == 0 ? (rect3.right + this.f28341k) - iIntValue5 : (rect3.left - this.f28341k) + iIntValue5;
        }
        if (aVar.f28377f0.booleanValue()) {
            View viewD = d();
            if (viewD != null) {
                FrameLayout frameLayoutD = d();
                if (frameLayoutD == null || frameLayoutD.getId() != R.id.mtrl_anchor_parent) {
                    y10 = 0.0f;
                    x10 = 0.0f;
                } else if (viewD.getParent() instanceof View) {
                    y10 = viewD.getY();
                    x10 = viewD.getX();
                    viewD = (View) viewD.getParent();
                }
                y11 = viewD.getY() + (this.f28338g - this.l) + y10;
                x11 = viewD.getX() + (this.f28337f - this.f28341k) + x10;
                if (viewD.getParent() instanceof View) {
                    height = ((this.f28338g + this.l) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y10;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f28337f + this.f28341k) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x10;
                } else {
                    width = 0.0f;
                }
                if (y11 < 0.0f) {
                    this.f28338g = Math.abs(y11) + this.f28338g;
                }
                if (x11 < 0.0f) {
                    this.f28337f = Math.abs(x11) + this.f28337f;
                }
                if (height > 0.0f) {
                    this.f28338g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f28337f -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y12 = view.getY();
                x10 = view.getX();
                View view2 = (View) view.getParent();
                y10 = y12;
                viewD = view2;
                y11 = viewD.getY() + (this.f28338g - this.l) + y10;
                x11 = viewD.getX() + (this.f28337f - this.f28341k) + x10;
                if (viewD.getParent() instanceof View) {
                    height = ((this.f28338g + this.l) - (((View) viewD.getParent()).getHeight() - viewD.getY())) + y10;
                } else {
                    height = 0.0f;
                }
                if (viewD.getParent() instanceof View) {
                    width = ((this.f28337f + this.f28341k) - (((View) viewD.getParent()).getWidth() - viewD.getX())) + x10;
                } else {
                    width = 0.0f;
                }
                if (y11 < 0.0f) {
                    this.f28338g = Math.abs(y11) + this.f28338g;
                }
                if (x11 < 0.0f) {
                    this.f28337f = Math.abs(x11) + this.f28337f;
                }
                if (height > 0.0f) {
                    this.f28338g -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.f28337f -= Math.abs(width);
                }
            }
        }
        float f15 = this.f28337f;
        float f16 = this.f28338g;
        float f17 = this.f28341k;
        float f18 = this.l;
        rect2.set((int) (f15 - f17), (int) (f16 - f18), (int) (f15 + f17), (int) (f16 + f18));
        float f19 = this.f28340j;
        g gVar = this.f28333b;
        if (f19 != -1.0f) {
            j.a aVarG = gVar.f1316a.f1329a.g();
            aVarG.c(f19);
            gVar.setShapeAppearanceModel(aVarG.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        gVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable, rf.u.b
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        b bVar = this.f28336e;
        bVar.f28344a.f28380j = i10;
        bVar.f28345b.f28380j = i10;
        this.f28334c.f75119a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
