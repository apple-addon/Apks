package androidx.paging;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", l = {48}, m = "map")
public final class E<R> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C.d f32481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.p f32482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f32483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f32484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Collection f32485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f32486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C.d<Object> f32487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32488h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C.d dVar, p150gi.c cVar) {
        super(cVar);
        this.f32487g = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f32486f = obj;
        this.f32488h |= Integer.MIN_VALUE;
        return this.f32487g.a(null, this);
    }
}
