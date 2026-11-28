package com.apple.mediaservices.amsfacade.internal;

import ai.C8541r;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a.\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@¢\u0006\u0004\b\b\u0010\u0006\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "block", "apiExceptionToErrorCode", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "apiExceptionToOptional", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "mapAmsException", "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "TAG", "Ljava/lang/String;", "app_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ErrorMappingKt {
    private static final String TAG = "AmsErrorMapping";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToErrorCode$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", m24904f = "ErrorMapping.kt", m24905l = {12}, m24906m = "apiExceptionToErrorCode")
    public static final class C157231 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157231(Continuation<? super C157231> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ErrorMappingKt.apiExceptionToErrorCode(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ErrorMappingKt$apiExceptionToOptional$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsfacade.internal.ErrorMappingKt", m24904f = "ErrorMapping.kt", m24905l = {26}, m24906m = "apiExceptionToOptional")
    public static final class C157241<T> extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157241(Continuation<? super C157241> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ErrorMappingKt.apiExceptionToOptional(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object apiExceptionToErrorCode(InterfaceC21233l<? super Continuation<? super ErrorCode>, ? extends Object> interfaceC21233l, Continuation<? super ErrorCode> continuation) {
        C157231 c157231;
        if (continuation instanceof C157231) {
            c157231 = (C157231) continuation;
            int i10 = c157231.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157231.label = i10 - Integer.MIN_VALUE;
            } else {
                c157231 = new C157231(continuation);
            }
        } else {
            c157231 = new C157231(continuation);
        }
        Object objInvoke = c157231.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157231.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objInvoke);
                c157231.label = 1;
                objInvoke = interfaceC21233l.invoke(c157231);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objInvoke);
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
    public static final <T> Object apiExceptionToOptional(InterfaceC21233l<? super Continuation<? super T>, ? extends Object> interfaceC21233l, Continuation<? super T> continuation) {
        C157241 c157241;
        if (continuation instanceof C157241) {
            c157241 = (C157241) continuation;
            int i10 = c157241.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157241.label = i10 - Integer.MIN_VALUE;
            } else {
                c157241 = new C157241(continuation);
            }
        } else {
            c157241 = new C157241(continuation);
        }
        Object obj = c157241.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157241.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            c157241.label = 1;
            Object objInvoke = interfaceC21233l.invoke(c157241);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final ErrorCode mapAmsException(AMSException e10) {
        Error error;
        C19981l.m26525g(e10, "e");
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
