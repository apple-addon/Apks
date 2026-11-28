package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.normalScale, C13449BR.nonProfileFollowButtonText}, m24906m = "provideChildrenForLibraryAlbums")
public final class C9840u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35902a;

    /* JADX INFO: renamed from: b */
    public C9797B f35903b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35904c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35905d;

    /* JADX INFO: renamed from: e */
    public int f35906e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9840u(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35905d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35904c = obj;
        this.f35906e |= Integer.MIN_VALUE;
        return this.f35905d.m14123l(null, null, false, this);
    }
}
