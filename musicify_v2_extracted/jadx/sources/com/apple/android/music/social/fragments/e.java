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
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$3$1", f = "SocialEditProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f50103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50105c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50106a;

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
            f50106a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, Continuation continuation, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        super(2, continuation);
        this.f50103a = context;
        this.f50104b = interfaceC7000t0;
        this.f50105c = interfaceC7000t1;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e(this.f50103a, continuation, this.f50104b, this.f50105c);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        T0 t9 = (T0) this.f50104b.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50106a[u9.ordinal()];
        if (i10 == 1) {
            this.f50105c.setValue(Boolean.TRUE);
        } else if (i10 == 2 || i10 == 3) {
            Toast.makeText(this.f50103a, R.string.userprofile_update_common_error_onboarding_title, 0).show();
        }
        return Unit.f62964a;
    }
}
