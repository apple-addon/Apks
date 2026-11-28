package com.apple.android.music.library.fragments;

import com.apple.android.music.playback.C13449BR;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p149Gj.C1721l;
import p151H0.C1853i;
import p368Rb.C5068n;
import p424U5.C6637V;
import p581cb.C10275w;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12754k implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f45246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryDetailsPageFragment f45247b;

    public C12754k(BlurTarget blurTarget, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f45246a = blurTarget;
        this.f45247b = libraryDetailsPageFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25545P0 c25545p0Mo31680b = C5068n.f17222a.mo31680b(this.f45246a);
            LibraryDetailsPageFragment libraryDetailsPageFragment = this.f45247b;
            C25520F.m31681a(c25545p0Mo31680b, C1853i.m3073c(-1397351306, true, new C10275w(libraryDetailsPageFragment, 1), interfaceC25604n2), interfaceC25604n2, 56);
            C12751h c12751h = C12751h.f45237a;
            interfaceC25604n2.mo31810P(549360656);
            boolean zMo31797C = interfaceC25604n2.mo31797C(libraryDetailsPageFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C1721l(libraryDetailsPageFragment, 6);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l<? super Integer, Unit> interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(549366279);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(libraryDetailsPageFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6637V(libraryDetailsPageFragment, 6);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            c12751h.m16528b(interfaceC21233l, (InterfaceC21233l) objMo31795A2, interfaceC25604n2, C13449BR.showDescription);
        }
        return Unit.f64582a;
    }
}
