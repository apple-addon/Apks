package com.apple.mediaservices.amsfacade.internal;

import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a.\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\b\u0010\u0006\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "block", "apiExceptionToErrorCode", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "apiExceptionToOptional", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "mapAmsException", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ErrorMappingKt {
    private static final String TAG = "AmsErrorMapping";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", f = "ErrorMapping.kt", l = {12}, m = "apiExceptionToErrorCode")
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
            return ErrorMappingKt.apiExceptionToErrorCode(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", f = "ErrorMapping.kt", l = {26}, m = "apiExceptionToOptional")
    public static final class C42031<T> extends c {
        int label;
        /* synthetic */ Object result;

        public C42031(Continuation<? super C42031> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ErrorMappingKt.apiExceptionToOptional(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object apiExceptionToErrorCode(l<? super Continuation<? super ErrorCode>, ? extends Object> lVar, Continuation<? super ErrorCode> continuation) {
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
        Object objInvoke = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                r.b(objInvoke);
                anonymousClass1.label = 1;
                objInvoke = lVar.invoke(anonymousClass1);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objInvoke);
            }
            return (ErrorCode) objInvoke;
        } catch (AMSException e10) {
            return mapAmsException(e10);
        } catch (CancellationException e11) {
            throw e11;
        } catch (Exception e12) {
            return new ErrorCode(Error.DefaultFailure, e12.getMessage(), null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object apiExceptionToOptional(l<? super Continuation<? super T>, ? extends Object> lVar, Continuation<? super T> continuation) {
        C42031 c42031;
        if (continuation instanceof C42031) {
            c42031 = (C42031) continuation;
            int i10 = c42031.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42031.label = i10 - Integer.MIN_VALUE;
            } else {
                c42031 = new C42031(continuation);
            }
        } else {
            c42031 = new C42031(continuation);
        }
        Object obj = c42031.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42031.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            c42031.label = 1;
            Object objInvoke = lVar.invoke(c42031);
            return objInvoke == aVar ? aVar : objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final ErrorCode mapAmsException(AMSException e10) {
        Error error;
        kotlin.jvm.internal.l.g(e10, "e");
        int i10 = (int) e10.errorCode;
        if (i10 == AMSException.ErrorCode.cancelled.value || i10 == AMSException.ErrorCode.userCancelled.value) {
            error = Error.UserCancelled;
        } else if (i10 == AMSException.ErrorCode.inconsistentState.value) {
            error = Error.ServiceUnavailable;
        } else if (i10 == AMSException.ErrorCode.noBag.value || (200 <= i10 && i10 < 207)) {
            error = Error.DefaultFailure;
        } else if (i10 == AMSException.ErrorCode.noAccount.value) {
            error = Error.AuthFailed;
        } else if (i10 == AMSException.ErrorCode.acceptPrivacyFailed.value) {
            error = Error.PrivacyRequired;
        } else if ((101 <= i10 && i10 < 108) || (109 <= i10 && i10 < 112)) {
            error = Error.AuthFailed;
        } else if (i10 == AMSException.ErrorCode.timeout.value || (300 <= i10 && i10 < 316)) {
            error = Error.NetworkFailure;
        } else if (400 <= i10 && i10 < 411) {
            error = Error.DefaultFailure;
        } else if (600 <= i10 && i10 < 681) {
            error = Error.DefaultFailure;
        } else if (700 > i10 || i10 >= 800) {
            error = (1200 > i10 || i10 >= 1211) ? Error.DefaultFailure : Error.AuthFailed;
        } else {
            error = Error.UserCancelled;
        }
        String message = e10.getMessage();
        if (message == null) {
            message = e10.errorChain;
        }
        return new ErrorCode(error, message, Integer.valueOf(i10));
    }
}
