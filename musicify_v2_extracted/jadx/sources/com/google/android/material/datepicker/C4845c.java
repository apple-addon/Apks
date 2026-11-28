package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4845c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4844b f54652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4844b f54653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4844b f54654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4844b f54655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4844b f54656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4844b f54657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4844b f54658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f54659h;

    public C4845c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p480xf.b.c(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, We.a.f25005A);
        this.f54652a = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        this.f54658g = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f54653b = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f54654c = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListA = p480xf.c.a(context, typedArrayObtainStyledAttributes, 7);
        this.f54655d = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        this.f54656e = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f54657f = C4844b.a(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        Paint paint = new Paint();
        this.f54659h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
