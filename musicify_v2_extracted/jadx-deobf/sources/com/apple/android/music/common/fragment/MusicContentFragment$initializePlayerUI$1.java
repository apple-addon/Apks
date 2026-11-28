package com.apple.android.music.common.fragment;

import ai.C8541r;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9177k0;
import androidx.lifecycle.C9191y;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p087E.C0911a;
import p196J4.C2806x;
import p234L0.C3414g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p361R4.C5012i;
import p361R4.C5013j;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"com/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/C;", "value", "", "onChanged", "(Landroidx/lifecycle/C;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MusicContentFragment$initializePlayerUI$1 implements InterfaceC9141K<InterfaceC9131C> {
    final /* synthetic */ C2806x $browser;
    final /* synthetic */ MusicContentFragment this$0;

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$onChanged$1", m24904f = "MusicContentFragment.kt", m24905l = {1924}, m24906m = "invokeSuspend")
    public static final class C11860a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42670a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f42671b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC9131C f42672c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MusicContentFragment f42673d;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC21222a<Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MusicContentFragment f42674a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4052G f42675b;

            public a(MusicContentFragment musicContentFragment, InterfaceC4052G interfaceC4052G) {
                this.f42674a = musicContentFragment;
                this.f42675b = interfaceC4052G;
            }

            @Override // p803oi.InterfaceC21222a
            public final Unit invoke() {
                PlayerMainFragment playerMainFragmentM16029q1 = this.f42674a.m16029q1();
                if (playerMainFragmentM16029q1 != null) {
                    playerMainFragmentM16029q1.m17400r1();
                } else {
                    new IllegalStateException();
                    Unit unit = Unit.f64582a;
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11860a(InterfaceC9131C interfaceC9131C, MusicContentFragment musicContentFragment, Continuation<? super C11860a> continuation) {
            super(2, continuation);
            this.f42672c = interfaceC9131C;
            this.f42673d = musicContentFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11860a c11860a = new C11860a(this.f42672c, this.f42673d, continuation);
            c11860a.f42671b = obj;
            return c11860a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11860a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        /* JADX WARN: Code duplicated, block: B:23:0x0073 A[RETURN] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            a aVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42670a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f42671b;
                AbstractC9187u lifecycle = this.f42672c.getLifecycle();
                AbstractC9187u.b bVar = AbstractC9187u.b.CREATED;
                C7858c c7858c = C4087Y.f13770a;
                AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
                boolean zMo6126o0 = abstractC4538eMo6852z0.mo6126o0(getContext());
                MusicContentFragment musicContentFragment = this.f42673d;
                if (zMo6126o0) {
                    aVar = new a(musicContentFragment, interfaceC4052G);
                    this.f42670a = 1;
                    if (C9177k0.m12817a(lifecycle, bVar, zMo6126o0, abstractC4538eMo6852z0, aVar, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (lifecycle.mo12770b() == AbstractC9187u.b.DESTROYED) {
                        throw new C9191y(null);
                    }
                    if (lifecycle.mo12770b().compareTo(bVar) >= 0) {
                        PlayerMainFragment playerMainFragmentM16029q1 = musicContentFragment.m16029q1();
                        if (playerMainFragmentM16029q1 != null) {
                            playerMainFragmentM16029q1.m17400r1();
                        } else {
                            new IllegalStateException();
                            Unit unit = Unit.f64582a;
                        }
                        Unit unit2 = Unit.f64582a;
                    } else {
                        aVar = new a(musicContentFragment, interfaceC4052G);
                        this.f42670a = 1;
                        if (C9177k0.m12817a(lifecycle, bVar, zMo6126o0, abstractC4538eMo6852z0, aVar, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public MusicContentFragment$initializePlayerUI$1(MusicContentFragment musicContentFragment, C2806x c2806x) {
        this.this$0 = musicContentFragment;
        this.$browser = c2806x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$0(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.m16030r1().getLiveNavTabsHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.m16030r1().getLiveNavBarHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m22238L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$1(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.m16030r1().getLiveMiniPlayerHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.m16030r1().getLiveNavBarHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
        if (bottomSheetBehavior != null) {
            C19981l.m26522d(num);
            bottomSheetBehavior.m22238L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onChanged$lambda$2(MusicContentFragment musicContentFragment, Integer num) {
        Integer value = musicContentFragment.m16030r1().getLiveMiniPlayerHeight().getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        Integer value2 = musicContentFragment.m16030r1().getLiveNavTabsHeight().getValue();
        int iIntValue2 = value2 != null ? value2.intValue() : 0;
        BottomSheetBehavior<View> bottomSheetBehavior = musicContentFragment.f42636c;
        if (bottomSheetBehavior != null) {
            C19981l.m26522d(num);
            bottomSheetBehavior.m22238L(num.intValue() + iIntValue + iIntValue2, false);
        }
        return Unit.f64582a;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public void onChanged(InterfaceC9131C value) {
        int i10 = 4;
        C19981l.m26525g(value, "value");
        C4101g.m6221c(C0911a.m1575g(value), null, null, new C11860a(value, this.this$0, null), 3);
        this.this$0.m16030r1().getLiveMiniPlayerHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new C5012i(this.this$0, 6)));
        this.this$0.m16030r1().getLiveNavTabsHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new C3414g(this.this$0, i10)));
        this.this$0.m16030r1().getLiveNavBarHeight().observe(value, new MusicContentFragment$sam$androidx_lifecycle_Observer$0(new C5013j(this.this$0, i10)));
        MusicContentFragment.m16016j1(this.this$0, C0001b.m7g() && this.$browser.mo4100c() != null);
    }
}
