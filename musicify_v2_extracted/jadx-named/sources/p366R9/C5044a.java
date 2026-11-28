package p366R9;

import ai.C8541r;
import android.util.Log;
import com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: R9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1", m24904f = "WhatsNewAndGDPRFragment.kt", m24905l = {C13449BR.downloaded}, m24906m = "invokeSuspend")
public final class C5044a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f17176a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ WhatsNewAndGDPRFragment f17177b;

    /* JADX INFO: renamed from: R9.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1$errorCode$1", m24904f = "WhatsNewAndGDPRFragment.kt", m24905l = {C13449BR.downloaded}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super ErrorCode>, Object> {

        /* JADX INFO: renamed from: a */
        public int f17178a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super ErrorCode> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f17178a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            AmsApi amsApi = AmsApiKt.getAmsApi();
            this.f17178a = 1;
            Object objAcceptPrivacy = amsApi.acceptPrivacy(this);
            return objAcceptPrivacy == enumC18475a ? enumC18475a : objAcceptPrivacy;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5044a(WhatsNewAndGDPRFragment whatsNewAndGDPRFragment, Continuation<? super C5044a> continuation) {
        super(2, continuation);
        this.f17177b = whatsNewAndGDPRFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5044a(this.f17177b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5044a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f17176a;
        WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = this.f17177b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(2, null);
                this.f17176a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            ErrorCode errorCode = (ErrorCode) obj;
            if (errorCode.getValue() == Error.Success) {
                whatsNewAndGDPRFragment.dismissAllowingStateLoss();
            } else {
                C4060K.m6151c(Log.e("WhatsNewAndGDPRFragment", "onPrivacyAccepted: acceptPrivacy failed -> " + errorCode + ", keeping dialog up"));
            }
            whatsNewAndGDPRFragment.f46933a = false;
            return Unit.f64582a;
        } catch (Throwable th2) {
            whatsNewAndGDPRFragment.f46933a = false;
            throw th2;
        }
    }
}
