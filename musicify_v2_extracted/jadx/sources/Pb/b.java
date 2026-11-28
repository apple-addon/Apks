package Pb;

import Nj.T0;
import Nj.Y;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Continuation<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T0 f15362a = Y.f13597b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Object, Unit> f15363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<Throwable, Unit> f15364c;

    public b(l lVar, l lVar2) {
        this.f15363b = lVar;
        this.f15364c = lVar2;
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return this.f15362a;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object obj2 = obj instanceof q.a ? null : obj;
        if (obj2 != null) {
            l<Throwable, Unit> lVar = this.f15364c;
            try {
                this.f15363b.invoke(obj2);
            } catch (Exception e10) {
                e10.toString();
                lVar.invoke(e10);
            }
        }
        Throwable thA = q.a(obj);
        if (thA != null) {
            this.f15364c.invoke(thA);
        }
    }
}
