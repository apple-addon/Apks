package Z2;

import X2.C2700b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C5267k;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Z2.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2786w0 {

    /* JADX INFO: renamed from: Z2.w0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f27921a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p308oi.a aVar) {
            super(0);
            this.f27921a = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [Z2.O, java.lang.Object] */
        @Override // p308oi.a
        public final O invoke() {
            return this.f27921a.invoke();
        }
    }

    /* JADX INFO: renamed from: Z2.w0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b extends C5267k implements p308oi.a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27922a = new b(0, O.class, "<init>", "<init>()V", 0);

        @Override // p308oi.a
        public final O invoke() {
            return new O();
        }
    }

    public static final void a(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1257244356);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = b.f27922a;
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) ((p445vi.g) objA);
            c6994qI.z(-1115894518);
            c6994qI.z(1886828752);
            if (!(c6994qI.f86142a instanceof C2700b)) {
                Nj.K.g();
                throw null;
            }
            c6994qI.l();
            if (c6994qI.f86139S) {
                c6994qI.H(new a(aVar));
            } else {
                c6994qI.r();
            }
            F9.k.g(c6994qI, true, false, false);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2784v0(i10);
        }
    }

    public static final boolean b(X2.k kVar) {
        if (kVar instanceof O) {
            return true;
        }
        if (!(kVar instanceof X2.p)) {
            return false;
        }
        ArrayList arrayList = ((X2.p) kVar).f25531c;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (b((X2.k) it.next())) {
                return true;
            }
        }
        return false;
    }
}
