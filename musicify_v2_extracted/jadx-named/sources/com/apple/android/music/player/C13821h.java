package com.apple.android.music.player;

import android.graphics.Color;
import android.graphics.Rect;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.Unit;
import p803oi.InterfaceC21239r;
import p837qi.C22829a;

/* JADX INFO: renamed from: com.apple.android.music.player.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13821h implements InterfaceC21239r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CustomTextView f48213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f48214b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float[] f48215c;

    public /* synthetic */ C13821h(CustomTextView customTextView, float f10, float[] fArr) {
        this.f48213a = customTextView;
        this.f48214b = f10;
        this.f48215c = fArr;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Float) obj).floatValue();
        int iIntValue = ((Integer) obj2).intValue();
        float fFloatValue2 = ((Float) obj3).floatValue();
        int iIntValue2 = ((Integer) obj4).intValue();
        float f10 = 1;
        float f11 = ((fFloatValue - f10) * fFloatValue2) + f10;
        CustomTextView customTextView = this.f48213a;
        customTextView.setScaleX(f11);
        customTextView.setScaleY(f11);
        customTextView.setShadowLayer(this.f48214b, 0.0f, 0.0f, Color.argb(C22829a.m29134b(fFloatValue2 * iIntValue), 255, 255, 255));
        Rect rect = new Rect();
        customTextView.getPaint().getTextBounds(customTextView.getText().toString(), 0, customTextView.getText().length(), rect);
        this.f48215c[iIntValue2] = ((f11 - f10) * rect.width()) / 2;
        return Unit.f64582a;
    }
}
