package p064Ck;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ck.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC0710q {

    /* JADX INFO: renamed from: Ck.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC4280i m1291a(InterfaceC0710q interfaceC0710q, InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, int i10) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            boolean z11 = z10;
            if ((i10 & 4) != 0) {
                interfaceC21233l = new C0706o(0);
            }
            InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
            if ((i10 & 8) != 0) {
                interfaceC21222a = new C0708p(0);
            }
            return interfaceC0710q.mo1289a(interfaceC4280i, z11, null, interfaceC21233l2, interfaceC21222a, InterfaceC0682c.b.f2302a);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC4280i mo1289a(InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC4709k interfaceC4709k, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC0682c interfaceC0682c);

    /* JADX INFO: renamed from: b */
    InterfaceC4280i mo1290b(InterfaceC4280i interfaceC4280i, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a);
}
