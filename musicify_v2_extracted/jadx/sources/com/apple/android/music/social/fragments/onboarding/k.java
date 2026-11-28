package com.apple.android.music.social.fragments.onboarding;

import E1.M;
import Nj.G;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.PrivacySetupStepFragment$SheetContent$2$1", f = "PrivacySetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrivacySetupStepFragment f50206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50209d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50210a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50210a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(PrivacySetupStepFragment privacySetupStepFragment, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
        super(2, continuation);
        this.f50206a = privacySetupStepFragment;
        this.f50207b = interfaceC7000t0;
        this.f50208c = interfaceC7000t1;
        this.f50209d = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.f50206a, this.f50207b, this.f50208c, this.f50209d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        T0 t9 = (T0) this.f50207b.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50210a[u9.ordinal()];
        if (i10 != -1) {
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50208c;
            if (i10 == 1) {
                PrivacySetupStepFragment.g1(interfaceC7000t0, true);
            } else if (i10 != 2) {
                PrivacySetupStepFragment.g1(interfaceC7000t0, false);
                this.f50209d.setValue(Boolean.TRUE);
            } else {
                PrivacySetupStepFragment.g1(interfaceC7000t0, false);
                PrivacySetupStepFragment privacySetupStepFragment = this.f50206a;
                M9.p.p(M.g(privacySetupStepFragment), R.id.social_onboarding_share_playlist, Yb.e.f1(privacySetupStepFragment), null, null, 12);
            }
        }
        return Unit.f62964a;
    }
}
