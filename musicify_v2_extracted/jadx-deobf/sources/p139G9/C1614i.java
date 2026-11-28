package p139G9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {104}, m24906m = "getPlaylistIdeas")
public final class C1614i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f5206a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1612g f5207b;

    /* JADX INFO: renamed from: c */
    public int f5208c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1614i(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5207b = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5206a = obj;
        this.f5208c |= Integer.MIN_VALUE;
        return this.f5207b.m2704d(this);
    }
}
