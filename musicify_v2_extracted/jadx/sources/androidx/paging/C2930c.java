package androidx.paging;

import java.util.Iterator;

/* JADX INFO: renamed from: androidx.paging.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2930c extends T.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2928a<Object> f32703d;

    public C2930c(C2928a<Object> c2928a) {
        this.f32703d = c2928a;
    }

    @Override // androidx.paging.T.e
    public final void a(T4.D type, AbstractC2950x state) {
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(state, "state");
        Iterator it = this.f32703d.f32682i.iterator();
        while (it.hasNext()) {
            ((p308oi.p) it.next()).invoke(type, state);
        }
    }
}
