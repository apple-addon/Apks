package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler", f = "DeepLinkHandler.kt", l = {BR.drawableResId}, m = "resolveShortLink")
public final class C3839h extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3836e f45620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f45621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActivityC2871t f45622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f45623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3836e f45624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3839h(C3836e c3836e, p150gi.c cVar) {
        super(cVar);
        this.f45624e = c3836e;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f45623d = obj;
        this.f45625f |= Integer.MIN_VALUE;
        return C3836e.b(this.f45624e, null, null, this);
    }
}
