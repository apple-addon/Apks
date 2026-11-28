package com.apple.android.music.player2;

import kotlin.Unit;
import p446w0.M4;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3982b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f47372a = new H0.h(219658699, a.f47373a, false);

    /* JADX INFO: renamed from: com.apple.android.music.player2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<M4, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f47373a = new a();

        @Override // p308oi.q
        public final Unit invoke(M4 m10, InterfaceC6988n interfaceC6988n, Integer num) {
            M4 it = m10;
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
