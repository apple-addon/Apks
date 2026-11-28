package R9;

import Nj.C1699g;
import Nj.G;
import Nj.K;
import Nj.Y;
import Xj.b;
import Xj.c;
import android.util.Log;
import com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import com.apple.mediaservices.amsfacade.Error;
import com.apple.mediaservices.amsfacade.ErrorCode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1", f = "WhatsNewAndGDPRFragment.kt", l = {BR.downloaded}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WhatsNewAndGDPRFragment f16961b;

    /* JADX INFO: renamed from: R9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$onPrivacyAccepted$1$errorCode$1", f = "WhatsNewAndGDPRFragment.kt", l = {BR.downloaded}, m = "invokeSuspend")
    public static final class C0186a extends i implements p<G, Continuation<? super ErrorCode>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16962a;

        public C0186a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0186a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super ErrorCode> continuation) {
            return ((C0186a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f16962a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            AmsApi amsApi = AmsApiKt.getAmsApi();
            this.f16962a = 1;
            Object objAcceptPrivacy = amsApi.acceptPrivacy(this);
            return objAcceptPrivacy == aVar ? aVar : objAcceptPrivacy;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(WhatsNewAndGDPRFragment whatsNewAndGDPRFragment, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f16961b = whatsNewAndGDPRFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f16961b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16960a;
        WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = this.f16961b;
        try {
            if (i10 == 0) {
                r.b(obj);
                c cVar = Y.f13596a;
                b bVar = b.f26480b;
                C0186a c0186a = new C0186a(2, null);
                this.f16960a = 1;
                obj = C1699g.f(bVar, c0186a, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            ErrorCode errorCode = (ErrorCode) obj;
            if (errorCode.getValue() == Error.Success) {
                whatsNewAndGDPRFragment.dismissAllowingStateLoss();
            } else {
                K.c(Log.e("WhatsNewAndGDPRFragment", "onPrivacyAccepted: acceptPrivacy failed -> " + errorCode + ", keeping dialog up"));
            }
            whatsNewAndGDPRFragment.f45683a = false;
            return Unit.f62964a;
        } catch (Throwable th2) {
            whatsNewAndGDPRFragment.f45683a = false;
            throw th2;
        }
    }
}
