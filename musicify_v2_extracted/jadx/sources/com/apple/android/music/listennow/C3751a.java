package com.apple.android.music.listennow;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.listennow.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3751a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f45214a = new H0.h(-1925047983, C0539a.f45215a, false);

    /* JADX INFO: renamed from: com.apple.android.music.listennow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0539a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0539a f45215a = new C0539a();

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
}
