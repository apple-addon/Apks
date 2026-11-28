package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler", f = "DeepLinkHandler.kt", l = {BR.hasArtistLink}, m = "handleAffiliateRedirect")
public final class C3837f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Uri f45610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f45611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3836e f45612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3837f(C3836e c3836e, p150gi.c cVar) {
        super(cVar);
        this.f45612c = c3836e;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f45611b = obj;
        this.f45613d |= Integer.MIN_VALUE;
        return C3836e.a(this.f45612c, null, this);
    }
}
