package p128Fj;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p212K.C3034o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Fj.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1467p extends C13019q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: Fj.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1460i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterator f4521a;

        public a(Iterator it) {
            this.f4521a = it;
        }

        @Override // p128Fj.InterfaceC1460i
        public final Iterator<T> iterator() {
            return this.f4521a;
        }
    }

    /* JADX INFO: renamed from: t */
    public static <T> InterfaceC1460i<T> m2504t(Iterator<? extends T> it) {
        C19981l.m26525g(it, "<this>");
        return m2505u(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public static <T> InterfaceC1460i<T> m2505u(InterfaceC1460i<? extends T> interfaceC1460i) {
        return interfaceC1460i instanceof C1452a ? interfaceC1460i : new C1452a(interfaceC1460i);
    }

    /* JADX INFO: renamed from: v */
    public static final C1457f m2506v(InterfaceC1460i interfaceC1460i, InterfaceC21233l interfaceC21233l) {
        if (!(interfaceC1460i instanceof C1475x)) {
            return new C1457f(interfaceC1460i, new C3034o(1), interfaceC21233l);
        }
        C1475x c1475x = (C1475x) interfaceC1460i;
        return new C1457f(c1475x.f4541a, c1475x.f4542b, interfaceC21233l);
    }

    /* JADX INFO: renamed from: w */
    public static <T> InterfaceC1460i<T> m2507w(InterfaceC21222a<? extends T> nextFunction) {
        C19981l.m26525g(nextFunction, "nextFunction");
        return m2505u(new C1458g(nextFunction, new C1465n(nextFunction, 0)));
    }

    /* JADX INFO: renamed from: x */
    public static InterfaceC1460i m2508x(InterfaceC21233l nextFunction, Object obj) {
        C19981l.m26525g(nextFunction, "nextFunction");
        return obj == null ? C1455d.f4488a : new C1458g(new C1464m(obj, 0), nextFunction);
    }
}
