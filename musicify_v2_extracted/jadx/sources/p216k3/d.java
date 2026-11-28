package p216k3;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", l = {112, 112}, m = "getValue", v = 1)
public final class d<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f61854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61855c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, c cVar) {
        super(cVar);
        this.f61854b = fVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61853a = obj;
        this.f61855c |= Integer.MIN_VALUE;
        return this.f61854b.a(null, null, null, this);
    }
}
