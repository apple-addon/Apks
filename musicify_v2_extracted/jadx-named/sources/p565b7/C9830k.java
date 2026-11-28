package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {539}, m24906m = "checkLibraryForPlaylists")
public final class C9830k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9797B f35843b;

    /* JADX INFO: renamed from: c */
    public int f35844c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9830k(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35843b = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35842a = obj;
        this.f35844c |= Integer.MIN_VALUE;
        return this.f35843b.m14113b(null, false, this);
    }
}
