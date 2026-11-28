package com.apple.mediaservices.amskit.utils;

import ai.C8531h;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aR\u0010\t\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0018\b\u0004\u0010\u0005\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u001e\b\u0004\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001H\u0080H¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"T", "Lkotlin/Function1;", "Ljava/util/concurrent/CancellationException;", "Lkotlin/coroutines/cancellation/CancellationException;", "", "onCancel", "Lkotlin/coroutines/Continuation;", "", "nonCancellableTask", "launchWithCancellationListener", "(Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AsyncUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, m26487d2 = {"T", "LNj/G;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2", m24904f = "AsyncUtils.kt", m24905l = {33}, m24906m = "invokeSuspend")
    public static final class C159122<T> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super T>, Object> {
        final /* synthetic */ InterfaceC21233l<Continuation<? super T>, Object> $nonCancellableTask;
        final /* synthetic */ InterfaceC21233l<CancellationException, Unit> $onCancel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.utils.AsyncUtilsKt$launchWithCancellationListener$2$1", m24904f = "AsyncUtils.kt", m24905l = {27}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC21233l<CancellationException, Unit> $onCancel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC21233l<? super CancellationException, Unit> interfaceC21233l, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onCancel = interfaceC21233l;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onCancel, continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        this.label = 1;
                        if (C4075S.m6177a(this) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    throw new C8531h();
                } catch (CancellationException e10) {
                    this.$onCancel.invoke(e10);
                    return Unit.f64582a;
                }
            }

            public final Object invokeSuspend$$forInline(Object obj) {
                try {
                    C4075S.m6177a(this);
                    throw new C8531h();
                } catch (CancellationException e10) {
                    this.$onCancel.invoke(e10);
                    return Unit.f64582a;
                }
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C159122(InterfaceC21233l<? super Continuation<? super T>, ? extends Object> interfaceC21233l, InterfaceC21233l<? super CancellationException, Unit> interfaceC21233l2, Continuation<? super C159122> continuation) {
            super(2, continuation);
            this.$nonCancellableTask = interfaceC21233l;
            this.$onCancel = interfaceC21233l2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19981l.m26530l();
            throw null;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super T> continuation) {
            return ((C159122) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0042 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0043  */
        /* JADX WARN: Code duplicated, block: B:27:0x0052  */
        /* JADX WARN: Code duplicated, block: B:29:0x0058  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4124r0 interfaceC4124r0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4124r0 = (InterfaceC4124r0) this.L$0;
                try {
                    C8541r.m11034b(obj);
                    if (interfaceC4124r0 == null) {
                        return obj;
                    }
                    C19981l.m26530l();
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    if (interfaceC4124r0 != null) {
                        throw th;
                    }
                    C19981l.m26530l();
                    throw null;
                }
            }
            C8541r.m11034b(obj);
            try {
                C4059J0 c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.L$0, null, EnumC4056I.UNDISPATCHED, new AnonymousClass1(this.$onCancel, null), 1);
                try {
                    InterfaceC21233l<Continuation<? super T>, Object> interfaceC21233l = this.$nonCancellableTask;
                    this.L$0 = c4059j0M6221c;
                    this.label = 1;
                    Object objInvoke = interfaceC21233l.invoke(this);
                    if (objInvoke == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objInvoke;
                    interfaceC4124r0 = c4059j0M6221c;
                    if (interfaceC4124r0 == null) {
                        return obj;
                    }
                    C19981l.m26530l();
                    throw null;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC4124r0 = c4059j0M6221c;
                    if (interfaceC4124r0 != null) {
                        throw th;
                    }
                    C19981l.m26530l();
                    throw null;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC4124r0 = null;
            }
        }

        public final Object invokeSuspend$$forInline(Object obj) throws Throwable {
            C4059J0 c4059j0M6221c;
            try {
                c4059j0M6221c = C4101g.m6221c((InterfaceC4052G) this.L$0, null, EnumC4056I.UNDISPATCHED, new AnonymousClass1(this.$onCancel, null), 1);
                try {
                    this.$nonCancellableTask.invoke(this);
                    C19981l.m26530l();
                    throw null;
                } catch (Throwable th2) {
                    th = th2;
                    if (c4059j0M6221c == null) {
                        throw th;
                    }
                    C19981l.m26530l();
                    throw null;
                }
            } catch (Throwable th3) {
                th = th3;
                c4059j0M6221c = null;
            }
        }
    }

    public static final <T> Object launchWithCancellationListener(InterfaceC21233l<? super CancellationException, Unit> interfaceC21233l, InterfaceC21233l<? super Continuation<? super T>, ? extends Object> interfaceC21233l2, Continuation<? super T> continuation) {
        C19981l.m26530l();
        throw null;
    }
}
