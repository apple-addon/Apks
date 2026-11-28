package com.apple.android.music.library3;

import S.C2062f1;
import V.InterfaceC2530v;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.library3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3674a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f44549a = new H0.h(1945346451, C0533a.f44553a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.h f44550b = new H0.h(-362202265, b.f44554a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H0.h f44551c = new H0.h(-993580687, c.f44555a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H0.h f44552d = new H0.h(-1482824097, d.f44556a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0533a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0533a f44553a = new C0533a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ba.C.f988a.i(null, interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f44554a = new b();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ba.C.f988a.d(O1.q.s(interfaceC6988n2, R.string.downloaded_music), 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f44555a = new c();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                E1.M.c(C2062f1.f(O0.i.a.f14365a, F.f44329a), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f44556a = new d();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                E1.M.c(C2062f1.f(O0.i.a.f14365a, F.f44330b), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
