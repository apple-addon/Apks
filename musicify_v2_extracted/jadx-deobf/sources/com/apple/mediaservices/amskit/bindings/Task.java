package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.Reference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.bytedeco.javacpp.Pointer;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p625ei.C18312g;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0087@¢\u0006\u0002\u0010\bJ\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0007J\u001c\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000eH$¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Task;", "T", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "await", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "keepAlive", "(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNullable", "blockingWait", "fromContinuation", "", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amskit/bindings/NativeExpected;", "ICompletable", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class Task<T> extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/Task$ICompletable;", "", "completeError", "", "error", "Lcom/apple/mediaservices/amskit/bindings/Error;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface ICompletable {
        void completeError(Error error);
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.Task$await$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.Task", m24904f = "Task.kt", m24905l = {29}, m24906m = "await")
    public static final class C158331 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ Task<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158331(Task<T> task, Continuation<? super C158331> continuation) {
            super(continuation);
            this.this$0 = task;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.await(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.Task$blockingWait$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"T", "LNj/G;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amskit/bindings/Expected;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.Task$blockingWait$1", m24904f = "Task.kt", m24905l = {51}, m24906m = "invokeSuspend")
    public static final class C158341 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Expected<T>>, Object> {
        final /* synthetic */ Pointer $keepAlive;
        int label;
        final /* synthetic */ Task<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158341(Task<T> task, Pointer pointer, Continuation<? super C158341> continuation) {
            super(2, continuation);
            this.this$0 = task;
            this.$keepAlive = pointer;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158341(this.this$0, this.$keepAlive, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            Task<T> task = this.this$0;
            Pointer pointer = this.$keepAlive;
            this.label = 1;
            Object objAwait = task.await(pointer, this);
            return objAwait == enumC18475a ? enumC18475a : objAwait;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Expected<T>> continuation) {
            return ((C158341) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object await(Pointer pointer, Continuation<? super Expected<T>> continuation) {
        C158331 c158331;
        if (continuation instanceof C158331) {
            c158331 = (C158331) continuation;
            int i10 = c158331.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158331.label = i10 - Integer.MIN_VALUE;
            } else {
                c158331 = new C158331(this, continuation);
            }
        } else {
            c158331 = new C158331(this, continuation);
        }
        Object objM24333a = c158331.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158331.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM24333a);
                c158331.L$0 = pointer;
                c158331.label = 1;
                C18312g c18312g = new C18312g(C12957W.m16698c(c158331));
                fromContinuation(c18312g);
                objM24333a = c18312g.m24333a();
                if (objM24333a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointer = (Pointer) c158331.L$0;
                C8541r.m11034b(objM24333a);
            }
            Expected<T> expected = ((NativeExpected) objM24333a).toExpected();
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            return expected;
        } catch (Throwable th2) {
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            throw th2;
        }
    }

    public final Object awaitNullable(Pointer pointer, Continuation<? super Expected<T>> continuation) {
        return await(pointer, continuation);
    }

    public final Expected<T> blockingWait(Pointer keepAlive) {
        return (Expected) C4101g.m6222d(C18311f.f58862a, new C158341(this, keepAlive, null));
    }

    public abstract void fromContinuation(Continuation<? super NativeExpected<T>> continuation);
}
