package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: H.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1766P extends AbstractC19983n implements InterfaceC21237p<EnumC1818m0, EnumC1818m0, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C1766P f5727a = new C1766P(2);

    @Override // p803oi.InterfaceC21237p
    public final Boolean invoke(EnumC1818m0 enumC1818m0, EnumC1818m0 enumC1818m1) {
        EnumC1818m0 enumC1818m2 = enumC1818m1;
        return Boolean.valueOf(enumC1818m0 == enumC1818m2 && enumC1818m2 == EnumC1818m0.PostExit);
    }
}
