package com.apple.android.music.social.fragments.onboarding;

import Nj.C1699g;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Unit;
import p195j3.AbstractC5090j;
import p195j3.C5088h;
import p195j3.F;
import p195j3.G;
import p195j3.z;
import p202ja.Y;
import p242la.C5319a;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f50258d;

    public /* synthetic */ v(G g10, F f10, AbstractC5090j abstractC5090j, C5088h c5088h) {
        this.f50255a = 1;
        this.f50256b = g10;
        this.f50257c = f10;
        this.f50258d = c5088h;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f50258d;
        Object obj3 = this.f50256b;
        Object obj4 = this.f50257c;
        switch (this.f50255a) {
            case 0:
                U0 u9 = ((T0) obj).f40702a;
                int i10 = u9 == null ? -1 : w.a.f50264a[u9.ordinal()];
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj4;
                if (i10 != 1) {
                    InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) obj2;
                    if (i10 != 2) {
                        SharePlaylistStepFragment.g1(interfaceC7000t0, false);
                        interfaceC7000t1.setValue(Boolean.TRUE);
                    } else {
                        Boolean bool = Boolean.FALSE;
                        interfaceC7000t1.setValue(bool);
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        AppleMusicApplication appleMusicApplicationC = AppleMusicApplication.a.c();
                        Y.f60604a.getClass();
                        if (((Boolean) Y.j().d(Y.f60611h, bool)).booleanValue()) {
                            appleMusicApplicationC.l(MediaLibrary.g.AppLaunchPoll, null, null);
                        } else {
                            appleMusicApplicationC.l(MediaLibrary.g.InitialLoad, null, null);
                        }
                        SharePlaylistStepFragment.g1(interfaceC7000t0, true);
                        ((SharePlaylistStepFragment) obj3).i1().fetchProfileId();
                    }
                } else {
                    SharePlaylistStepFragment.g1(interfaceC7000t0, true);
                }
                return Unit.f62964a;
            case 1:
                G g10 = (G) obj3;
                F f10 = (F) obj4;
                if (Hj.a.g(g10.c0(), f10.f60011b) < 0) {
                    g10.h(f10.f60011b);
                }
                C1699g.c(g10, null, null, new z((C5088h) obj2, null), 3);
                return Unit.f62964a;
            default:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ((FloatingElementsViewModel) obj3).propagate((C5319a) obj4);
                ((C5328d) obj2).f63894c.invoke(Boolean.FALSE);
                return new p242la.G();
        }
    }

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, int i10) {
        this.f50255a = i10;
        this.f50256b = obj;
        this.f50257c = obj2;
        this.f50258d = obj3;
    }
}
