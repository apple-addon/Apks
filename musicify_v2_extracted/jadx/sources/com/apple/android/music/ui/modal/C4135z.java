package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2062f1;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p057cb.C3192v0;
import p446w0.C6456n;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4135z {
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:85:0x01af  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void a(String str, final String str2, final String str3, final boolean z10, boolean z11, final p308oi.a onDismissRequest, final p308oi.a onPositiveClick, p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        String str4;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        InterfaceC6988n.a.C0912a c0912a;
        Object objA;
        boolean z14;
        Object objA2;
        C6994q c6994q;
        final boolean z15;
        final String str5;
        final p308oi.a aVar2;
        p506z0.S0 s0A0;
        int i14;
        int i15;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onPositiveClick, "onPositiveClick");
        C6994q c6994qI = interfaceC6988n.i(-629729622);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            str4 = str;
        } else if ((i10 & 6) == 0) {
            str4 = str;
            i12 = (c6994qI.O(str4) ? 4 : 2) | i10;
        } else {
            str4 = str;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(str2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str3) ? 256 : 128;
        }
        int i17 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            i17 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i18 = i11 & 32;
        if (i18 == 0) {
            if ((196608 & i10) == 0) {
                z12 = z11;
                i17 |= c6994qI.c(z12) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((1572864 & i10) == 0) {
                if (c6994qI.C(onDismissRequest)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i17 |= i15;
            }
            if ((12582912 & i10) == 0) {
                if (c6994qI.C(onPositiveClick)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i17 |= i14;
            }
            i13 = i17 | 100663296;
            if ((38347923 & i13) == 38347922 || !c6994qI.j()) {
                if (i16 != 0) {
                    str4 = null;
                }
                if (i18 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c0912a = InterfaceC6988n.a.f86081a;
                c6994qI.P(2095705254);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new Y9.e(3);
                    c6994qI.t(objA);
                }
                p308oi.a aVar3 = (p308oi.a) objA;
                c6994qI.Y(false);
                Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                float f10 = 16;
                p003a0.g gVarA = p003a0.h.a(f10);
                O0.i iVarB = C1565w.b(Kf.f.f(C2062f1.e(O0.i.a.f14365a, 0.8f), p003a0.h.a(f10)), C2558y.f23310h, p003a0.h.a(f10));
                S1.H h3 = new S1.H(true, true, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35819d);
                c6994qI.P(2095722542);
                if ((3670016 & i13) == 1048576) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objA2 = c6994qI.A();
                if (z14 || objA2 == c0912a) {
                    objA2 = new C3192v0(1, onDismissRequest);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C6456n.a((p308oi.a) objA2, H0.i.c(-567731870, true, new C4123t(onPositiveClick, str3, context, z13), c6994qI), iVarB, H0.i.c(-2070830176, true, new C4129w(z10, aVar3, onDismissRequest, context), c6994qI), H0.i.c(721038814, true, new C4131x(str4, 0), c6994qI), H0.i.c(-30510339, true, new C4133y(str2), c6994qI), gVarA, 0L, 0L, 0L, 0L, 0.0f, h3, c6994q, 1772592, 0, 7952);
                String str6 = str4;
                z15 = z13;
                str5 = str6;
                aVar2 = aVar3;
            } else {
                c6994qI.I();
                aVar2 = aVar;
                c6994q = c6994qI;
                str5 = str4;
                z15 = z12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.q
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a aVar4 = aVar2;
                        C4135z.a(str5, str2, str3, z10, z15, onDismissRequest, onPositiveClick, aVar4, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i17 |= 196608;
        z12 = z11;
        if ((1572864 & i10) == 0) {
            if (c6994qI.C(onDismissRequest)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i17 |= i15;
        }
        if ((12582912 & i10) == 0) {
            if (c6994qI.C(onPositiveClick)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i17 |= i14;
        }
        i13 = i17 | 100663296;
        if ((38347923 & i13) == 38347922) {
            if (i16 != 0) {
                str4 = null;
            }
            if (i18 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(2095705254);
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = new Y9.e(3);
                c6994qI.t(objA);
            }
            p308oi.a aVar4 = (p308oi.a) objA;
            c6994qI.Y(false);
            Context context2 = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            float f11 = 16;
            p003a0.g gVarA2 = p003a0.h.a(f11);
            O0.i iVarB2 = C1565w.b(Kf.f.f(C2062f1.e(O0.i.a.f14365a, 0.8f), p003a0.h.a(f11)), C2558y.f23310h, p003a0.h.a(f11));
            S1.H h10 = new S1.H(true, true, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35819d);
            c6994qI.P(2095722542);
            if ((3670016 & i13) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                objA2 = new C3192v0(1, onDismissRequest);
                c6994qI.t(objA2);
            } else {
                objA2 = new C3192v0(1, onDismissRequest);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6456n.a((p308oi.a) objA2, H0.i.c(-567731870, true, new C4123t(onPositiveClick, str3, context2, z13), c6994qI), iVarB2, H0.i.c(-2070830176, true, new C4129w(z10, aVar4, onDismissRequest, context2), c6994qI), H0.i.c(721038814, true, new C4131x(str4, 0), c6994qI), H0.i.c(-30510339, true, new C4133y(str2), c6994qI), gVarA2, 0L, 0L, 0L, 0L, 0.0f, h10, c6994q, 1772592, 0, 7952);
            String str7 = str4;
            z15 = z13;
            str5 = str7;
            aVar2 = aVar4;
        } else {
            if (i16 != 0) {
                str4 = null;
            }
            if (i18 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(2095705254);
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = new Y9.e(3);
                c6994qI.t(objA);
            }
            p308oi.a aVar5 = (p308oi.a) objA;
            c6994qI.Y(false);
            Context context3 = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            float f12 = 16;
            p003a0.g gVarA3 = p003a0.h.a(f12);
            O0.i iVarB3 = C1565w.b(Kf.f.f(C2062f1.e(O0.i.a.f14365a, 0.8f), p003a0.h.a(f12)), C2558y.f23310h, p003a0.h.a(f12));
            S1.H h11 = new S1.H(true, true, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35819d);
            c6994qI.P(2095722542);
            if ((3670016 & i13) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            objA2 = c6994qI.A();
            if (z14) {
                objA2 = new C3192v0(1, onDismissRequest);
                c6994qI.t(objA2);
            } else {
                objA2 = new C3192v0(1, onDismissRequest);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6456n.a((p308oi.a) objA2, H0.i.c(-567731870, true, new C4123t(onPositiveClick, str3, context3, z13), c6994qI), iVarB3, H0.i.c(-2070830176, true, new C4129w(z10, aVar5, onDismissRequest, context3), c6994qI), H0.i.c(721038814, true, new C4131x(str4, 0), c6994qI), H0.i.c(-30510339, true, new C4133y(str2), c6994qI), gVarA3, 0L, 0L, 0L, 0L, 0.0f, h11, c6994q, 1772592, 0, 7952);
            String str8 = str4;
            z15 = z13;
            str5 = str8;
            aVar2 = aVar5;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.q
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a aVar6 = aVar2;
                    C4135z.a(str5, str2, str3, z10, z15, onDismissRequest, onPositiveClick, aVar6, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
