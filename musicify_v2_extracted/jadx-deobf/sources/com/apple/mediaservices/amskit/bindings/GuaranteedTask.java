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
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH$J\u0018\u0010\n\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0002\u0010\fJ\u0015\u0010\r\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask;", "T", "", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "fromContinuation", "", "continuation", "Lkotlin/coroutines/Continuation;", "await", "keepAlive", "(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockingWait", "(Lorg/bytedeco/javacpp/Pointer;)Ljava/lang/Object;", "ICompletable", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class GuaranteedTask<T> extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/GuaranteedTask$ICompletable;", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface ICompletable {
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTask$await$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.GuaranteedTask", m24904f = "GuaranteedTask.kt", m24905l = {24}, m24906m = "await")
    public static final class C158041 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ GuaranteedTask<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158041(GuaranteedTask<T> guaranteedTask, Continuation<? super C158041> continuation) {
            super(continuation);
            this.this$0 = guaranteedTask;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.await(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.GuaranteedTask$blockingWait$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, m26487d2 = {"", "T", "LNj/G;", "<anonymous>"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.GuaranteedTask$blockingWait$1", m24904f = "GuaranteedTask.kt", m24905l = {36}, m24906m = "invokeSuspend")
    public static final class C158051 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super T>, Object> {
        final /* synthetic */ Pointer $keepAlive;
        int label;
        final /* synthetic */ GuaranteedTask<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C158051(GuaranteedTask<T> guaranteedTask, Pointer pointer, Continuation<? super C158051> continuation) {
            super(2, continuation);
            this.this$0 = guaranteedTask;
            this.$keepAlive = pointer;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C158051(this.this$0, this.$keepAlive, continuation);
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
            GuaranteedTask<T> guaranteedTask = this.this$0;
            Pointer pointer = this.$keepAlive;
            this.label = 1;
            Object objAwait = guaranteedTask.await(pointer, this);
            return objAwait == enumC18475a ? enumC18475a : objAwait;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super T> continuation) {
            return ((C158051) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object await(Pointer pointer, Continuation<? super T> continuation) {
        C158041 c158041;
        if (continuation instanceof C158041) {
            c158041 = (C158041) continuation;
            int i10 = c158041.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c158041.label = i10 - Integer.MIN_VALUE;
            } else {
                c158041 = new C158041(this, continuation);
            }
        } else {
            c158041 = new C158041(this, continuation);
        }
        Object objM24333a = c158041.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c158041.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM24333a);
                c158041.L$0 = pointer;
                c158041.label = 1;
                C18312g c18312g = new C18312g(C12957W.m16698c(c158041));
                fromContinuation(c18312g);
                objM24333a = c18312g.m24333a();
                if (objM24333a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointer = (Pointer) c158041.L$0;
                C8541r.m11034b(objM24333a);
            }
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            return objM24333a;
        } catch (Throwable th2) {
            Reference.reachabilityFence(this);
            if (pointer != null) {
                Reference.reachabilityFence(pointer);
            }
            throw th2;
        }
    }

    public final T blockingWait(Pointer keepAlive) {
        return (T) C4101g.m6222d(C18311f.f58862a, new C158051(this, keepAlive, null));
    }

    public abstract void fromContinuation(Continuation<? super T> continuation);
}
