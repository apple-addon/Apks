package com.apple.android.music.navigation.deeplink;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.SongAlbumResolver", m24904f = "SongAlbumResolver.kt", m24905l = {45}, m24906m = "resolveParentAlbum")
public final class C13389G extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f46828a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13387E f46829b;

    /* JADX INFO: renamed from: c */
    public int f46830c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13389G(C13387E c13387e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f46829b = c13387e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f46828a = obj;
        this.f46830c |= Integer.MIN_VALUE;
        return this.f46829b.m16984a(null, null, this);
    }
}
