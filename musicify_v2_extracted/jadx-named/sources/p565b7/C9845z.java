package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {463, C13449BR.widthPercent}, m24906m = "provideChildrenForPlaylistFolder")
public final class C9845z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35928a;

    /* JADX INFO: renamed from: b */
    public C9797B f35929b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35930c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35931d;

    /* JADX INFO: renamed from: e */
    public int f35932e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9845z(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35931d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35930c = obj;
        this.f35932e |= Integer.MIN_VALUE;
        return this.f35931d.m14128q(null, this);
    }
}
