package K4;

import C3.d0;
import J4.C1398f3;
import J4.n4;
import android.media.VolumeProvider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends VolumeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10527b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(Object obj, int i10, int i11, int i12, String str, int i13) {
        super(i10, i11, i12, str);
        this.f10526a = i13;
        this.f10527b = obj;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(final int i10) {
        switch (this.f10526a) {
            case 0:
                C1398f3 c1398f3 = (C1398f3) ((F) this.f10527b);
                final n4 n4Var = c1398f3.f8573g;
                d0.S(c1398f3.f8572f, new Runnable() { // from class: J4.e3
                    @Override // java.lang.Runnable
                    public final void run() {
                        n4 n4Var2 = n4Var;
                        if (n4Var2.h(26) || n4Var2.h(34)) {
                            int i11 = i10;
                            if (i11 == -100) {
                                if (n4Var2.h(34)) {
                                    n4Var2.o(1, true);
                                    return;
                                } else {
                                    n4Var2.D(true);
                                    return;
                                }
                            }
                            if (i11 == -1) {
                                if (n4Var2.h(34)) {
                                    n4Var2.z(1);
                                    return;
                                } else {
                                    n4Var2.p();
                                    return;
                                }
                            }
                            if (i11 == 1) {
                                if (n4Var2.h(34)) {
                                    n4Var2.q(1);
                                    return;
                                } else {
                                    n4Var2.G();
                                    return;
                                }
                            }
                            if (i11 == 100) {
                                if (n4Var2.h(34)) {
                                    n4Var2.o(1, false);
                                    return;
                                } else {
                                    n4Var2.D(false);
                                    return;
                                }
                            }
                            if (i11 != 101) {
                                A3.f.f(i11, "onAdjustVolume: Ignoring unknown direction: ");
                            } else if (n4Var2.h(34)) {
                                n4Var2.o(1, !n4Var2.p0());
                            } else {
                                n4Var2.D(!n4Var2.p0());
                            }
                        }
                    }
                });
                break;
            default:
                final N4.d dVar = (N4.d) ((p449w3.d) this.f10527b);
                N4.a aVar = dVar.f12757f.f12747c;
                aVar.f12717a.post(new Runnable() { // from class: N4.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.g gVar = dVar.f12757f.f12747c.f12720d;
                        if (gVar != null) {
                            gVar.k(i10);
                        }
                    }
                });
                break;
        }
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(final int i10) {
        switch (this.f10526a) {
            case 0:
                C1398f3 c1398f3 = (C1398f3) ((F) this.f10527b);
                final n4 n4Var = c1398f3.f8573g;
                d0.S(c1398f3.f8572f, new Runnable() { // from class: J4.d3
                    @Override // java.lang.Runnable
                    public final void run() {
                        n4 n4Var2 = n4Var;
                        if (n4Var2.h(25) || n4Var2.h(33)) {
                            boolean zH = n4Var2.h(33);
                            int i11 = i10;
                            if (zH) {
                                n4Var2.R(i11, 1);
                            } else {
                                n4Var2.e0(i11);
                            }
                        }
                    }
                });
                break;
            default:
                final N4.d dVar = (N4.d) ((p449w3.d) this.f10527b);
                N4.a aVar = dVar.f12757f.f12747c;
                aVar.f12717a.post(new Runnable() { // from class: N4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.g gVar = dVar.f12757f.f12747c.f12720d;
                        if (gVar != null) {
                            gVar.j(i10);
                        }
                    }
                });
                break;
        }
    }
}
