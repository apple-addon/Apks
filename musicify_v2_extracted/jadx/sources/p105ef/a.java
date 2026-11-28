package p105ef;

import Bf.g;
import Bf.j;
import Bf.n;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f57312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f57313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f57319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f57320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f57321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f57322k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f57323m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f57327q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f57329s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f57330t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f57324n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f57325o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f57326p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f57328r = true;

    public a(MaterialButton materialButton, j jVar) {
        this.f57312a = materialButton;
        this.f57313b = jVar;
    }

    public final n a() {
        RippleDrawable rippleDrawable = this.f57329s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f57329s.getNumberOfLayers() > 2 ? (n) this.f57329s.getDrawable(2) : (n) this.f57329s.getDrawable(1);
    }

    public final g b(boolean z10) {
        RippleDrawable rippleDrawable = this.f57329s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f57329s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(j jVar) {
        this.f57313b = jVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(jVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(jVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(jVar);
        }
    }

    public final void d(int i10, int i11) {
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        MaterialButton materialButton = this.f57312a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.f57316e;
        int i13 = this.f57317f;
        this.f57317f = i11;
        this.f57316e = i10;
        if (!this.f57325o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    public final void e() {
        g gVar = new g(this.f57313b);
        MaterialButton materialButton = this.f57312a;
        gVar.k(materialButton.getContext());
        gVar.setTintList(this.f57321j);
        PorterDuff.Mode mode = this.f57320i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        float f10 = this.f57319h;
        ColorStateList colorStateList = this.f57322k;
        gVar.f1316a.f1338j = f10;
        gVar.invalidateSelf();
        gVar.r(colorStateList);
        g gVar2 = new g(this.f57313b);
        gVar2.setTint(0);
        float f11 = this.f57319h;
        int iG = this.f57324n ? F2.a.g(materialButton, R.attr.colorSurface) : 0;
        gVar2.f1316a.f1338j = f11;
        gVar2.invalidateSelf();
        gVar2.r(ColorStateList.valueOf(iG));
        g gVar3 = new g(this.f57313b);
        this.f57323m = gVar3;
        gVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(p500yf.a.c(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f57314c, this.f57316e, this.f57315d, this.f57317f), this.f57323m);
        this.f57329s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.l(this.f57330t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f10 = this.f57319h;
            ColorStateList colorStateList = this.f57322k;
            gVarB.f1316a.f1338j = f10;
            gVarB.invalidateSelf();
            gVarB.r(colorStateList);
            if (gVarB2 != null) {
                float f11 = this.f57319h;
                int iG = this.f57324n ? F2.a.g(this.f57312a, R.attr.colorSurface) : 0;
                gVarB2.f1316a.f1338j = f11;
                gVarB2.invalidateSelf();
                gVarB2.r(ColorStateList.valueOf(iG));
            }
        }
    }
}
