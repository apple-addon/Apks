package com.apple.android.music.player;

import android.graphics.Color;
import android.graphics.Rect;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.player.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3935h implements p308oi.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomTextView f46939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f46940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float[] f46941c;

    public /* synthetic */ C3935h(CustomTextView customTextView, float f10, float[] fArr) {
        this.f46939a = customTextView;
        this.f46940b = f10;
        this.f46941c = fArr;
    }

    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Float) obj).floatValue();
        int iIntValue = ((Integer) obj2).intValue();
        float fFloatValue2 = ((Float) obj3).floatValue();
        int iIntValue2 = ((Integer) obj4).intValue();
        float f10 = 1;
        float f11 = ((fFloatValue - f10) * fFloatValue2) + f10;
        CustomTextView customTextView = this.f46939a;
        customTextView.setScaleX(f11);
        customTextView.setScaleY(f11);
        customTextView.setShadowLayer(this.f46940b, 0.0f, 0.0f, Color.argb(p347qi.a.b(fFloatValue2 * iIntValue), 255, 255, 255));
        Rect rect = new Rect();
        customTextView.getPaint().getTextBounds(customTextView.getText().toString(), 0, customTextView.getText().length(), rect);
        this.f46941c[iIntValue2] = ((f11 - f10) * rect.width()) / 2;
        return Unit.f62964a;
    }
}
