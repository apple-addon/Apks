package p447w1;

import kotlin.jvm.internal.n;
import p020ai.InterfaceC2826f;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends n implements p<C6546a<InterfaceC2826f<? extends Boolean>>, C6546a<InterfaceC2826f<? extends Boolean>>, C6546a<InterfaceC2826f<? extends Boolean>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f80109a = new F(2);

    @Override // p308oi.p
    public final C6546a<InterfaceC2826f<? extends Boolean>> invoke(C6546a<InterfaceC2826f<? extends Boolean>> c6546a, C6546a<InterfaceC2826f<? extends Boolean>> c6546a2) {
        String str;
        InterfaceC2826f interfaceC2826f;
        C6546a<InterfaceC2826f<? extends Boolean>> c6546a3 = c6546a;
        C6546a<InterfaceC2826f<? extends Boolean>> c6546a4 = c6546a2;
        if (c6546a3 == null || (str = c6546a3.f80127a) == null) {
            str = c6546a4.f80127a;
        }
        if (c6546a3 == null || (interfaceC2826f = c6546a3.f80128b) == null) {
            interfaceC2826f = c6546a4.f80128b;
        }
        return new C6546a<>(str, interfaceC2826f);
    }
}
