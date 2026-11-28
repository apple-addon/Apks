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
import p468x2.Q;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4844b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f54646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f54647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f54648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ColorStateList f54649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bf.j f54651f;

    public C4844b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, Bf.j jVar, Rect rect) {
        p133g1.c.e(rect.left);
        p133g1.c.e(rect.top);
        p133g1.c.e(rect.right);
        p133g1.c.e(rect.bottom);
        this.f54646a = rect;
        this.f54647b = colorStateList2;
        this.f54648c = colorStateList;
        this.f54649d = colorStateList3;
        this.f54650e = i10;
        this.f54651f = jVar;
    }

    public static C4844b a(Context context, int i10) {
        p133g1.c.d("Cannot create a CalendarItemStyle with a styleResId of 0", i10 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, We.a.f25006B);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA = p480xf.c.a(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA2 = p480xf.c.a(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA3 = p480xf.c.a(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        Bf.j jVarA = Bf.j.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new C4844b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, jVarA, rect);
    }

    public final void b(TextView textView) {
        Bf.g gVar = new Bf.g();
        Bf.g gVar2 = new Bf.g();
        Bf.j jVar = this.f54651f;
        gVar.setShapeAppearanceModel(jVar);
        gVar2.setShapeAppearanceModel(jVar);
        gVar.m(this.f54648c);
        gVar.f1316a.f1338j = this.f54650e;
        gVar.invalidateSelf();
        gVar.r(this.f54649d);
        ColorStateList colorStateList = this.f54647b;
        textView.setTextColor(colorStateList);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList.withAlpha(30), gVar, gVar2);
        Rect rect = this.f54646a;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        textView.setBackground(insetDrawable);
    }
}
