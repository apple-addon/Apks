package com.apple.android.music.social.fragments;

import ai.C8541r;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$3$1", m24904f = "SocialPrivacyConsentFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15161k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialPrivacyConsentFragment f51495a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51496b;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51497a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51497a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15161k(SocialPrivacyConsentFragment socialPrivacyConsentFragment, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51495a = socialPrivacyConsentFragment;
        this.f51496b = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15161k(this.f51495a, this.f51496b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15161k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C11590T0 c11590t0 = (C11590T0) this.f51496b.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51497a[enumC11592U0.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            this.f51495a.dismissAllowingStateLoss();
        }
        return Unit.f64582a;
    }
}
