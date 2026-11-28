package p341qc;

import G4.L;
import H0.i;
import O1.f;
import O1.h;
import X2.C2699a;
import X2.C2701c;
import X2.C2704f;
import X2.j;
import X2.s;
import android.annotation.SuppressLint;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p005a3.m;
import p135g3.t;
import p135g3.y;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p322pc.C5708l;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final void a(final String str, final String str2, boolean z10, final boolean z11, final s sVar, final m mVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final boolean z12;
        C6994q c6994qI = interfaceC6988n.i(708220116);
        if (((i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(sVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(mVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE)) & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
            z12 = z10;
        } else {
            z12 = z10;
            y.a(L.b(t.d(sVar, s.f74258d, 0.0f, z11 ? s.f74258d + b.f67348r : s.f74258d, 0.0f, 10), mVar), 0, 1, i.c(1317205048, true, new i(str, str2, z12), c6994qI), c6994qI, 3072, 2);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, str2, z12, z11, sVar, mVar, i10) { // from class: qc.f

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f74182a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f74183b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f74184c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f74185d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ s f74186e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ m f74187f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(385);
                    String str3 = this.f74182a;
                    m mVar2 = this.f74187f;
                    r.a(str3, this.f74183b, this.f74184c, this.f74185d, this.f74186e, mVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    @SuppressLint({"RestrictedApi"})
    public static final void b(final float f10, final String str, final String str2, final String str3, final boolean z10, final O.c cVar, final boolean z11, final boolean z12, final boolean z13, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1523477679);
        if (((i10 | (c6994qI.d(f10) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.O(str3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(cVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.c(z11) ? 1048576 : 524288) | (c6994qI.c(z12) ? 8388608 : 4194304) | (c6994qI.c(z13) ? 67108864 : 33554432)) & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            E1 e10 = j.f25516a;
            boolean z14 = f.a(h.c(((h) c6994qI.y(e10)).f14399a), s.f74267n) >= 0;
            c6994qI.P(1487692666);
            boolean z15 = !z14 && f.a(h.c(((h) c6994qI.y(e10)).f14399a), b.f67340i) >= 0;
            c6994qI.Y(false);
            c6994q = c6994qI;
            C5708l.a(true, null, false, z15, f.a(f10, b.f67335d) < 0 ? s.f74264j : b.f67348r, null, i.c(-9235958, true, new m(f10, str, str3, str2, cVar, z14, z15, z10, z11, z12, z13), c6994qI), c6994q, 1573254, 34);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(f10, str, str2, str3, z10, cVar, z11, z12, z13, i10) { // from class: qc.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f74173a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f74174b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f74175c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f74176d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f74177e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ O.c f74178f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f74179g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f74180h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ boolean f74181j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str4 = this.f74174b;
                    String str5 = this.f74176d;
                    boolean z16 = this.f74180h;
                    boolean z17 = this.f74181j;
                    r.b(this.f74173a, str4, this.f74175c, str5, this.f74177e, this.f74178f, this.f74179g, z16, z17, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final boolean z10, final O.c cVar, final boolean z11, final boolean z12, final boolean z13, final s sVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1171531788);
        if (((i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.O(cVar) ? 32 : 16) | (c6994qI.c(z11) ? 256 : 128) | (c6994qI.c(z12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z13) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(sVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE)) & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            boolean z14 = f.a(h.c(((h) c6994qI.y(j.f25516a)).f14399a), s.f74267n) >= 0;
            C2704f c2704fB = C5708l.b(true, c6994qI);
            s sVarA = z14 ? C2701c.a(sVar, new C2699a(R.drawable.widget_shield_player_landscape), c2704fB, 2) : C2701c.a(sVar, new C2699a(R.drawable.widget_shield_player), c2704fB, 2);
            if (!z14) {
                sVarA = t.d(sVarA, 0.0f, s.f74265k, 0.0f, 0.0f, 13);
            }
            y.a(sVarA, 0, 1, i.c(-320603120, true, new q(cVar, z12, z13, z10, z11), c6994qI), c6994qI, 3072, 2);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, cVar, z11, z12, z13, sVar, i10) { // from class: qc.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f74188a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O.c f74189b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f74190c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f74191d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f74192e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ s f74193f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    boolean z15 = this.f74192e;
                    s sVar2 = this.f74193f;
                    r.c(this.f74188a, this.f74189b, this.f74190c, this.f74191d, z15, sVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
