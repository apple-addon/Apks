package com.apple.android.music.ttml;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.ttml.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ttml.LyricsController", m24904f = "LyricsController.kt", m24905l = {88}, m24906m = "requestLyrics")
public final class C15348e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public long f51989a;

    /* JADX INFO: renamed from: b */
    public long f51990b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f51991c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C15349f f51992d;

    /* JADX INFO: renamed from: e */
    public int f51993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15348e(C15349f c15349f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f51992d = c15349f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f51991c = obj;
        this.f51993e |= Integer.MIN_VALUE;
        return this.f51992d.m19231e(0L, null, 0L, null, this);
    }
}
