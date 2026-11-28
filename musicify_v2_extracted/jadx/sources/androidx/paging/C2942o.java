package androidx.paging;

import kotlin.Unit;

/* JADX INFO: renamed from: androidx.paging.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2942o extends kotlin.jvm.internal.n implements p308oi.p<C2940m.a, C2940m.a, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f32830a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2942o(o0 o0Var) {
        super(2);
        this.f32830a = o0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(C2940m.a aVar, C2940m.a aVar2) {
        C2940m.a prependHint = aVar;
        C2940m.a appendHint = aVar2;
        kotlin.jvm.internal.l.g(prependHint, "prependHint");
        kotlin.jvm.internal.l.g(appendHint, "appendHint");
        o0 o0Var = prependHint.f32814a;
        T4.D d10 = T4.D.PREPEND;
        o0 o0Var2 = this.f32830a;
        if (com.apple.android.music.library3.librarypin.p.o(o0Var2, o0Var, d10)) {
            prependHint.f32814a = o0Var2;
            prependHint.f32815b.a(o0Var2);
        }
        if (com.apple.android.music.library3.librarypin.p.o(o0Var2, appendHint.f32814a, T4.D.APPEND)) {
            appendHint.f32814a = o0Var2;
            appendHint.f32815b.a(o0Var2);
        }
        return Unit.f62964a;
    }
}
