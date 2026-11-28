package com.apple.android.music.social.fragments.onboarding;

import Nj.G;
import android.content.Context;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.H;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment$SheetContent$3$1", f = "FollowFriendsStepFragment.kt", l = {}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f50187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50191e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50192a;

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
            f50192a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
        super(2, continuation);
        this.f50187a = context;
        this.f50188b = aVar;
        this.f50189c = interfaceC7000t0;
        this.f50190d = interfaceC7000t1;
        this.f50191e = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f50187a, this.f50188b, this.f50189c, this.f50190d, this.f50191e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        T0 t9 = (T0) this.f50189c.getValue();
        U0 u9 = t9 != null ? t9.f40702a : null;
        int i10 = u9 == null ? -1 : a.f50192a[u9.ordinal()];
        if (i10 != -1) {
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f50190d;
            if (i10 == 1) {
                FollowFriendsStepFragment.g1(interfaceC7000t0, true);
            } else if (i10 != 2) {
                FollowFriendsStepFragment.g1(interfaceC7000t0, false);
                this.f50191e.setValue(Boolean.TRUE);
            } else {
                FollowFriendsStepFragment.g1(interfaceC7000t0, false);
                com.apple.android.music.metrics.b.t(this.f50187a, ClickEvent.ClickTargetType.GridItemButton, ClickEvent.ClickActionType.NAVIGATE, "socialOnboardingFollowFriends", null, null, H.r(new Pair("action", "Continue")));
                this.f50188b.invoke();
            }
        }
        return Unit.f62964a;
    }
}
