package p623ef;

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
import p037Bf.C0385g;
import p037Bf.C0388j;
import p037Bf.InterfaceC0392n;
import p111F2.C1236a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p977yf.C25397a;

/* JADX INFO: renamed from: ef.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18299a {

    /* JADX INFO: renamed from: a */
    public final MaterialButton f58832a;

    /* JADX INFO: renamed from: b */
    public C0388j f58833b;

    /* JADX INFO: renamed from: c */
    public int f58834c;

    /* JADX INFO: renamed from: d */
    public int f58835d;

    /* JADX INFO: renamed from: e */
    public int f58836e;

    /* JADX INFO: renamed from: f */
    public int f58837f;

    /* JADX INFO: renamed from: g */
    public int f58838g;

    /* JADX INFO: renamed from: h */
    public int f58839h;

    /* JADX INFO: renamed from: i */
    public PorterDuff.Mode f58840i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f58841j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f58842k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f58843l;

    /* JADX INFO: renamed from: m */
    public C0385g f58844m;

    /* JADX INFO: renamed from: q */
    public boolean f58848q;

    /* JADX INFO: renamed from: s */
    public RippleDrawable f58850s;

    /* JADX INFO: renamed from: t */
    public int f58851t;

    /* JADX INFO: renamed from: n */
    public boolean f58845n = false;

    /* JADX INFO: renamed from: o */
    public boolean f58846o = false;

    /* JADX INFO: renamed from: p */
    public boolean f58847p = false;

    /* JADX INFO: renamed from: r */
    public boolean f58849r = true;

    public C18299a(MaterialButton materialButton, C0388j c0388j) {
        this.f58832a = materialButton;
        this.f58833b = c0388j;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0392n m24323a() {
        RippleDrawable rippleDrawable = this.f58850s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f58850s.getNumberOfLayers() > 2 ? (InterfaceC0392n) this.f58850s.getDrawable(2) : (InterfaceC0392n) this.f58850s.getDrawable(1);
    }

    /* JADX INFO: renamed from: b */
    public final C0385g m24324b(boolean z10) {
        RippleDrawable rippleDrawable = this.f58850s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C0385g) ((LayerDrawable) ((InsetDrawable) this.f58850s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public final void m24325c(C0388j c0388j) {
        this.f58833b = c0388j;
        if (m24324b(false) != null) {
            m24324b(false).setShapeAppearanceModel(c0388j);
        }
        if (m24324b(true) != null) {
            m24324b(true).setShapeAppearanceModel(c0388j);
        }
        if (m24323a() != null) {
            m24323a().setShapeAppearanceModel(c0388j);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m24326d(int i10, int i11) {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        MaterialButton materialButton = this.f58832a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i12 = this.f58836e;
        int i13 = this.f58837f;
        this.f58837f = i11;
        this.f58836e = i10;
        if (!this.f58846o) {
            m24327e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i10) - i12, paddingEnd, (paddingBottom + i11) - i13);
    }

    /* JADX INFO: renamed from: e */
    public final void m24327e() {
        C0385g c0385g = new C0385g(this.f58833b);
        MaterialButton materialButton = this.f58832a;
        c0385g.m665k(materialButton.getContext());
        c0385g.setTintList(this.f58841j);
        PorterDuff.Mode mode = this.f58840i;
        if (mode != null) {
            c0385g.setTintMode(mode);
        }
        float f10 = this.f58839h;
        ColorStateList colorStateList = this.f58842k;
        c0385g.f1299a.f1322j = f10;
        c0385g.invalidateSelf();
        c0385g.m672r(colorStateList);
        C0385g c0385g2 = new C0385g(this.f58833b);
        c0385g2.setTint(0);
        float f11 = this.f58839h;
        int iM2155g = this.f58845n ? C1236a.m2155g(materialButton, R.attr.colorSurface) : 0;
        c0385g2.f1299a.f1322j = f11;
        c0385g2.invalidateSelf();
        c0385g2.m672r(ColorStateList.valueOf(iM2155g));
        C0385g c0385g3 = new C0385g(this.f58833b);
        this.f58844m = c0385g3;
        c0385g3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(C25397a.m31413c(this.f58843l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{c0385g2, c0385g}), this.f58834c, this.f58836e, this.f58835d, this.f58837f), this.f58844m);
        this.f58850s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        C0385g c0385gM24324b = m24324b(false);
        if (c0385gM24324b != null) {
            c0385gM24324b.m666l(this.f58851t);
            c0385gM24324b.setState(materialButton.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24328f() {
        C0385g c0385gM24324b = m24324b(false);
        C0385g c0385gM24324b2 = m24324b(true);
        if (c0385gM24324b != null) {
            float f10 = this.f58839h;
            ColorStateList colorStateList = this.f58842k;
            c0385gM24324b.f1299a.f1322j = f10;
            c0385gM24324b.invalidateSelf();
            c0385gM24324b.m672r(colorStateList);
            if (c0385gM24324b2 != null) {
                float f11 = this.f58839h;
                int iM2155g = this.f58845n ? C1236a.m2155g(this.f58832a, R.attr.colorSurface) : 0;
                c0385gM24324b2.f1299a.f1322j = f11;
                c0385gM24324b2.invalidateSelf();
                c0385gM24324b2.m672r(ColorStateList.valueOf(iM2155g));
            }
        }
    }
}
