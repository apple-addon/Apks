package com.apple.android.music.library3;

import S.C2062f1;
import V.InterfaceC2530v;
import com.apple.android.music.R;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.library3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3676b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f44565a = new H0.h(1603699537, a.f44566a, false);

    /* JADX INFO: renamed from: com.apple.android.music.library3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f44566a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2530v item = interfaceC2530v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                E1.M.c(C2062f1.f(O0.i.a.f14365a, E1.M.f(interfaceC6988n2, R.dimen.library_section_list_bottom_margin)), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }
}
