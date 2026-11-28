package p139G9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", m24904f = "AnthemSessionRepository.kt", m24905l = {C13449BR.downloaded}, m24906m = "getPlaylistIdeas")
public final class C1621p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f5247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1624s f5248b;

    /* JADX INFO: renamed from: c */
    public int f5249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1621p(C1624s c1624s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5248b = c1624s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5247a = obj;
        this.f5249c |= Integer.MIN_VALUE;
        return this.f5248b.m2712b(this);
    }
}
