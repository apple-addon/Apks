package p074d6;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", l = {32}, m = "proceed")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f56651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f56652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f56654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, c cVar) {
        super(cVar);
        this.f56654d = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56653c = obj;
        this.f56655e |= Integer.MIN_VALUE;
        return this.f56654d.b(null, this);
    }
}
