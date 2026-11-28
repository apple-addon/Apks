package com.apple.android.music.library.fragments;

import com.apple.android.music.playback.BR;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p057cb.C3193w;
import p506z0.InterfaceC6988n;
import p506z0.P0;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3628k implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f44020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LibraryDetailsPageFragment f44021b;

    public C3628k(BlurTarget blurTarget, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f44020a = blurTarget;
        this.f44021b = libraryDetailsPageFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            P0 p0B = Rb.n.f17006a.b(this.f44020a);
            LibraryDetailsPageFragment libraryDetailsPageFragment = this.f44021b;
            p506z0.F.a(p0B, H0.i.c(-1397351306, true, new C3193w(libraryDetailsPageFragment, 1), interfaceC6988n2), interfaceC6988n2, 56);
            C3625h c3625h = C3625h.f44011a;
            interfaceC6988n2.P(549360656);
            boolean zC = interfaceC6988n2.C(libraryDetailsPageFragment);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new Gj.l(libraryDetailsPageFragment, 6);
                interfaceC6988n2.t(objA);
            }
            p308oi.l<? super Integer, Unit> lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(549366279);
            boolean zC2 = interfaceC6988n2.C(libraryDetailsPageFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new U5.V(libraryDetailsPageFragment, 6);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            c3625h.b(lVar, (p308oi.l) objA2, interfaceC6988n2, BR.showDescription);
        }
        return Unit.f62964a;
    }
}
