package androidx.paging;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9332n extends AbstractC19983n implements InterfaceC21237p<C9330m.a, C9330m.a, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC6285D f33323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9335o0 f33324b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9332n(EnumC6285D enumC6285D, AbstractC9335o0 abstractC9335o0) {
        super(2);
        this.f33323a = enumC6285D;
        this.f33324b = abstractC9335o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(C9330m.a aVar, C9330m.a aVar2) {
        C9330m.a prependHint = aVar;
        C9330m.a appendHint = aVar2;
        C19981l.m26525g(prependHint, "prependHint");
        C19981l.m26525g(appendHint, "appendHint");
        EnumC6285D enumC6285D = EnumC6285D.PREPEND;
        EnumC6285D enumC6285D2 = this.f33323a;
        AbstractC9335o0 abstractC9335o0 = this.f33324b;
        if (enumC6285D2 == enumC6285D) {
            prependHint.f33313a = abstractC9335o0;
            if (abstractC9335o0 != null) {
                prependHint.f33314b.mo7104a(abstractC9335o0);
            }
        } else {
            appendHint.f33313a = abstractC9335o0;
            if (abstractC9335o0 != null) {
                appendHint.f33314b.mo7104a(abstractC9335o0);
            }
        }
        return Unit.f64582a;
    }
}
