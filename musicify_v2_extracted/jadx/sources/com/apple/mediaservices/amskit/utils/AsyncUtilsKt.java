package com.apple.mediaservices.amskit.utils;

import Nj.C1699g;
import Nj.G;
import Nj.I;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aR\u0010\t\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0018\b\u0004\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u001e\b\u0004\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001H\u0080H¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lkotlin/Function1;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "onCancel", "Lkotlin/coroutines/Continuation;", "", "nonCancellableTask", "launchWithCancellationListener", "(Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AsyncUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, d2 = {"T", "LNj/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2", f = "AsyncUtils.kt", l = {33}, m = "invokeSuspend")
    public static final class AnonymousClass2<T> extends i implements p<G, Continuation<? super T>, Object> {
        final /* synthetic */ l<Continuation<? super T>, Object> $nonCancellableTask;
        final /* synthetic */ l<CancellationException, Unit> $onCancel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1", f = "AsyncUtils.kt", l = {27}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
            final /* synthetic */ l<CancellationException, Unit> $onCancel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(l<? super CancellationException, Unit> lVar, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onCancel = lVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onCancel, continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        r.b(obj);
                        this.label = 1;
                        if (S.a(this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj);
                    }
                    throw new h();
                } catch (CancellationException e10) {
                    this.$onCancel.invoke(e10);
                    return Unit.f62964a;
                }
            }

            public final Object invokeSuspend$$forInline(Object obj) {
                try {
                    S.a(this);
                    throw new h();
                } catch (CancellationException e10) {
                    this.$onCancel.invoke(e10);
                    return Unit.f62964a;
                }
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(l<? super Continuation<? super T>, ? extends Object> lVar, l<? super CancellationException, Unit> lVar2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$nonCancellableTask = lVar;
            this.$onCancel = lVar2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.l.l();
            throw null;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0043  */
        /* JADX WARN: Code duplicated, block: B:27:0x0052  */
        /* JADX WARN: Code duplicated, block: B:29:0x0058  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1721r0 interfaceC1721r0;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1721r0 = (InterfaceC1721r0) this.L$0;
                try {
                    r.b(obj);
                    if (interfaceC1721r0 == null) {
                        return obj;
                    }
                    kotlin.jvm.internal.l.l();
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    if (interfaceC1721r0 != null) {
                        throw th;
                    }
                    kotlin.jvm.internal.l.l();
                    throw null;
                }
            }
            r.b(obj);
            try {
                J0 j0C = C1699g.c((G) this.L$0, null, I.UNDISPATCHED, new AnonymousClass1(this.$onCancel, null), 1);
                try {
                    l<Continuation<? super T>, Object> lVar = this.$nonCancellableTask;
                    this.L$0 = j0C;
                    this.label = 1;
                    Object objInvoke = lVar.invoke(this);
                    if (objInvoke == aVar) {
                        return aVar;
                    }
                    obj = objInvoke;
                    interfaceC1721r0 = j0C;
                    if (interfaceC1721r0 == null) {
                        return obj;
                    }
                    kotlin.jvm.internal.l.l();
                    throw null;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC1721r0 = j0C;
                    if (interfaceC1721r0 != null) {
                        throw th;
                    }
                    kotlin.jvm.internal.l.l();
                    throw null;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC1721r0 = null;
            }
        }

        public final Object invokeSuspend$$forInline(Object obj) throws Throwable {
            J0 j0C;
            try {
                j0C = C1699g.c((G) this.L$0, null, I.UNDISPATCHED, new AnonymousClass1(this.$onCancel, null), 1);
                try {
                    this.$nonCancellableTask.invoke(this);
                    kotlin.jvm.internal.l.l();
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    if (j0C == null) {
                        throw th;
                    }
                    kotlin.jvm.internal.l.l();
                    throw null;
                }
            } catch (Throwable th3) {
                th = th3;
                j0C = null;
            }
        }
    }

    public static final <T> Object launchWithCancellationListener(l<? super CancellationException, Unit> lVar, l<? super Continuation<? super T>, ? extends Object> lVar2, Continuation<? super T> continuation) {
        kotlin.jvm.internal.l.l();
        throw null;
    }
}
