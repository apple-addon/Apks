package p180I9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import lb.C20307b;

/* JADX INFO: renamed from: I9.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {847}, m24906m = "resolveSocialProfileId")
public final class C2335q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C2322d f7590a;

    /* JADX INFO: renamed from: b */
    public C20307b f7591b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7592c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2322d f7593d;

    /* JADX INFO: renamed from: e */
    public int f7594e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2335q(C2322d c2322d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f7593d = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f7592c = obj;
        this.f7594e |= Integer.MIN_VALUE;
        return C2322d.m3657N(this.f7593d, this);
    }
}
