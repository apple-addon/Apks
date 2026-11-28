package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isCloudIdUniversal}, m24906m = "provideChildrenForLibraryRecentlyAdded")
public final class C9843x extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9797B f35917a;

    /* JADX INFO: renamed from: b */
    public List f35918b;

    /* JADX INFO: renamed from: c */
    public C9797B f35919c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f35920d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9797B f35921e;

    /* JADX INFO: renamed from: f */
    public int f35922f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9843x(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35921e = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35920d = obj;
        this.f35922f |= Integer.MIN_VALUE;
        return this.f35921e.m14126o(null, null, this);
    }
}
