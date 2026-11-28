package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.TextView;
import java.util.WeakHashMap;
import p037Bf.C0385g;
import p037Bf.C0388j;
import p472We.C7477a;
import p649g1.C18623c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p956xf.C25116c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17590b {

    /* JADX INFO: renamed from: a */
    public final Rect f56101a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f56102b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f56103c;

    /* JADX INFO: renamed from: d */
    public final ColorStateList f56104d;

    /* JADX INFO: renamed from: e */
    public final int f56105e;

    /* JADX INFO: renamed from: f */
    public final C0388j f56106f;

    public C17590b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, C0388j c0388j, Rect rect) {
        C18623c.m24750e(rect.left);
        C18623c.m24750e(rect.top);
        C18623c.m24750e(rect.right);
        C18623c.m24750e(rect.bottom);
        this.f56101a = rect;
        this.f56102b = colorStateList2;
        this.f56103c = colorStateList;
        this.f56104d = colorStateList3;
        this.f56105e = i10;
        this.f56106f = c0388j;
    }

    /* JADX INFO: renamed from: a */
    public static C17590b m22366a(Context context, int i10) {
        C18623c.m24749d("Cannot create a CalendarItemStyle with a styleResId of 0", i10 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C7477a.f25341B);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListM31232a = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListM31232a2 = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListM31232a3 = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        C0388j c0388jM684a = C0388j.m676a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).m684a();
        typedArrayObtainStyledAttributes.recycle();
        return new C17590b(colorStateListM31232a, colorStateListM31232a2, colorStateListM31232a3, dimensionPixelSize, c0388jM684a, rect);
    }

    /* JADX INFO: renamed from: b */
    public final void m22367b(TextView textView) {
        C0385g c0385g = new C0385g();
        C0385g c0385g2 = new C0385g();
        C0388j c0388j = this.f56106f;
        c0385g.setShapeAppearanceModel(c0388j);
        c0385g2.setShapeAppearanceModel(c0388j);
        c0385g.m667m(this.f56103c);
        c0385g.f1299a.f1322j = this.f56105e;
        c0385g.invalidateSelf();
        c0385g.m672r(this.f56104d);
        ColorStateList colorStateList = this.f56102b;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), c0385g, c0385g2);
        Rect rect = this.f56101a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        textView.setBackground(insetDrawable);
    }
}
