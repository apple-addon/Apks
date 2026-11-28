package p064Ck;

import ai.C8537n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;

/* JADX INFO: renamed from: Ck.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC0702m<T> {

    /* JADX INFO: renamed from: Ck.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ArrayList m1285a(InterfaceC0702m interfaceC0702m, C0680b padding) {
            C19981l.m26525g(padding, "padding");
            C0715s0 c0715s0Mo1272j = interfaceC0702m.mo1272j(padding);
            int i10 = b.f2374a[interfaceC0702m.mo1266a().ordinal()];
            float f10 = c0715s0Mo1272j.f2399a;
            float f11 = c0715s0Mo1272j.f2400b;
            if (i10 == 1) {
                ArrayList arrayListMo1270h = interfaceC0702m.mo1270h();
                ArrayList arrayList = new ArrayList();
                for (T t9 : arrayListMo1270h) {
                    InterfaceC0700l interfaceC0700l = (InterfaceC0700l) t9;
                    if (((int) (interfaceC0700l.mo1265d() & 4294967295L)) >= f10 && ((int) (interfaceC0700l.mo1265d() & 4294967295L)) + ((int) (interfaceC0700l.mo1264a() & 4294967295L)) <= f11) {
                        arrayList.add(t9);
                    }
                }
                return arrayList;
            }
            if (i10 != 2) {
                throw new C8537n();
            }
            ArrayList arrayListMo1270h2 = interfaceC0702m.mo1270h();
            ArrayList arrayList2 = new ArrayList();
            for (T t10 : arrayListMo1270h2) {
                InterfaceC0700l interfaceC0700l2 = (InterfaceC0700l) t10;
                if (((int) (interfaceC0700l2.mo1265d() >> 32)) >= f10 && ((int) (interfaceC0700l2.mo1265d() >> 32)) + ((int) (interfaceC0700l2.mo1264a() >> 32)) <= f11) {
                    arrayList2.add(t10);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: b */
        public static <T> int m1286b(InterfaceC0702m<? extends T> interfaceC0702m) {
            long jMo1268c;
            int i10 = b.f2374a[interfaceC0702m.mo1266a().ordinal()];
            if (i10 == 1) {
                jMo1268c = interfaceC0702m.mo1268c() & 4294967295L;
            } else {
                if (i10 != 2) {
                    throw new C8537n();
                }
                jMo1268c = interfaceC0702m.mo1268c() >> 32;
            }
            return (int) jMo1268c;
        }

        /* JADX INFO: renamed from: c */
        public static <T> C0715s0 m1287c(InterfaceC0702m<? extends T> interfaceC0702m, C0680b padding) {
            long jMo1268c;
            C19981l.m26525g(padding, "padding");
            int i10 = b.f2374a[interfaceC0702m.mo1266a().ordinal()];
            if (i10 == 1) {
                jMo1268c = interfaceC0702m.mo1268c() & 4294967295L;
            } else {
                if (i10 != 2) {
                    throw new C8537n();
                }
                jMo1268c = interfaceC0702m.mo1268c() >> 32;
            }
            return new C0715s0(padding.f2297a, ((int) jMo1268c) - padding.f2298b);
        }
    }

    /* JADX INFO: renamed from: Ck.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2374a;

        static {
            int[] iArr = new int[EnumC4150D0.values().length];
            try {
                iArr[EnumC4150D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2374a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    EnumC4150D0 mo1266a();

    /* JADX INFO: renamed from: b */
    boolean mo1267b();

    /* JADX INFO: renamed from: c */
    long mo1268c();

    /* JADX INFO: renamed from: d */
    int mo1269d();

    /* JADX INFO: renamed from: h */
    ArrayList mo1270h();

    /* JADX INFO: renamed from: i */
    List<InterfaceC0700l<T>> mo1271i(C0678a c0678a);

    /* JADX INFO: renamed from: j */
    C0715s0 mo1272j(C0680b c0680b);

    /* JADX INFO: renamed from: k */
    int mo1273k();

    /* JADX INFO: renamed from: l */
    C0715s0 mo1274l(C0678a c0678a);
}
