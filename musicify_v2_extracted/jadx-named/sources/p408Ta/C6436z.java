package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: Ta.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.text, C13449BR.isPlaylist, C13449BR.topBody}, m24906m = "transitionBubbleState")
public final class C6436z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6429s f21692a;

    /* JADX INFO: renamed from: b */
    public EnumC6409g f21693b;

    /* JADX INFO: renamed from: c */
    public EnumC6403d f21694c;

    /* JADX INFO: renamed from: d */
    public EnumC6409g f21695d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8346a f21696e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f21697f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6429s f21698g;

    /* JADX INFO: renamed from: h */
    public int f21699h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6436z(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21698g = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21697f = obj;
        this.f21699h |= Integer.MIN_VALUE;
        C6429s c6429s = C6429s.f21652a;
        return this.f21698g.m8680l(null, null, this);
    }
}
