package p408Ta;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import p537Zj.C8348c;

/* JADX INFO: renamed from: Ta.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.text}, m24906m = "addBubbleAnimations")
public final class C6430t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public EnumC6409g f21666a;

    /* JADX INFO: renamed from: b */
    public List f21667b;

    /* JADX INFO: renamed from: c */
    public C8348c f21668c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f21669d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6429s f21670e;

    /* JADX INFO: renamed from: f */
    public int f21671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6430t(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21670e = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21669d = obj;
        this.f21671f |= Integer.MIN_VALUE;
        return this.f21670e.m8675b(null, null, this);
    }
}
