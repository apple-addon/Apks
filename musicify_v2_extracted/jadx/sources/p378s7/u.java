package p378s7;

import K.C1552p;
import Kf.f;
import O0.i;
import O1.q;
import S.C2062f1;
import Sb.C2175d1;
import Sb.C2181e0;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p003a0.h;
import p020ai.n;
import p036bc.g;
import p268mh.C5511h;
import p268mh.C5525w;
import p268mh.x;
import p268mh.z;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75439a;

        static {
            int[] iArr = new int[EnumC3347a.values().length];
            try {
                iArr[EnumC3347a.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3347a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3347a.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3347a.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3347a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f75439a = iArr;
        }
    }

    public static final void a(i iVar, final i iVar2, final C5525w c5525w, final C3348b actionButtonState, final C6283b colors, final p308oi.a onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final i iVar3;
        l.g(actionButtonState, "actionButtonState");
        l.g(colors, "colors");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(4694022);
        int i12 = i10 | 6;
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(c5525w) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(actionButtonState) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.O(colors) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.C(onClick) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i12) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            iVar3 = iVar;
        } else {
            i.a aVar = i.a.f14365a;
            int i13 = a.f75439a[actionButtonState.f39611a.ordinal()];
            if (i13 == 1) {
                i11 = R.drawable.ic_navbar_platter_add;
            } else if (i13 == 2) {
                i11 = R.drawable.ic_navbar_platter_download;
            } else if (i13 == 3) {
                i11 = R.drawable.ic_navbar_platter_downloaded;
            } else {
                if (i13 != 4 && i13 != 5) {
                    throw new n();
                }
                i11 = R.drawable.ic_actionitem_active_download_progress;
            }
            int i14 = i12;
            c6994q = c6994qI;
            iVar3 = aVar;
            C2181e0.a(e(aVar, colors, c5525w), null, v.f75440a, actionButtonState.f39613c, onClick, colors.f75348a, colors.f75350c, C6283b.f75346g, colors.f75351d, null, H0.i.c(-368278893, true, new r(actionButtonState, iVar2, colors, i11), c6994qI), c6994q, (57344 & (i14 >> 3)) | BR.showDescription, 514);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: s7.p
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C5525w c5525w2 = c5525w;
                    C6283b c6283b = colors;
                    a aVar2 = onClick;
                    u.a(iVar3, iVar2, c5525w2, actionButtonState, c6283b, aVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, long j10, X x10, float f10, float f11, float f12, final String str, final long j11, final String text, final p308oi.a onClick, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        long j12;
        float f13;
        float f14;
        int i14;
        float f15;
        X x11;
        C6994q c6994q;
        final float f16;
        final long j13;
        final X x12;
        final float f17;
        final float f18;
        l.g(text, "text");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1394546956);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i12 | 48;
        if ((i10 & BR.showDescription) == 0) {
            i15 = i12 | BR.hideTitle;
        }
        int i16 = 224256 | i15;
        if ((1572864 & i10) == 0) {
            i16 |= c6994qI.O(str) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i16 |= c6994qI.f(j11) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i16 |= c6994qI.e(R.drawable.button_icon_play_knockout) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i16 |= c6994qI.O(text) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.C(onClick) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((306783379 & i16) == 306783378 && (i13 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            j13 = j10;
            x12 = x10;
            f17 = f10;
            f18 = f11;
            f16 = f12;
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                j12 = C2558y.f23304b;
                X xD = ((g) c6994qI.y(Rb.n.f17010e)).f35714r.d(c6994qI);
                f13 = v.f75442c;
                float f19 = v.f75443d;
                f14 = v.f75441b;
                i14 = i16 & (-897);
                f15 = f19;
                x11 = xD;
            } else {
                c6994qI.I();
                j12 = j10;
                x11 = x10;
                f13 = f10;
                f14 = f12;
                i14 = i16 & (-897);
                f15 = f11;
            }
            c6994qI.Z();
            long j14 = j12;
            float f20 = f13;
            float f21 = f15;
            X x13 = x11;
            Ub.u.a(iVar, j11, h.a(f14), onClick, H0.i.c(1116703385, true, new s(f20, str, j14, f21, text, x11), c6994qI), c6994qI, (i14 & 14) | 24576 | ((i14 >> 18) & 112) | ((i13 << 9) & 7168));
            c6994q = c6994qI;
            f16 = f14;
            j13 = j14;
            x12 = x13;
            f17 = f20;
            f18 = f21;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: s7.q
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    String str2 = text;
                    a aVar = onClick;
                    u.b(iVar, j13, x12, f17, f18, f16, str, j11, str2, aVar, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final int i10, final long j10, final i iVar, final p308oi.a onClick, InterfaceC6988n interfaceC6988n) {
        int i11;
        C6994q c6994q;
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(2032745371);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(onClick) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            b(C2062f1.p(iVar, v.f75444e, v.f75440a), 0L, null, 0.0f, 0.0f, 0.0f, q.s(c6994qI, R.string.play_button), j10, q.s(c6994qI, R.string.play_button), onClick, c6994q, ((i11 << 18) & 29360128) | 100663296, (i11 >> 6) & 14);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: s7.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    long j11 = j10;
                    a aVar = onClick;
                    u.c(iM, j11, iVar, aVar, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(i iVar, C5525w c5525w, C6283b colors, p308oi.a onClick, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994q;
        l.g(colors, "colors");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(124974779);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(c5525w) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(colors) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onClick) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            int i12 = i11;
            c6994q = c6994qI;
            C2181e0.a(e(iVar, colors, c5525w), null, v.f75440a, false, onClick, colors.f75348a, colors.f75350c, C6283b.f75346g, colors.f75351d, null, H0.i.c(192114568, true, new t(colors), c6994qI), c6994q, ((i12 << 3) & 57344) | BR.showDescription, 522);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2175d1(iVar, c5525w, colors, onClick, i10, 1);
        }
    }

    public static final i e(i iVar, C6283b colors, C5525w c5525w) {
        l.g(iVar, "<this>");
        l.g(colors, "colors");
        i iVarF = f.f(iVar, h.f28635a);
        long j10 = colors.f75349b;
        x xVar = new x(j10, new z(j10, colors.f75351d, null), C6283b.f75347h, 0.0f, 16);
        l.g(iVarF, "<this>");
        return C5511h.a(iVarF, c5525w, xVar, new C1552p(4));
    }
}
