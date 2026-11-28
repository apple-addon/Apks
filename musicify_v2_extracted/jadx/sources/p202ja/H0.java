package p202ja;

import Nj.G;
import Nj.Q0;
import Nj.S0;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1", f = "PreferencesManagerBridge.kt", l = {93}, m = "invokeSuspend")
public final class H0 extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<?> f60474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f60476d;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1$1", f = "PreferencesManagerBridge.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ i f60478b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60478b = (i) lVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [gi.i, oi.l] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60478b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<Object> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.l] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60477a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f60477a = 1;
            Object objInvoke = this.f60478b.invoke(this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public H0(O2.e.a<?> aVar, Object obj, l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super H0> continuation) {
        super(2, continuation);
        this.f60474b = aVar;
        this.f60475c = obj;
        this.f60476d = (i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H0(this.f60474b, this.f60475c, this.f60476d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((H0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60473a;
        O2.e.a<?> aVar2 = this.f60474b;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            a aVar3 = new a(this.f60476d, null);
            this.f60473a = 1;
            Object objB = S0.b(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, aVar3, this);
            return objB == aVar ? aVar : objB;
        } catch (Q0 unused) {
            I0 i11 = I0.f60480a;
            String str = aVar2.f14422a;
            return this.f60475c;
        } catch (Exception unused2) {
            I0 i12 = I0.f60480a;
            String str2 = aVar2.f14422a;
            return this.f60475c;
        }
    }
}
