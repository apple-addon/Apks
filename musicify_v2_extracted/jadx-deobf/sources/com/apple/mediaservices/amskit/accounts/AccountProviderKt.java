package com.apple.mediaservices.amskit.accounts;

import ai.C8541r;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"adapt", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "keepAlive", "Lorg/bytedeco/javacpp/Pointer;", "(Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountProviderKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProviderKt$adapt$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.accounts.AccountProviderKt", m24904f = "AccountProvider.kt", m24905l = {86}, m24906m = "adapt")
    public static final class C157401 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C157401(Continuation<? super C157401> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountProviderKt.adapt(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object adapt(MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTask, Pointer pointer, Continuation<? super Expected<MediaAccount>> continuation) {
        C157401 c157401;
        if (continuation instanceof C157401) {
            c157401 = (C157401) continuation;
            int i10 = c157401.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c157401.label = i10 - Integer.MIN_VALUE;
            } else {
                c157401 = new C157401(continuation);
            }
        } else {
            c157401 = new C157401(continuation);
        }
        Object objAwaitNullable = c157401.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c157401.label;
        if (i11 == 0) {
            C8541r.m11034b(objAwaitNullable);
            c157401.label = 1;
            objAwaitNullable = mediaAccountAdaptorUptrTask.awaitNullable(pointer, c157401);
            if (objAwaitNullable == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objAwaitNullable);
        }
        Expected expected = (Expected) objAwaitNullable;
        if (expected.getException() == null) {
            MediaAccountAdaptorUptr mediaAccountAdaptorUptr = (MediaAccountAdaptorUptr) expected.getOrNull();
            return mediaAccountAdaptorUptr == null ? Expected.INSTANCE.success(null) : Expected.INSTANCE.success(new MediaAccount(mediaAccountAdaptorUptr.toShared()));
        }
        Expected.Companion companion = Expected.INSTANCE;
        AMSException exception = expected.getException();
        C19981l.m26522d(exception);
        return companion.failure(exception);
    }
}
