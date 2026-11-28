package p408Ta;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ta.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {407}, m24906m = "pauseBgForSpecifiedDuration")
public final class C6435y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6429s f21688a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21689b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6429s f21690c;

    /* JADX INFO: renamed from: d */
    public int f21691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6435y(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21690c = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21689b = obj;
        this.f21691d |= Integer.MIN_VALUE;
        return C6429s.m8669a(this.f21690c, 0L, this);
    }
}
