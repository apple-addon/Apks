package p074d6;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", l = {75}, m = "intercept")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f56627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i.a f56628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f56630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56631e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, c cVar) {
        super(cVar);
        this.f56630d = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f56629c = obj;
        this.f56631e |= Integer.MIN_VALUE;
        return this.f56630d.a(null, this);
    }
}
