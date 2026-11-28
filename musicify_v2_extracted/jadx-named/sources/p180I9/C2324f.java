package p180I9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: I9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1608}, m24906m = "awaitAnthemInitialization")
public final class C2324f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C2322d f7539a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f7540b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2322d f7541c;

    /* JADX INFO: renamed from: d */
    public int f7542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324f(C2322d c2322d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f7541c = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f7540b = obj;
        this.f7542d |= Integer.MIN_VALUE;
        return C2322d.m3652I(this.f7541c, this);
    }
}
