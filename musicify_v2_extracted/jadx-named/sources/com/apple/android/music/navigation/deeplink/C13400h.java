package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler", m24904f = "DeepLinkHandler.kt", m24905l = {C13449BR.drawableResId}, m24906m = "resolveShortLink")
public final class C13400h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C13397e f46868a;

    /* JADX INFO: renamed from: b */
    public Uri f46869b;

    /* JADX INFO: renamed from: c */
    public ActivityC9033t f46870c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f46871d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13397e f46872e;

    /* JADX INFO: renamed from: f */
    public int f46873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13400h(C13397e c13397e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f46872e = c13397e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f46871d = obj;
        this.f46873f |= Integer.MIN_VALUE;
        return C13397e.m16991b(this.f46872e, null, null, this);
    }
}
