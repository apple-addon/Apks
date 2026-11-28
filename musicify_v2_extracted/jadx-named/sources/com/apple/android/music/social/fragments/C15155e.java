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
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$3$1", m24904f = "SocialEditProfileFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C15155e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f51474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f51475b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f51476c;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51477a;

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
            f51477a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15155e(Context context, Continuation continuation, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        super(2, continuation);
        this.f51474a = context;
        this.f51475b = interfaceC25623t0;
        this.f51476c = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C15155e(this.f51474a, continuation, this.f51475b, this.f51476c);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C15155e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C11590T0 c11590t0 = (C11590T0) this.f51475b.getValue();
        EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
        int i10 = enumC11592U0 == null ? -1 : a.f51477a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            this.f51476c.setValue(Boolean.TRUE);
        } else if (i10 == 2 || i10 == 3) {
            Toast.makeText(this.f51474a, R.string.userprofile_update_common_error_onboarding_title, 0).show();
        }
        return Unit.f64582a;
    }
}
