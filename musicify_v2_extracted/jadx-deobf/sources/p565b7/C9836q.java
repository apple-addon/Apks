package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: b7.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.LibraryMediaProvider", m24904f = "LibraryMediaProvider.kt", m24905l = {C13449BR.isSelectAllChecked, C13449BR.isSeeAllVisible}, m24906m = "provideChildrenForArtist")
public final class C9836q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f35874a;

    /* JADX INFO: renamed from: b */
    public C9797B f35875b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f35876c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9797B f35877d;

    /* JADX INFO: renamed from: e */
    public int f35878e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9836q(C9797B c9797b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35877d = c9797b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35876c = obj;
        this.f35878e |= Integer.MIN_VALUE;
        return this.f35877d.m14119h(null, null, this);
    }
}
