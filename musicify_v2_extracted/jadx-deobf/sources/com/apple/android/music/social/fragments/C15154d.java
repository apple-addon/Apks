package com.apple.android.music.social.fragments;

import ai.C8541r;
import android.content.Context;
import android.widget.Toast;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p602db.C18080f;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$2$1", m24904f = "SocialEditProfileFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15154d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SocialEditProfileFragment f51470a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f51471b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f51472c;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51473a;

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
            f51473a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15154d(SocialEditProfileFragment socialEditProfileFragment, Context context, InterfaceC25623t0 interfaceC25623t0, Continuation continuation) {
        super(2, continuation);
        this.f51470a = socialEditProfileFragment;
        this.f51471b = context;
        this.f51472c = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15154d(this.f51470a, this.f51471b, this.f51472c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15154d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25623t0 interfaceC25623t0 = this.f51472c;
        C11590T0 c11590t0 = (C11590T0) interfaceC25623t0.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51473a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            this.f51470a.dismissAllowingStateLoss();
        } else if (i10 == 2 || i10 == 3) {
            C11590T0 c11590t1 = (C11590T0) interfaceC25623t0.getValue();
            Object obj2 = c11590t1 != null ? c11590t1.f41892c : null;
            C18080f c18080f = obj2 instanceof C18080f ? (C18080f) obj2 : null;
            Toast.makeText(this.f51471b, c18080f != null ? c18080f.f58219a : R.string.userprofile_update_common_error_onboarding_title, 0).show();
        }
        return Unit.f64582a;
    }
}
