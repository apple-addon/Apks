package com.apple.android.music.player2;

import Gj.C1149a;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47185a;

    public /* synthetic */ A0(int i10) {
        this.f47185a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f47185a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.c(semantics);
                return Unit.f62964a;
            case 1:
                return CookieStore.getCookieForHttpHeader$lambda$15$lambda$14((Cookie) obj);
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf(fFloatValue <= 0.0031308f ? fFloatValue * 12.92f : (((float) Math.pow(fFloatValue, 0.41666666f)) * 1.055f) - 0.055f);
            case 3:
                return WebViewHolderImpl.AnonymousClass1.onPageFinished$lambda$0((WebViewHolder.Listener) obj);
            case 4:
                return ((AMSAnyImpl) obj).wrap();
            case 5:
                return Integer.valueOf(UIKitNavigationBarKt.SmallTitle$lambda$18$lambda$17(((Integer) obj).intValue()));
            case 6:
                String splitPart = (String) obj;
                kotlin.jvm.internal.l.g(splitPart, "splitPart");
                if (splitPart.length() <= 0) {
                    return splitPart;
                }
                StringBuilder sb2 = new StringBuilder();
                char cCharAt = splitPart.charAt(0);
                sb2.append((Object) (Character.isLowerCase(cCharAt) ? C1149a.t(cCharAt) : String.valueOf(cCharAt)));
                String strSubstring = splitPart.substring(1);
                kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                return sb2.toString();
            case 7:
                p258m7.d it = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return Integer.valueOf(it.f65124a);
            default:
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<Unit> k10 = p447w1.D.f80087x;
                Unit unit = Unit.f62964a;
                ((p447w1.L) obj).d(k10, unit);
                return unit;
        }
    }
}
