package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: Ta.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.text}, m24906m = "cleanupCompletedAnimations")
public final class C6431u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8348c f21672a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21673b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6429s f21674c;

    /* JADX INFO: renamed from: d */
    public int f21675d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6431u(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21674c = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21673b = obj;
        this.f21675d |= Integer.MIN_VALUE;
        return this.f21674c.m8676c(this);
    }
}
