package p491Xe;

import android.animation.TypeEvaluator;
import p177I6.C2282P;

/* JADX INFO: renamed from: Xe.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7830c implements TypeEvaluator<Integer> {

    /* JADX INFO: renamed from: a */
    public static final C7830c f26713a = new C7830c();

    @Override // android.animation.TypeEvaluator
    public final Integer evaluate(float f10, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f11 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f12 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fM3637a = C2282P.m3637a(f12, f11, f10, f11);
        float fM3637a2 = C2282P.m3637a(fPow4, fPow, f10, fPow);
        float fM3637a3 = C2282P.m3637a(fPow5, fPow2, f10, fPow2);
        float fM3637a4 = C2282P.m3637a(fPow6, fPow3, f10, fPow3);
        float fPow7 = ((float) Math.pow(fM3637a2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fM3637a3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fM3637a4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fM3637a * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
