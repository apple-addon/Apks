package com.apple.android.music.social.fragments.onboarding;

import androidx.lifecycle.MutableLiveData;
import bi.C10060L;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24154n4;
import p984z0.C25554U0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15203r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f51612a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f51613b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f51614c;

    public /* synthetic */ C15203r(Object obj, int i10, Object obj2) {
        this.f51612a = i10;
        this.f51613b = obj;
        this.f51614c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        LinkedHashSet linkedHashSetM14339v;
        switch (this.f51612a) {
            case 0:
                String id2 = (String) obj;
                C19981l.m26525g(id2, "id");
                MutableLiveData<Set<String>> selectedPlaylistIds = ((SharePlaylistStepFragment) this.f51613b).m19154i1().getSelectedPlaylistIds();
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f51614c;
                if (((Set) interfaceC25623t0.getValue()).contains(id2)) {
                    Set set = (Set) interfaceC25623t0.getValue();
                    C19981l.m26524f(set, "SheetContent$lambda$3(...)");
                    linkedHashSetM14339v = C10060L.m14335r(set, id2);
                } else {
                    Set set2 = (Set) interfaceC25623t0.getValue();
                    C19981l.m26524f(set2, "SheetContent$lambda$3(...)");
                    linkedHashSetM14339v = C10060L.m14339v(set2, id2);
                }
                selectedPlaylistIds.setValue(linkedHashSetM14339v);
                return Unit.f64582a;
            case 1:
                if (!((C24154n4) this.f51613b).m30410d()) {
                    ((InterfaceC21222a) this.f51614c).invoke();
                }
                return Unit.f64582a;
            default:
                C25554U0 c25554u0 = (C25554U0) this.f51613b;
                Throwable th2 = (Throwable) this.f51614c;
                Throwable th3 = (Throwable) obj;
                synchronized (c25554u0.f87838d) {
                    if (th2 == null) {
                        th2 = null;
                    } else if (th3 != null) {
                        try {
                            if (th3 instanceof CancellationException) {
                                th3 = null;
                            }
                            if (th3 != null) {
                                C3408a.m5302g(th2, th3);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    c25554u0.f87840f = th2;
                    c25554u0.f87856v.setValue(C25554U0.d.ShutDown);
                }
                return Unit.f64582a;
        }
    }
}
