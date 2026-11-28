package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: Ta.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.text, C13449BR.reaction}, m24906m = "waitForBubbleAnimations")
public final class C6375D extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f21446a;

    /* JADX INFO: renamed from: b */
    public C8348c f21447b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21448c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6429s f21449d;

    /* JADX INFO: renamed from: e */
    public int f21450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6375D(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21449d = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21448c = obj;
        this.f21450e |= Integer.MIN_VALUE;
        C6429s c6429s = C6429s.f21652a;
        return this.f21449d.m8683o(null, this);
    }
}
