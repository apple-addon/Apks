package p446w0;

import E1.L;
import Nj.C1727u0;
import Nj.G;
import S.T0;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p466x0.M;
import p466x0.T;
import p506z0.InterfaceC7000t0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", f = "DateInput.kt", l = {}, m = "invokeSuspend")
public final class C0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f78014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f78015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f78016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Locale f78017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<L> f78018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(Long l, M m10, T t9, Locale locale, InterfaceC7000t0<L> interfaceC7000t0, Continuation<? super C0> continuation) {
        super(2, continuation);
        this.f78014a = l;
        this.f78015b = m10;
        this.f78016c = t9;
        this.f78017d = locale;
        this.f78018e = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0(this.f78014a, this.f78015b, this.f78016c, this.f78017d, this.f78018e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        Long l = this.f78014a;
        if (l != null) {
            String strA = this.f78015b.a(l.longValue(), this.f78016c.f82562c, this.f78017d);
            L l10 = new L(4, strA.length() == 0 ? W.f86327b : C1727u0.d(strA.length(), strA.length()), strA);
            T0 t9 = D0.f78046a;
            this.f78018e.setValue(l10);
        }
        return Unit.f62964a;
    }
}
