package p216k3;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {BR.duration, BR.duration}, m = "updateValue", v = 1)
public final class e<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f61856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f61857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f61858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61859d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, c cVar) {
        super(cVar);
        this.f61858c = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61857b = obj;
        this.f61859d |= Integer.MIN_VALUE;
        return this.f61858c.d(null, null, null, null, this);
    }
}
