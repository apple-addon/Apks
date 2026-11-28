package p202ja;

import Nj.G;
import O2.f;
import Qj.C1850z;
import Qj.InterfaceC1833h;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1", f = "SubscriptionPreferencesManager.kt", l = {BR.imageUrls}, m = "invokeSuspend")
public final class d1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60783a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1$1", f = "SubscriptionPreferencesManager.kt", l = {BR.imageUrl}, m = "invokeSuspend")
    public static final class a extends i implements q<InterfaceC1833h<? super O2.e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f60785b;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super O2.e> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            a aVar = new a(3, continuation);
            aVar.f60785b = interfaceC1833h;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60784a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f60785b;
                O2.a aVarA = f.a();
                this.f60784a = 1;
                if (interfaceC1833h.emit(aVarA, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f60786a = new b<>();

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            a1.f60657H.setValue((O2.e) obj);
            Unit unit = Unit.f62964a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return unit;
        }
    }

    public d1() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d1(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((d1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60783a;
        if (i10 == 0) {
            r.b(obj);
            a1.f60659a.getClass();
            C1850z c1850z = new C1850z(a1.j().f60418a.getData(), new a(3, null));
            InterfaceC1833h<? super Object> interfaceC1833h = b.f60786a;
            this.f60783a = 1;
            if (c1850z.collect(interfaceC1833h, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
