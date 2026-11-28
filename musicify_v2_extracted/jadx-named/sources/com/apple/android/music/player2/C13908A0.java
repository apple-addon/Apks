package com.apple.android.music.player2;

import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.stores.CookieStore;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: com.apple.android.music.player2.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13908A0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48465a;

    public /* synthetic */ C13908A0(int i10) {
        this.f48465a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f48465a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 1:
                return CookieStore.getCookieForHttpHeader$lambda$15$lambda$14((Cookie) obj);
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf(fFloatValue <= 0.0031308f ? fFloatValue * 12.92f : (((float) Math.pow(fFloatValue, 0.41666666f)) * 1.055f) - 0.055f);
            case 3:
                return WebViewHolderImpl.C156821.onPageFinished$lambda$0((WebViewHolder.Listener) obj);
            case 4:
                return ((AMSAnyImpl) obj).wrap();
            case 5:
                return Integer.valueOf(UIKitNavigationBarKt.SmallTitle$lambda$18$lambda$17(((Integer) obj).intValue()));
            case 6:
                String splitPart = (String) obj;
                C19981l.m26525g(splitPart, "splitPart");
                if (splitPart.length() <= 0) {
                    return splitPart;
                }
                StringBuilder sb2 = new StringBuilder();
                char cCharAt = splitPart.charAt(0);
                sb2.append((Object) (Character.isLowerCase(cCharAt) ? C1710a.m2906t(cCharAt) : String.valueOf(cCharAt)));
                String strSubstring = splitPart.substring(1);
                C19981l.m26524f(strSubstring, "substring(...)");
                sb2.append(strSubstring);
                return sb2.toString();
            case 7:
                C20585d it = (C20585d) obj;
                C19981l.m26525g(it, "it");
                return Integer.valueOf(it.f66776a);
            default:
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<Unit> c24252k = C24245D.f81912x;
                Unit unit = Unit.f64582a;
                ((InterfaceC24253L) obj).mo11527d(c24252k, unit);
                return unit;
        }
    }
}
