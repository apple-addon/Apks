package com.apple.android.music.library.fragments;

import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3619b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f43986a = new H0.h(-901369460, a.f43987a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f43987a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                S5.b(O1.q.s(interfaceC6988n2, R.string.done), null, p411u1.a.a(interfaceC6988n2, R.color.white), 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 1, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 196608, 97274);
            }
            return Unit.f62964a;
        }
    }
}
