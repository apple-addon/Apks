package p558b0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108F.C1181H;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.C4705g;
import p335Q.C4706h;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4711m;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: b0.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9644V0<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1181H<InterfaceC4708j> f34946a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9647W0 f34947b;

    public C9644V0(C1181H<InterfaceC4708j> c1181h, C9647W0 c9647w0) {
        this.f34946a = c1181h;
        this.f34947b = c9647w0;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
        boolean z10 = interfaceC4708j instanceof C4705g;
        C1181H<InterfaceC4708j> c1181h = this.f34946a;
        if (z10 || (interfaceC4708j instanceof C4702d) || (interfaceC4708j instanceof InterfaceC4711m.b)) {
            c1181h.m2024g(interfaceC4708j);
        } else if (interfaceC4708j instanceof C4706h) {
            c1181h.m2028k(((C4706h) interfaceC4708j).f15763a);
        } else if (interfaceC4708j instanceof C4703e) {
            c1181h.m2028k(((C4703e) interfaceC4708j).f15757a);
        } else if (interfaceC4708j instanceof InterfaceC4711m.c) {
            c1181h.m2028k(((InterfaceC4711m.c) interfaceC4708j).f15772a);
        } else if (interfaceC4708j instanceof InterfaceC4711m.a) {
            c1181h.m2028k(((InterfaceC4711m.a) interfaceC4708j).f15770a);
        }
        Object[] objArr = c1181h.f3536a;
        int i10 = c1181h.f3537b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C9647W0 c9647w0 = this.f34947b;
            if (i11 >= i10) {
                c9647w0.f34955b.mo31949f(i12);
                return Unit.f64582a;
            }
            InterfaceC4708j interfaceC4708j2 = (InterfaceC4708j) objArr[i11];
            if (interfaceC4708j2 instanceof C4705g) {
                c9647w0.getClass();
                i12 |= 2;
            } else if (interfaceC4708j2 instanceof C4702d) {
                c9647w0.getClass();
                i12 |= 1;
            } else if (interfaceC4708j2 instanceof InterfaceC4711m.b) {
                c9647w0.getClass();
                i12 |= 4;
            }
            i11++;
        }
    }
}
