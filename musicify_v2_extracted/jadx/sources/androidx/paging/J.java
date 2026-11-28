package androidx.paging;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$1", f = "PageFetcherSnapshot.kt", l = {646, 658, 125, 669, 128, 680, 692, 125, 703, 128, 714, 726, 125, 737, 128, 748}, m = "emit")
public final class J extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f32551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f32552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f32553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f32554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f32555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f32556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f32557h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f32558j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ I.c.a<Object> f32559k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(I.c.a<Object> aVar, Continuation<? super J> continuation) {
        super(continuation);
        this.f32559k = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f32558j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.f32559k.c(this);
    }
}
