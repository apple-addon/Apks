package p662h0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p108F.C1181H;
import p212K.C2951F;
import p343Q7.C4751j;
import p363R6.C5033b;
import p591d0.C18029a;
import p610e0.AbstractC18217b;
import p610e0.C18218c;
import p610e0.C18221f;
import p786o1.InterfaceC21006j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: h0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18853j {

    /* JADX INFO: renamed from: h0.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends C19980k implements InterfaceC21233l<InterfaceC21233l<? super AbstractC18217b, ? extends Boolean>, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21233l<? super AbstractC18217b, ? extends Boolean> interfaceC21233l) {
            ((C18029a) this.receiver).f58006b.m2024g(interfaceC21233l);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C18218c m25092a(InterfaceC21006j interfaceC21006j) {
        C18221f c18221f;
        C18029a c18029a = new C18029a();
        C5033b.m7333i(interfaceC21006j, C18848e.f60538a, new C4751j(new C2951F(c18029a, 5), 3, new a(1, c18029a, C18029a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0)));
        C1181H c1181h = new C1181H((Object) null);
        C1181H<AbstractC18217b> c1181h2 = c18029a.f58005a;
        Object[] objArr = c1181h2.f3536a;
        int i10 = c1181h2.f3537b;
        AbstractC18217b abstractC18217b = null;
        boolean z10 = true;
        int i11 = 0;
        while (true) {
            c18221f = C18221f.f58588b;
            if (i11 >= i10) {
                break;
            }
            AbstractC18217b abstractC18217b2 = (AbstractC18217b) objArr[i11];
            if (!z10 || abstractC18217b2 != c18221f) {
                if (abstractC18217b2 == c18221f && abstractC18217b == c18221f) {
                    z10 = false;
                } else {
                    if (abstractC18217b2 != c18221f) {
                        C1181H<InterfaceC21233l<AbstractC18217b, Boolean>> c1181h3 = c18029a.f58006b;
                        Object[] objArr2 = c1181h3.f3536a;
                        int i12 = c1181h3.f3537b;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i12) {
                                if (((Boolean) ((InterfaceC21233l) objArr2[i13]).invoke(abstractC18217b2)).booleanValue()) {
                                    i13++;
                                } else {
                                    z10 = false;
                                }
                            }
                        }
                    }
                    c1181h.m2024g(abstractC18217b2);
                    z10 = false;
                    abstractC18217b = abstractC18217b2;
                }
            }
            i11++;
        }
        if (((AbstractC18217b) (c1181h.m2063d() ? null : c1181h.f3536a[c1181h.f3537b - 1])) == c18221f) {
            c1181h.m2029l(c1181h.f3537b - 1);
        }
        List list = c1181h.f3492c;
        List list2 = list;
        if (list == null) {
            C1181H.b<E> bVar = new C1181H.b<>(c1181h);
            c1181h.f3492c = bVar;
            list2 = bVar;
        }
        return new C18218c(list2);
    }
}
