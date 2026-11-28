package androidx.paging;

import kotlin.Unit;

/* JADX INFO: renamed from: androidx.paging.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2941n extends kotlin.jvm.internal.n implements p308oi.p<C2940m.a, C2940m.a, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.D f32823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f32824b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2941n(T4.D d10, o0 o0Var) {
        super(2);
        this.f32823a = d10;
        this.f32824b = o0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(C2940m.a aVar, C2940m.a aVar2) {
        C2940m.a prependHint = aVar;
        C2940m.a appendHint = aVar2;
        kotlin.jvm.internal.l.g(prependHint, "prependHint");
        kotlin.jvm.internal.l.g(appendHint, "appendHint");
        T4.D d10 = T4.D.PREPEND;
        T4.D d11 = this.f32823a;
        o0 o0Var = this.f32824b;
        if (d11 == d10) {
            prependHint.f32814a = o0Var;
            if (o0Var != null) {
                prependHint.f32815b.a(o0Var);
            }
        } else {
            appendHint.f32814a = o0Var;
            if (o0Var != null) {
                appendHint.f32815b.a(o0Var);
            }
        }
        return Unit.f62964a;
    }
}
