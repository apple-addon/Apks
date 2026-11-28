package com.apple.android.music.social.fragments.onboarding;

import E1.M;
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
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment$SheetContent$4$1", f = "ProfileSetupStepFragment.kt", l = {}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProfileSetupStepFragment f50232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f50233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50236e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50237a;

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
            try {
                iArr[U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.NETWORK_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50237a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ProfileSetupStepFragment profileSetupStepFragment, Context context, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
        super(2, continuation);
        this.f50232a = profileSetupStepFragment;
        this.f50233b = context;
        this.f50234c = interfaceC7000t0;
        this.f50235d = interfaceC7000t1;
        this.f50236e = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p(this.f50232a, this.f50233b, this.f50234c, this.f50235d, this.f50236e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        String str;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        InterfaceC7000t0 interfaceC7000t0 = this.f50234c;
        T0 t9 = (T0) interfaceC7000t0.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50237a[u9.ordinal()];
        if (i10 != -1) {
            InterfaceC7000t0<Boolean> interfaceC7000t1 = this.f50235d;
            if (i10 == 1) {
                ProfileSetupStepFragment.g1(interfaceC7000t1, true);
            } else if (i10 == 2) {
                ProfileSetupStepFragment.g1(interfaceC7000t1, false);
                ProfileSetupStepFragment profileSetupStepFragment = this.f50232a;
                M9.p.p(M.g(profileSetupStepFragment), R.id.social_onboarding_follow_friends, Yb.e.f1(profileSetupStepFragment), null, null, 12);
            } else if (i10 == 3 || i10 == 4) {
                ProfileSetupStepFragment.g1(interfaceC7000t1, false);
                T0 t10 = (T0) interfaceC7000t0.getValue();
                Object obj2 = t10 != null ? t10.f40704c : null;
                p079db.f fVar = obj2 instanceof p079db.f ? (p079db.f) obj2 : null;
                Toast.makeText(this.f50233b, fVar != null ? fVar.f56713a : R.string.userprofile_update_common_error_onboarding_title, 0).show();
                if (fVar != null && (str = fVar.f56714b) != null) {
                    this.f50236e.setValue(str);
                }
            } else {
                ProfileSetupStepFragment.g1(interfaceC7000t1, false);
            }
        }
        return Unit.f62964a;
    }
}
