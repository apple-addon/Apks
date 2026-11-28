package com.apple.android.music.social.fragments.onboarding;

import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20156G;
import la.C20215a;
import la.C20227d;
import p169Hj.C2035a;
import p292Nj.C4101g;
import p705j3.AbstractC19283j;
import p705j3.C19268F;
import p705j3.C19281h;
import p705j3.C19299z;
import p705j3.InterfaceC19269G;
import p712ja.C19412Y;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15207v implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f51627b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f51628c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f51629d;

    public /* synthetic */ C15207v(InterfaceC19269G interfaceC19269G, C19268F c19268f, AbstractC19283j abstractC19283j, C19281h c19281h) {
        this.f51626a = 1;
        this.f51627b = interfaceC19269G;
        this.f51628c = c19268f;
        this.f51629d = c19281h;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f51629d;
        Object obj3 = this.f51627b;
        Object obj4 = this.f51628c;
        switch (this.f51626a) {
            case 0:
                EnumC11592U0 enumC11592U0 = ((C11590T0) obj).f41890a;
                int i10 = enumC11592U0 == null ? -1 : C15208w.a.f51635a[enumC11592U0.ordinal()];
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj4;
                if (i10 != 1) {
                    InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) obj2;
                    if (i10 != 2) {
                        SharePlaylistStepFragment.m19152g1(interfaceC25623t0, false);
                        interfaceC25623t1.setValue(Boolean.TRUE);
                    } else {
                        Boolean bool = Boolean.FALSE;
                        interfaceC25623t1.setValue(bool);
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        AppleMusicApplication appleMusicApplicationM15195c = AppleMusicApplication.C10541a.m15195c();
                        C19412Y.f62180a.getClass();
                        if (((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62187h, bool)).booleanValue()) {
                            appleMusicApplicationM15195c.m15192l(MediaLibrary.EnumC10502g.AppLaunchPoll, null, null);
                        } else {
                            appleMusicApplicationM15195c.m15192l(MediaLibrary.EnumC10502g.InitialLoad, null, null);
                        }
                        SharePlaylistStepFragment.m19152g1(interfaceC25623t0, true);
                        ((SharePlaylistStepFragment) obj3).m19154i1().fetchProfileId();
                    }
                } else {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t0, true);
                }
                return Unit.f64582a;
            case 1:
                InterfaceC19269G interfaceC19269G = (InterfaceC19269G) obj3;
                C19268F c19268f = (C19268F) obj4;
                if (C2035a.m3372g(interfaceC19269G.mo25619c0(), c19268f.f61581b) < 0) {
                    interfaceC19269G.mo25620h(c19268f.f61581b);
                }
                C4101g.m6221c(interfaceC19269G, null, null, new C19299z((C19281h) obj2, null), 3);
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ((FloatingElementsViewModel) obj3).propagate((C20215a) obj4);
                ((C20227d) obj2).f65528c.invoke(Boolean.FALSE);
                return new C20156G();
        }
    }

    public /* synthetic */ C15207v(Object obj, Object obj2, Object obj3, int i10) {
        this.f51626a = i10;
        this.f51627b = obj;
        this.f51628c = obj2;
        this.f51629d = obj3;
    }
}
