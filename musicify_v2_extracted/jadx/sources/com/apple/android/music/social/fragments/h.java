package com.apple.android.music.social.fragments;

import Nj.G;
import android.content.Context;
import android.widget.Toast;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment$SheetContent$1$1", f = "SocialEditProfileOptionsFragment.kt", l = {}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SocialEditProfileOptionsFragment f50116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f50117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50118c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50119a;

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
            f50119a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SocialEditProfileOptionsFragment socialEditProfileOptionsFragment, Context context, InterfaceC7000t0 interfaceC7000t0, Continuation continuation) {
        super(2, continuation);
        this.f50116a = socialEditProfileOptionsFragment;
        this.f50117b = context;
        this.f50118c = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.f50116a, this.f50117b, this.f50118c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        float f10 = SocialEditProfileOptionsFragment.f50041g;
        T0 t9 = (T0) this.f50118c.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50119a[u9.ordinal()];
        if (i10 == 1) {
            this.f50116a.dismissAllowingStateLoss();
        } else if (i10 == 2 || i10 == 3) {
            Toast.makeText(this.f50117b, R.string.userprofile_update_common_error_onboarding_title, 0).show();
        }
        return Unit.f62964a;
    }
}
