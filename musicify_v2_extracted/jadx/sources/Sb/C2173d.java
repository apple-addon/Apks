package Sb;

import S.C2062f1;
import S.C2093u;
import V0.C2558y;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2173d {
    public static final void a(final U0.d dVar, final p308oi.a onDismiss, final String str, final String str2, final O0.i iVar, final U4 u9, final C2558y c2558y, final O1.h hVar, final p003a0.g gVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        String str3;
        String str4;
        C6994q c6994q;
        Integer numValueOf = Integer.valueOf(R.drawable.ic_classical_tooltip);
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-1117953932);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(dVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onDismiss) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            str3 = str;
            i11 |= c6994qI.O(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i10 & 3072) == 0) {
            str4 = str2;
            i11 |= c6994qI.O(str4) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            str4 = str2;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(numValueOf) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(iVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(u9) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O(c2558y) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.O(hVar) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c6994qI.O(gVar) ? 536870912 : 268435456;
        }
        if ((306783379 & i11) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            float f10 = E1.M.f(c6994qI, R.dimen.tooltip_arrow_height);
            float f11 = E1.M.f(c6994qI, R.dimen.tooltip_anchor_gap);
            float f12 = E1.M.f(c6994qI, R.dimen.endMargin);
            float f13 = E1.M.f(c6994qI, R.dimen.tooltip_corner_radius);
            Resources resources = (Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c);
            c6994qI.P(-1882311903);
            boolean zO = c6994qI.O(resources);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
                objA = Float.valueOf(resources.getFloat(R.dimen.tooltip_width_percent));
                c6994qI.t(objA);
            }
            float fFloatValue = ((Number) objA).floatValue();
            c6994qI.Y(false);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            O1.n nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            C2166c c2166c = new C2166c(fFloatValue, f12, cVar, onDismiss, str3, str4, dVar, f11, f10, f13, c2558y, hVar, gVar, u9, nVar);
            c6994q = c6994qI;
            C2093u.a(iVarE, null, H0.i.c(1256864586, true, c2166c, c6994q), c6994q, 3072, 6);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    U0.d dVar2 = dVar;
                    O1.h hVar2 = hVar;
                    p003a0.g gVar2 = gVar;
                    C2173d.a(dVar2, onDismiss, str, str2, iVar, u9, c2558y, hVar2, gVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
