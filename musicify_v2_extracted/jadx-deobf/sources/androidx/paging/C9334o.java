package androidx.paging;

import com.apple.android.music.library3.librarypin.C13018p;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9334o extends AbstractC19983n implements InterfaceC21237p<C9330m.a, C9330m.a, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9335o0 f33330a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9334o(AbstractC9335o0 abstractC9335o0) {
        super(2);
        this.f33330a = abstractC9335o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(C9330m.a aVar, C9330m.a aVar2) {
        C9330m.a prependHint = aVar;
        C9330m.a appendHint = aVar2;
        C19981l.m26525g(prependHint, "prependHint");
        C19981l.m26525g(appendHint, "appendHint");
        AbstractC9335o0 abstractC9335o0 = prependHint.f33313a;
        EnumC6285D enumC6285D = EnumC6285D.PREPEND;
        AbstractC9335o0 abstractC9335o1 = this.f33330a;
        if (C13018p.m16752o(abstractC9335o1, abstractC9335o0, enumC6285D)) {
            prependHint.f33313a = abstractC9335o1;
            prependHint.f33314b.mo7104a(abstractC9335o1);
        }
        if (C13018p.m16752o(abstractC9335o1, appendHint.f33313a, EnumC6285D.APPEND)) {
            appendHint.f33313a = abstractC9335o1;
            appendHint.f33314b.mo7104a(abstractC9335o1);
        }
        return Unit.f64582a;
    }
}
