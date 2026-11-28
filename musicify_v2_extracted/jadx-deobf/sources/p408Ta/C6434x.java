package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ta.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.impressionIds}, m24906m = "handleLoadedTransition")
public final class C6434x extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6429s f21684a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21685b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6429s f21686c;

    /* JADX INFO: renamed from: d */
    public int f21687d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6434x(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21686c = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21685b = obj;
        this.f21687d |= Integer.MIN_VALUE;
        C6429s c6429s = C6429s.f21652a;
        return this.f21686c.m8679f(this);
    }
}
