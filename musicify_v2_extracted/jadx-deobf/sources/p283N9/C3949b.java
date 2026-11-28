package p283N9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: N9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler", m24904f = "LyricsShareDeepLinkHandler.kt", m24905l = {141}, m24906m = "awaitMediaBrowser")
public final class C3949b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f13486a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3955h f13487b;

    /* JADX INFO: renamed from: c */
    public int f13488c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3949b(C3955h c3955h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f13487b = c3955h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13486a = obj;
        this.f13488c |= Integer.MIN_VALUE;
        C3955h c3955h = C3955h.f13516a;
        return this.f13487b.m6053b(this);
    }
}
