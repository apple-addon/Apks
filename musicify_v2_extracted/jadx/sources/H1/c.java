package H1;

import D1.A;
import android.graphics.Typeface;
import p308oi.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f5974a;

    public /* synthetic */ c(d dVar) {
        this.f5974a = dVar;
    }

    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        d dVar = this.f5974a;
        A a10 = dVar.f5979e.a((D1.f) obj, (D1.p) obj2, ((D1.n) obj3).f2513a, ((D1.o) obj4).f2514a);
        if (a10 instanceof A.a) {
            Object obj5 = ((A.a) a10).f2492a;
            kotlin.jvm.internal.l.e(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        o oVar = new o(a10, dVar.f5984j);
        dVar.f5984j = oVar;
        Object obj6 = oVar.f6009c;
        kotlin.jvm.internal.l.e(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
