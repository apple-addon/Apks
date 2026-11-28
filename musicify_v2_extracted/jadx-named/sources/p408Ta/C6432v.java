package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ta.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDigitalMaster}, m24906m = "handleCancelTransition")
public final class C6432v extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6429s f21676a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21677b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6429s f21678c;

    /* JADX INFO: renamed from: d */
    public int f21679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6432v(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21678c = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21677b = obj;
        this.f21679d |= Integer.MIN_VALUE;
        return this.f21678c.m8677d(null, this);
    }
}
