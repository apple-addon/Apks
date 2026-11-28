package p202ja;

import K2.InterfaceC1581i;
import Nj.G;
import O2.j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.D;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1", f = "AppStatePreferencesManager.kt", l = {1367}, m = "invokeSuspend")
public final class C5121j extends i implements p<G, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D f60861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60862b;

    /* JADX INFO: renamed from: ja.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1$1", f = "AppStatePreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ D f60864b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(D d10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60864b = d10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60864b, continuation);
            aVar.f60863a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            O2.a aVar2 = (O2.a) this.f60863a;
            O2.e.a<Integer> aVar3 = C5107c.f60711G;
            Integer num = (Integer) aVar2.c(aVar3);
            int iIntValue = (num != null ? num.intValue() : 0) + 1;
            this.f60864b.f62967a = iIntValue;
            aVar2.h(aVar3, new Integer(iIntValue));
            return Unit.f62964a;
        }
    }

    public C5121j() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5121j(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Integer> continuation) {
        return ((C5121j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        D d10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60862b;
        if (i10 == 0) {
            r.b(obj);
            D d11 = new D();
            d11.f62967a = 1;
            C5107c.f60731a.getClass();
            InterfaceC1581i<O2.e> interfaceC1581i = C5107c.f().f60418a;
            a aVar2 = new a(d11, null);
            this.f60861a = d11;
            this.f60862b = 1;
            if (j.f(interfaceC1581i, aVar2, this) == aVar) {
                return aVar;
            }
            d10 = d11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = this.f60861a;
            r.b(obj);
        }
        return new Integer(d10.f62967a);
    }
}
