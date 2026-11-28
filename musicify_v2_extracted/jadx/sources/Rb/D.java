package Rb;

import Qj.InterfaceC1833h;
import Qj.k0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.P;
import com.apple.android.music.model.subscription.MusicEnumsKt;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1", f = "Utils.kt", l = {BR.useWidePointer}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f16969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f16970c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1$1", f = "Utils.kt", l = {463}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f16972b;

        /* JADX INFO: renamed from: Rb.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0187a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<Boolean> f16973a;

            public C0187a(InterfaceC7000t0<Boolean> interfaceC7000t0) {
                this.f16973a = interfaceC7000t0;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MusicStatus musicStatus;
                Object obj2 = ((P9.a) obj).f15328b;
                P9.i iVar = obj2 instanceof P9.i ? (P9.i) obj2 : null;
                if (iVar == null) {
                    return Unit.f62964a;
                }
                SubscriptionStatusMusic music = iVar.f15358c.getMusic();
                if (music != null && (musicStatus = MusicEnumsKt.toMusicStatus(music)) != null) {
                    boolean z10 = musicStatus == MusicStatus.ENABLED && A.b.g();
                    List<String> list = I.f16989a;
                    this.f16973a.setValue(Boolean.valueOf(z10));
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16972b = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f16972b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16971a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                List<String> list = I.f16989a;
                if (A.b.g()) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.h()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z10);
                InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f16972b;
                interfaceC7000t0.setValue(boolValueOf);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.f15342j;
                C0187a c0187a = new C0187a(interfaceC7000t0);
                this.f16971a = 1;
                Object objCollect = k0Var.f16132a.collect(new E(c0187a), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(androidx.lifecycle.C c10, InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super D> continuation) {
        super(2, continuation);
        this.f16969b = c10;
        this.f16970c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D(this.f16969b, this.f16970c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((D) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16968a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            AbstractC2922u.b bVar = AbstractC2922u.b.STARTED;
            a aVar2 = new a(this.f16970c, null);
            this.f16968a = 1;
            if (P.b(this.f16969b, bVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
