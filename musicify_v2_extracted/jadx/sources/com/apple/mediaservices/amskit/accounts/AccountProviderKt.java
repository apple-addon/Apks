package com.apple.mediaservices.amskit.accounts;

import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.Pointer;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"adapt", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "keepAlive", "Lorg/bytedeco/javacpp/Pointer;", "(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AccountProviderKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.accounts.AccountProviderKt", f = "AccountProvider.kt", l = {86}, m = "adapt")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountProviderKt.adapt(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object adapt(MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTask, Pointer pointer, Continuation<? super Expected<MediaAccount>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwaitNullable = anonymousClass1.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwaitNullable);
            anonymousClass1.label = 1;
            objAwaitNullable = mediaAccountAdaptorUptrTask.awaitNullable(pointer, anonymousClass1);
            if (objAwaitNullable == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwaitNullable);
        }
        Expected expected = (Expected) objAwaitNullable;
        if (expected.getException() == null) {
            MediaAccountAdaptorUptr mediaAccountAdaptorUptr = (MediaAccountAdaptorUptr) expected.getOrNull();
            return mediaAccountAdaptorUptr == null ? Expected.INSTANCE.success(null) : Expected.INSTANCE.success(new MediaAccount(mediaAccountAdaptorUptr.toShared()));
        }
        Expected.Companion companion = Expected.INSTANCE;
        AMSException exception = expected.getException();
        l.d(exception);
        return companion.failure(exception);
    }
}
