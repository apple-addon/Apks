package com.apple.android.music.common.fragment;

import J4.C1483x;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.lifecycle.C2926y;
import androidx.lifecycle.K;
import androidx.lifecycle.k0;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/C;", "value", "", "onChanged", "(Landroidx/lifecycle/C;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicContentFragment$initializePlayerUI$1 implements K<C> {
    final /* synthetic */ C1483x $browser;
    final /* synthetic */ MusicContentFragment this$0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$onChanged$1", f = "MusicContentFragment.kt", l = {1924}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f41478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C f41479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MusicContentFragment f41480d;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0500a implements p308oi.a<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MusicContentFragment f41481a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ G f41482b;

            public C0500a(MusicContentFragment musicContentFragment, G g10) {
                this.f41481a = musicContentFragment;
                this.f41482b = g10;
            }

            @Override // p308oi.a
            public final Unit invoke() {
                PlayerMainFragment playerMainFragmentQ1 = this.f41481a.q1();
                if (playerMainFragmentQ1 != null) {
                    playerMainFragmentQ1.r1();
                } else {
                    new IllegalStateException();
                    Unit unit = Unit.f62964a;
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C c10, MusicContentFragment musicContentFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41479c = c10;
            this.f41480d = musicContentFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41479c, this.f41480d, continuation);
            aVar.f41478b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        /* JADX WARN: Code duplicated, block: B:23:0x0073 A[RETURN] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            C0500a c0500a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41477a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                G g10 = (G) this.f41478b;
                AbstractC2922u lifecycle = this.f41479c.getLifecycle();
                AbstractC2922u.b bVar = AbstractC2922u.b.CREATED;
                Xj.c cVar = Y.f13596a;
                Oj.e eVarZ0 = Uj.q.f22955a.z0();
                boolean zO0 = eVarZ0.o0(getContext());
                MusicContentFragment musicContentFragment = this.f41480d;
                if (zO0) {
                    c0500a = new C0500a(musicContentFragment, g10);
                    this.f41477a = 1;
                    if (k0.a(lifecycle, bVar, zO0, eVarZ0, c0500a, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (lifecycle.b() == AbstractC2922u.b.DESTROYED) {
                        throw new C2926y(null);
                    }
                    if (lifecycle.b().compareTo(bVar) >= 0) {
                        PlayerMainFragment playerMainFragmentQ1 = musicContentFragment.q1();
                        if (playerMainFragmentQ1 != null) {
                            playerMainFragmentQ1.r1();
                        } else {
                            new IllegalStateException();
                            Unit unit = Unit.f62964a;
                        }
                        Unit unit2 = Unit.f62964a;
                    } else {
                        c0500a = new C0500a(musicContentFragment, g10);
                        this.f41477a = 1;
                        if (k0.a(lifecycle, bVar, zO0, eVarZ0, c0500a, this) == aVar) {
                            return aVar;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public MusicContentFragment$initializePlayerUI$1(MusicContentFragment musicContentFragment, C1483x c1483x) {
        this.this$0 = musicContentFragment;
        this.$browser = c1483x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$0(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.r1().getLiveNavTabsHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.r1().getLiveNavBarHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$1(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.r1().getLiveMiniPlayerHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.r1().getLiveNavBarHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
        if (bottomSheetBehavior != null) {
            kotlin.jvm.internal.l.d(num);
            bottomSheetBehavior.L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$2(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.r1().getLiveMiniPlayerHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.r1().getLiveNavTabsHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f41444c;
        if (bottomSheetBehavior != null) {
            kotlin.jvm.internal.l.d(num);
            bottomSheetBehavior.L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f62964a;
    }

    @Override // androidx.lifecycle.K
    public void onChanged(C value) {
        int i10 = 4;
        kotlin.jvm.internal.l.g(value, "value");
        C1699g.c(E.a.g(value), null, null, new a(value, this.this$0, null), 3);
        this.this$0.r1().getLiveMiniPlayerHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new R4.i(this.this$0, 6)));
        this.this$0.r1().getLiveNavTabsHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new L0.g(this.this$0, i10)));
        this.this$0.r1().getLiveNavBarHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new R4.j(this.this$0, i10)));
        MusicContentFragment.j1(this.this$0, A.b.g() && this.$browser.c() != null);
    }
}
