package Sb;

import O.C1774s0;
import S.C2057e;
import V.C2517h;
import V.InterfaceC2511b;
import java.util.List;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E3 {
    public static final void a(final O0.i iVar, final W8.c cVar, final List entities, String str, final p308oi.l lVar, final p308oi.q onLockupClicked, final p308oi.p onLockupLongClicked, final S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        String str2;
        int i12;
        boolean z10;
        S.T0 t0J;
        String str3;
        final String str4;
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        C6994q c6994qI = interfaceC6988n.i(502265478);
        int i13 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(cVar) ? 32 : 16) | (c6994qI.C(entities) ? 256 : 128);
        int i14 = i11 & 8;
        if (i14 != 0) {
            i12 = i13 | 3072;
            str2 = str;
        } else {
            str2 = str;
            i12 = i13 | (c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i15 = (c6994qI.O(t9) ? 8388608 : 4194304) | i12 | (c6994qI.C(lVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onLockupClicked) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(onLockupLongClicked) ? 1048576 : 524288);
        if ((4793491 & i15) == 4793490 && c6994qI.j()) {
            c6994qI.I();
            str4 = str2;
        } else {
            if (i14 != 0) {
                str2 = null;
            }
            V.Z zA = V.c0.a(c6994qI);
            p506z0.E1 e10 = Rb.n.f17008c;
            int i16 = (int) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(cVar, c6994qI, Integer.valueOf((i15 >> 3) & 14)).f24803c;
            c6994qI.P(-1258698406);
            if (lVar != null) {
                c6994qI.P(-365482057);
                t0J = S.O0.b(((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35817b, ((p036bc.l) c6994qI.y(e10)).f35823h, 2);
                c6994qI.Y(false);
                z10 = false;
            } else {
                c6994qI.P(-365143196);
                float f10 = ((p036bc.l) c6994qI.y(e10)).f35817b;
                float f11 = ((p036bc.l) c6994qI.y(e10)).f35823h;
                S.T0 t10 = new S.T0(f10, f11, f10, f11);
                z10 = false;
                c6994qI.Y(false);
                t0J = t10;
            }
            c6994qI.P(-1258697300);
            if (t9 != null) {
                t0J = O2.j.j(t0J, t9, c6994qI);
            }
            c6994qI.Y(z10);
            c6994qI.Y(z10);
            InterfaceC2511b.a aVar = new InterfaceC2511b.a(i16);
            C2057e.k kVar = C2057e.f18731a;
            C2057e.j jVarG = C2057e.g(((p036bc.l) c6994qI.y(e10)).f35820e);
            C2057e.j jVarG2 = C2057e.g(((p036bc.l) c6994qI.y(e10)).f35823h);
            c6994qI.P(-1258679631);
            boolean zC = ((57344 & i15) == 16384) | c6994qI.C(entities) | ((i15 & 7168) == 2048) | ((458752 & i15) == 131072) | ((3670016 & i15) == 1048576);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                String str5 = str2;
                C1774s0 c1774s0 = new C1774s0(1, str5, lVar, entities, onLockupClicked, onLockupLongClicked);
                str3 = str5;
                c6994qI.t(c1774s0);
                objA = c1774s0;
            } else {
                str3 = str2;
            }
            c6994qI.Y(false);
            C2517h.a(aVar, iVar, zA, t0J, jVarG2, jVarG, null, false, null, (p308oi.l) objA, c6994qI, (i15 << 3) & 112, 912);
            str4 = str3;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(cVar, entities, str4, lVar, onLockupClicked, onLockupLongClicked, t9, i10, i11) { // from class: Sb.C3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ W8.c f19387b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f19388c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f19389d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f19390e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.q f19391f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.p f19392g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ S.T0 f19393h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f19394j;

                {
                    this.f19394j = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    W8.c cVar2 = this.f19387b;
                    S.T0 t11 = this.f19393h;
                    int i17 = this.f19394j;
                    E3.a(this.f19386a, cVar2, this.f19388c, this.f19389d, this.f19390e, this.f19391f, this.f19392g, t11, (InterfaceC6988n) obj, iM, i17);
                    return Unit.f62964a;
                }
            };
        }
    }
}
