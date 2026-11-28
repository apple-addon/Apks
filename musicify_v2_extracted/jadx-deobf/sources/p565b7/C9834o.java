package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.isLaunchAsLibraryItem}, m24906m = "fetchRecentLibraryItems")
public final class C9834o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9797B f35863b;

    /* JADX INFO: renamed from: c */
    public int f35864c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9834o(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35863b = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35862a = obj;
        this.f35864c |= Integer.MIN_VALUE;
        return this.f35863b.m14117f(null, 0, this);
    }
}
