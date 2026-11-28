package p153h0;

import F.H;
import K.F;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p090e0.b;
import p090e0.c;
import p090e0.f;
import p291o1.InterfaceC5569j;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C5267k implements l<l<? super b, ? extends Boolean>, Unit> {
        @Override // p308oi.l
        public final Unit invoke(l<? super b, ? extends Boolean> lVar) {
            ((p068d0.a) this.receiver).f56509b.g(lVar);
            return Unit.f62964a;
        }
    }

    public static final c a(InterfaceC5569j interfaceC5569j) {
        f fVar;
        p068d0.a aVar = new p068d0.a();
        R6.b.i(interfaceC5569j, e.f58978a, new Q7.j(new F(aVar, 5), 3, new a(1, aVar, p068d0.a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0)));
        H h3 = new H((Object) null);
        H<b> h10 = aVar.f56508a;
        Object[] objArr = h10.f3526a;
        int i10 = h10.f3527b;
        b bVar = null;
        boolean z10 = true;
        int i11 = 0;
        while (true) {
            fVar = f.f57075b;
            if (i11 >= i10) {
                break;
            }
            b bVar2 = (b) objArr[i11];
            if (!z10 || bVar2 != fVar) {
                if (bVar2 == fVar && bVar == fVar) {
                    z10 = false;
                } else {
                    if (bVar2 != fVar) {
                        H<l<b, Boolean>> h11 = aVar.f56509b;
                        Object[] objArr2 = h11.f3526a;
                        int i12 = h11.f3527b;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i12) {
                                if (((Boolean) ((l) objArr2[i13]).invoke(bVar2)).booleanValue()) {
                                    i13++;
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                    }
                    h3.g(bVar2);
                    z10 = false;
                    bVar = bVar2;
                }
            }
            i11++;
        }
        if (((b) (h3.d() ? null : h3.f3526a[h3.f3527b - 1])) == fVar) {
            h3.l(h3.f3527b - 1);
        }
        List list = h3.f3483c;
        List list2 = list;
        if (list == null) {
            H.b<E> bVar3 = new H.b<>(h3);
            h3.f3483c = bVar3;
            list2 = bVar3;
        }
        return new c(list2);
    }
}
