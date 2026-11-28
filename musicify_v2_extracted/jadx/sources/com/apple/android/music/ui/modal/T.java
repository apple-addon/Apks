package com.apple.android.music.ui.modal;

import S.C2062f1;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f50777a = new H0.h(1132821704, a.f50779a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f50778b = new H0.h(-1054611752, b.f50780a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50779a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C4117p0.b(6, 0, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35617D, C2062f1.f(O0.i.a.f14365a, N0.f50742a), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<S.R0, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50780a = new b();

        @Override // p308oi.q
        public final Unit invoke(S.R0 r10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.R0 it = r10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(it, "it");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }
}
