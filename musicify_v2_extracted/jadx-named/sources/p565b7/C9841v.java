package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.live, C13449BR.lines, C13449BR.margin}, m24906m = "provideChildrenForLibraryArtists")
public final class C9841v extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35907a;

    /* JADX INFO: renamed from: b */
    public C9797B f35908b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35909c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35910d;

    /* JADX INFO: renamed from: e */
    public int f35911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9841v(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35910d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35909c = obj;
        this.f35911e |= Integer.MIN_VALUE;
        return this.f35910d.m14124m(null, 0, null, false, this);
    }
}
