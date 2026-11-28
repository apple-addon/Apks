package com.apple.android.music.social.fragments;

import Nj.G;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$3$1", f = "SocialPrivacyConsentFragment.kt", l = {}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialPrivacyConsentFragment f50124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50125b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50126a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.NETWORK_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50126a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(SocialPrivacyConsentFragment socialPrivacyConsentFragment, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50124a = socialPrivacyConsentFragment;
        this.f50125b = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k(this.f50124a, this.f50125b, continuation);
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
        T0 t9 = (T0) this.f50125b.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50126a[u9.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            this.f50124a.dismissAllowingStateLoss();
        }
        return Unit.f62964a;
    }
}
