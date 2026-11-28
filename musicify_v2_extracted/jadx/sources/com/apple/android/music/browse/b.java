package com.apple.android.music.browse;

import Ba.C;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f38361a = new H0.h(-1563848506, a.f38363a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f38362b = new H0.h(-334666044, C0462b.f38364a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38363a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C c10 = C.f988a;
                interfaceC6988n2.P(-1121760821);
                Object objA = interfaceC6988n2.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new R4.b(3);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                c10.a(null, (p308oi.a) objA, null, null, interfaceC6988n2, 24624, 13);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.browse.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0462b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0462b f38364a = new C0462b();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                m.f38382a.b(interfaceC6988n2, 6);
            }
            return Unit.f62964a;
        }
    }
}
