package p312p1;

import Nj.H;
import O0.l;
import O0.m;
import android.view.View;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: p1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", l = {BR.isProfileEditMode}, m = "invokeSuspend", v = 1)
public final class C5661h0 extends i implements p<V0, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f67920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f67921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5663i0 f67922d;

    /* JADX INFO: renamed from: p1.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements V0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ V0 f67923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V0 f67924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AtomicReference<l<Unit>> f67925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C5663i0 f67926d;

        public a(V0 v9, AtomicReference<l<Unit>> atomicReference, C5663i0 c5663i0) {
            this.f67924b = v9;
            this.f67925c = atomicReference;
            this.f67926d = c5663i0;
            this.f67923a = v9;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p312p1.U0
        public final p129fi.a a(P0 p8, c cVar) {
            C5655e0 c5655e0;
            if (cVar instanceof C5655e0) {
                c5655e0 = (C5655e0) cVar;
                int i10 = c5655e0.f67905c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c5655e0.f67905c = i10 - Integer.MIN_VALUE;
                } else {
                    c5655e0 = new C5655e0(this, cVar);
                }
            } else {
                c5655e0 = new C5655e0(this, cVar);
            }
            Object obj = c5655e0.f67903a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c5655e0.f67905c;
            if (i11 == 0) {
                r.b(obj);
                C5659g0 c5659g0 = new C5659g0(this.f67926d, p8, this.f67924b, null);
                c5655e0.f67905c = 1;
                if (H.e(new m(C5657f0.f67908a, this.f67925c, c5659g0, null), c5655e0) == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new h();
        }

        @Override // Nj.G
        public final p108ei.e getCoroutineContext() {
            return this.f67923a.getCoroutineContext();
        }

        @Override // p312p1.U0
        public final View getView() {
            return this.f67923a.getView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5661h0(p<? super V0, ? super Continuation<?>, ? extends Object> pVar, C5663i0 c5663i0, Continuation<? super C5661h0> continuation) {
        super(2, continuation);
        this.f67921c = (i) pVar;
        this.f67922d = c5663i0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5661h0 c5661h0 = new C5661h0(this.f67921c, this.f67922d, continuation);
        c5661h0.f67920b = obj;
        return c5661h0;
    }

    @Override // p308oi.p
    public final Object invoke(V0 v9, Continuation<?> continuation) {
        return ((C5661h0) create(v9, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f67919a;
        if (i10 == 0) {
            r.b(obj);
            a aVar2 = new a((V0) this.f67920b, new AtomicReference(null), this.f67922d);
            this.f67919a = 1;
            if (this.f67921c.invoke(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
