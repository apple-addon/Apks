package Ck;

import O.D0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ck.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1028m<T> {

    /* JADX INFO: renamed from: Ck.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static ArrayList a(InterfaceC1028m interfaceC1028m, C1017b padding) {
            kotlin.jvm.internal.l.g(padding, "padding");
            s0 s0VarJ = interfaceC1028m.j(padding);
            int i10 = b.f2375a[interfaceC1028m.a().ordinal()];
            float f10 = s0VarJ.f2400a;
            float f11 = s0VarJ.f2401b;
            if (i10 == 1) {
                ArrayList arrayListH = interfaceC1028m.h();
                ArrayList arrayList = new ArrayList();
                for (T t9 : arrayListH) {
                    InterfaceC1027l interfaceC1027l = (InterfaceC1027l) t9;
                    if (((int) (interfaceC1027l.d() & 4294967295L)) >= f10 && ((int) (interfaceC1027l.d() & 4294967295L)) + ((int) (interfaceC1027l.a() & 4294967295L)) <= f11) {
                        arrayList.add(t9);
                    }
                }
                return arrayList;
            }
            if (i10 != 2) {
                throw new p020ai.n();
            }
            ArrayList arrayListH2 = interfaceC1028m.h();
            ArrayList arrayList2 = new ArrayList();
            for (T t10 : arrayListH2) {
                InterfaceC1027l interfaceC1027l2 = (InterfaceC1027l) t10;
                if (((int) (interfaceC1027l2.d() >> 32)) >= f10 && ((int) (interfaceC1027l2.d() >> 32)) + ((int) (interfaceC1027l2.a() >> 32)) <= f11) {
                    arrayList2.add(t10);
                }
            }
            return arrayList2;
        }

        public static <T> int b(InterfaceC1028m<? extends T> interfaceC1028m) {
            long jC;
            int i10 = b.f2375a[interfaceC1028m.a().ordinal()];
            if (i10 == 1) {
                jC = interfaceC1028m.c() & 4294967295L;
            } else {
                if (i10 != 2) {
                    throw new p020ai.n();
                }
                jC = interfaceC1028m.c() >> 32;
            }
            return (int) jC;
        }

        public static <T> s0 c(InterfaceC1028m<? extends T> interfaceC1028m, C1017b padding) {
            long jC;
            kotlin.jvm.internal.l.g(padding, "padding");
            int i10 = b.f2375a[interfaceC1028m.a().ordinal()];
            if (i10 == 1) {
                jC = interfaceC1028m.c() & 4294967295L;
            } else {
                if (i10 != 2) {
                    throw new p020ai.n();
                }
                jC = interfaceC1028m.c() >> 32;
            }
            return new s0(padding.f2298a, ((int) jC) - padding.f2299b);
        }
    }

    /* JADX INFO: renamed from: Ck.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2375a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2375a = iArr;
        }
    }

    D0 a();

    boolean b();

    long c();

    int d();

    ArrayList h();

    List<InterfaceC1027l<T>> i(C1015a c1015a);

    s0 j(C1017b c1017b);

    int k();

    s0 l(C1015a c1015a);
}
