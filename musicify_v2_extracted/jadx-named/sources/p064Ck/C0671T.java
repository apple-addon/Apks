package p064Ck;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ck.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState", m24904f = "ReorderableLazyCollection.kt", m24905l = {382}, m24906m = "onDragStart-d-4ec7I$reordable_debug")
public final class C0671T extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C0663K f2267a;

    /* JADX INFO: renamed from: b */
    public Object f2268b;

    /* JADX INFO: renamed from: c */
    public InterfaceC0700l f2269c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0700l f2270d;

    /* JADX INFO: renamed from: e */
    public long f2271e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f2272f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0663K<Object> f2273g;

    /* JADX INFO: renamed from: h */
    public int f2274h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0671T(C0663K c0663k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f2273g = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f2272f = obj;
        this.f2274h |= Integer.MIN_VALUE;
        return this.f2273g.m1259g(null, 0L, this);
    }
}
