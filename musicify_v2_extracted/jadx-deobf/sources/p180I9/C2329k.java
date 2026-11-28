package p180I9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19960B;

/* JADX INFO: renamed from: I9.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl", m24904f = "MediaApiPlaylistSessionImpl.kt", m24905l = {1166}, m24906m = "hasPlaylistItems")
public final class C2329k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C2322d f7564a;

    /* JADX INFO: renamed from: b */
    public C19960B f7565b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f7566c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2322d f7567d;

    /* JADX INFO: renamed from: e */
    public int f7568e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2329k(C2322d c2322d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f7567d = c2322d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f7566c = obj;
        this.f7568e |= Integer.MIN_VALUE;
        return C2322d.m3655L(this.f7567d, null, this);
    }
}
