package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.apple.android.music.R;
import p472We.C7477a;
import p956xf.C25115b;
import p956xf.C25116c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17591c {

    /* JADX INFO: renamed from: a */
    public final C17590b f56107a;

    /* JADX INFO: renamed from: b */
    public final C17590b f56108b;

    /* JADX INFO: renamed from: c */
    public final C17590b f56109c;

    /* JADX INFO: renamed from: d */
    public final C17590b f56110d;

    /* JADX INFO: renamed from: e */
    public final C17590b f56111e;

    /* JADX INFO: renamed from: f */
    public final C17590b f56112f;

    /* JADX INFO: renamed from: g */
    public final C17590b f56113g;

    /* JADX INFO: renamed from: h */
    public final Paint f56114h;

    public C17591c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C25115b.m31231c(R.attr.materialCalendarStyle, context, C17598j.class.getCanonicalName()).data, C7477a.f25340A);
        this.f56107a = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        this.f56113g = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f56108b = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f56109c = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListM31232a = C25116c.m31232a(context, typedArrayObtainStyledAttributes, 7);
        this.f56110d = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f56111e = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f56112f = C17590b.m22366a(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.f56114h = paint;
        paint.setColor(colorStateListM31232a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
