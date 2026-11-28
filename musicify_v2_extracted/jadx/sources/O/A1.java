package O;

import com.apple.android.music.playback.BR;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", l = {100, BR.fullName}, m = "animateToZero", v = 1)
public final class A1 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2826f f13694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.a f13695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f13696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B1 f13698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13699f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(B1 b10, p150gi.c cVar) {
        super(cVar);
        this.f13698e = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f13697d = obj;
        this.f13699f |= Integer.MIN_VALUE;
        return this.f13698e.a(null, null, this);
    }
}
