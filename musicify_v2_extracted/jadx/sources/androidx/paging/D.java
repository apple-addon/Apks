package androidx.paging;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", l = {128}, m = "map")
public final class D<R> extends p150gi.c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f32468H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p308oi.p f32469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C.b f32470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T4.D f32471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Collection f32472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f32473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n0 f32474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f32475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Collection f32476h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Iterator f32477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Collection f32478k;
    public Collection l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f32479x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ C.b<Object> f32480y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(C.b bVar, p150gi.c cVar) {
        super(cVar);
        this.f32480y = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f32479x = obj;
        this.f32468H |= Integer.MIN_VALUE;
        return this.f32480y.a(null, this);
    }
}
