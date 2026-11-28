package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler", m24904f = "DeepLinkHandler.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "handleAffiliateRedirect")
public final class C13398f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Uri f46858a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f46859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13397e f46860c;

    /* JADX INFO: renamed from: d */
    public int f46861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13398f(C13397e c13397e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f46860c = c13397e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f46859b = obj;
        this.f46861d |= Integer.MIN_VALUE;
        return C13397e.m16990a(this.f46860c, null, this);
    }
}
