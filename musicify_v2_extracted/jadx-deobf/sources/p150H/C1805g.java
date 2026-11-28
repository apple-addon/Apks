package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: H.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1805g extends AbstractC19983n implements InterfaceC21237p<EnumC1818m0, EnumC1818m0, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1765O0 f5844a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1805g(AbstractC1765O0 abstractC1765O0) {
        super(2);
        this.f5844a = abstractC1765O0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Boolean invoke(EnumC1818m0 enumC1818m0, EnumC1818m0 enumC1818m1) {
        EnumC1818m0 enumC1818m2 = enumC1818m0;
        EnumC1818m0 enumC1818m3 = enumC1818m1;
        EnumC1818m0 enumC1818m4 = EnumC1818m0.PostExit;
        return Boolean.valueOf(enumC1818m2 == enumC1818m4 && enumC1818m3 == enumC1818m4 && !this.f5844a.mo2992a().f5842e);
    }
}
