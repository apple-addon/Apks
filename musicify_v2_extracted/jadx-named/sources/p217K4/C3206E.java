package p217K4;

import android.media.VolumeProvider;
import p003A3.C0051f;
import p047C3.C0519d0;
import p196J4.C2702f3;
import p196J4.C2751n4;
import p278N4.C3820a;
import p278N4.C3823d;
import p923w3.AbstractC24294d;

/* JADX INFO: renamed from: K4.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3206E extends VolumeProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10648a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10649b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3206E(Object obj, int i10, int i11, int i12, String str, int i13) {
        super(i10, i11, i12, str);
        this.f10648a = i13;
        this.f10649b = obj;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(final int i10) {
        switch (this.f10648a) {
            case 0:
                C2702f3 c2702f3 = (C2702f3) ((AbstractC3207F) this.f10649b);
                final C2751n4 c2751n4 = c2702f3.f8671g;
                C0519d0.m974S(c2702f3.f8670f, new Runnable() { // from class: J4.e3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2751n4 c2751n5 = c2751n4;
                        if (c2751n5.mo4110h(26) || c2751n5.mo4110h(34)) {
                            int i11 = i10;
                            if (i11 == -100) {
                                if (c2751n5.mo4110h(34)) {
                                    c2751n5.mo4124o(1, true);
                                    return;
                                } else {
                                    c2751n5.mo4073D(true);
                                    return;
                                }
                            }
                            if (i11 == -1) {
                                if (c2751n5.mo4110h(34)) {
                                    c2751n5.mo4138z(1);
                                    return;
                                } else {
                                    c2751n5.mo4125p();
                                    return;
                                }
                            }
                            if (i11 == 1) {
                                if (c2751n5.mo4110h(34)) {
                                    c2751n5.mo4127q(1);
                                    return;
                                } else {
                                    c2751n5.mo4076G();
                                    return;
                                }
                            }
                            if (i11 == 100) {
                                if (c2751n5.mo4110h(34)) {
                                    c2751n5.mo4124o(1, false);
                                    return;
                                } else {
                                    c2751n5.mo4073D(false);
                                    return;
                                }
                            }
                            if (i11 != 101) {
                                C0051f.m134f(i11, "onAdjustVolume: Ignoring unknown direction: ");
                            } else if (c2751n5.mo4110h(34)) {
                                c2751n5.mo4124o(1, !c2751n5.m4528p0());
                            } else {
                                c2751n5.mo4073D(!c2751n5.m4528p0());
                            }
                        }
                    }
                });
                break;
            default:
                final C3823d c3823d = (C3823d) ((AbstractC24294d) this.f10649b);
                C3820a c3820a = c3823d.f12913f.f12903c;
                c3820a.f12871a.post(new Runnable() { // from class: N4.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3832m.g gVar = c3823d.f12913f.f12903c.f12874d;
                        if (gVar != null) {
                            gVar.m5908k(i10);
                        }
                    }
                });
                break;
        }
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(final int i10) {
        switch (this.f10648a) {
            case 0:
                C2702f3 c2702f3 = (C2702f3) ((AbstractC3207F) this.f10649b);
                final C2751n4 c2751n4 = c2702f3.f8671g;
                C0519d0.m974S(c2702f3.f8670f, new Runnable() { // from class: J4.d3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2751n4 c2751n5 = c2751n4;
                        if (c2751n5.mo4110h(25) || c2751n5.mo4110h(33)) {
                            boolean zMo4110h = c2751n5.mo4110h(33);
                            int i11 = i10;
                            if (zMo4110h) {
                                c2751n5.mo4087R(i11, 1);
                            } else {
                                c2751n5.mo4105e0(i11);
                            }
                        }
                    }
                });
                break;
            default:
                final C3823d c3823d = (C3823d) ((AbstractC24294d) this.f10649b);
                C3820a c3820a = c3823d.f12913f.f12903c;
                c3820a.f12871a.post(new Runnable() { // from class: N4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3832m.g gVar = c3823d.f12913f.f12903c.f12874d;
                        if (gVar != null) {
                            gVar.m5907j(i10);
                        }
                    }
                });
                break;
        }
    }
}
