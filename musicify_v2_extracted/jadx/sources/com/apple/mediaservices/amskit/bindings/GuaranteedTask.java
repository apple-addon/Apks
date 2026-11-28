package com.apple.mediaservices.amskit.bindings;

import Nj.C1699g;
import Nj.G;
import com.apple.android.music.library3.W;
import java.lang.ref.Reference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.bytedeco.javacpp.Pointer;
import p020ai.r;
import p108ei.f;
import p108ei.g;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH$J\u0018\u0010\n\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;", "T", "", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "fromContinuation", "", "continuation", "Lkotlin/coroutines/Continuation;", "await", "keepAlive", "(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockingWait", "(Lorg/bytedeco/javacpp/Pointer;)Ljava/lang/Object;", "ICompletable", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class GuaranteedTask<T> extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ICompletable {
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTask$await$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bindings.GuaranteedTask", f = "GuaranteedTask.kt", l = {24}, m = "await")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ GuaranteedTask<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GuaranteedTask<T> guaranteedTask, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = guaranteedTask;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.await(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTask$blockingWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"", "T", "LNj/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.GuaranteedTask$blockingWait$1", f = "GuaranteedTask.kt", l = {36}, m = "invokeSuspend")
    public static final class C42261 extends i implements p<G, Continuation<? super T>, Object> {
        final /* synthetic */ Pointer $keepAlive;
        int label;
        final /* synthetic */ GuaranteedTask<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42261(GuaranteedTask<T> guaranteedTask, Pointer pointer, Continuation<? super C42261> continuation) {
            super(2, continuation);
            this.this$0 = guaranteedTask;
            this.$keepAlive = pointer;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42261(this.this$0, this.$keepAlive, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            GuaranteedTask<T> guaranteedTask = this.this$0;
            Pointer pointer = this.$keepAlive;
            this.label = 1;
            Object objAwait = guaranteedTask.await(pointer, this);
            return objAwait == aVar ? aVar : objAwait;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super T> continuation) {
            return ((C42261) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object await(Pointer pointer, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objA = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                r.b(objA);
                anonymousClass1.L$0 = pointer;
                anonymousClass1.label = 1;
                g gVar = new g(W.c(anonymousClass1));
                fromContinuation(gVar);
                objA = gVar.a();
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointer = (Pointer) anonymousClass1.L$0;
                r.b(objA);
            }
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            return objA;
        } catch (Throwable th2) {
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            throw th2;
        }
    }

    public final T blockingWait(Pointer keepAlive) {
        return (T) C1699g.d(f.f57341a, new C42261(this, keepAlive, null));
    }

    public abstract void fromContinuation(Continuation<? super T> continuation);
}
