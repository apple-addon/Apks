package Yj;

import J4.P1;
import Nj.S;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a extends C5267k implements q<b, f<?>, Object, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27430a = new a(3, b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p308oi.q
    public final Unit invoke(b bVar, f<?> fVar, Object obj) {
        b bVar2 = bVar;
        f<?> fVar2 = fVar;
        long j10 = bVar2.f27431a;
        if (j10 <= 0) {
            fVar2.b(Unit.f62964a);
        } else {
            P1 p8 = new P1(fVar2, 3, bVar2);
            l.e(fVar2, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            d dVar = (d) fVar2;
            p108ei.e eVar = dVar.f27436a;
            dVar.f27438c = S.d(eVar).h(j10, p8, eVar);
        }
        return Unit.f62964a;
    }
}
