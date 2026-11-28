package p408Ta;

import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ta.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager", m24904f = "MetalShaderAnimationManager.kt", m24905l = {99, 104, 109, 114, C13449BR.duration, C13449BR.elapsedTimeFormatted, 127, 132}, m24906m = "transitionToEditState")
public final class C6372A extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6429s f21434a;

    /* JADX INFO: renamed from: b */
    public EnumC11156j f21435b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21222a f21436c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f21437d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6429s f21438e;

    /* JADX INFO: renamed from: f */
    public int f21439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6372A(C6429s c6429s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f21438e = c6429s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f21437d = obj;
        this.f21439f |= Integer.MIN_VALUE;
        return this.f21438e.m8681m(null, null, this);
    }
}
