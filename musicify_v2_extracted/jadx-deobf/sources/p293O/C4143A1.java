package p293O;

import ai.InterfaceC8529f;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: O.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.UpdatableAnimationState", m24904f = "UpdatableAnimationState.kt", m24905l = {100, C13449BR.fullName}, m24906m = "animateToZero", m24907v = 1)
public final class C4143A1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC8529f f13868a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21222a f13869b;

    /* JADX INFO: renamed from: c */
    public float f13870c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f13871d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4146B1 f13872e;

    /* JADX INFO: renamed from: f */
    public int f13873f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4143A1(C4146B1 c4146b1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f13872e = c4146b1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f13871d = obj;
        this.f13873f |= Integer.MIN_VALUE;
        return this.f13872e.m6308a(null, null, this);
    }
}
