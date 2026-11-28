package Sb;

import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2234l4 {
    public static final void a(p140g8.a aVar, long j10, p003a0.g gVar, float f10, S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        p140g8.a aVar2;
        long j11;
        p003a0.g gVar2;
        float f11;
        S.T0 t10;
        final p140g8.a aVar3;
        final long j12;
        final p003a0.g gVar3;
        final float f12;
        final S.T0 t11;
        C6994q c6994qI = interfaceC6988n.i(-822937772);
        if (((i10 | 27794) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            j12 = j10;
            gVar3 = gVar;
            f12 = f10;
            t11 = t9;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                p140g8.a aVar4 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C;
                long j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35680e;
                float f13 = C2206h4.f20196a;
                float f14 = C2206h4.f20197b;
                float f15 = C2206h4.f20198c;
                aVar2 = aVar4;
                j11 = j13;
                gVar2 = gVar4;
                f11 = f13;
                t10 = new S.T0(f14, f15, f14, f15);
            } else {
                c6994qI.I();
                aVar2 = aVar;
                j11 = j10;
                gVar2 = gVar;
                f11 = f10;
                t10 = t9;
            }
            c6994qI.Z();
            b(O1.q.s(c6994qI, R.string.show_cc), aVar2, j11, gVar2, f11, t10, c6994qI, 221184);
            aVar3 = aVar2;
            j12 = j11;
            gVar3 = gVar2;
            f12 = f11;
            t11 = t10;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j12, gVar3, f12, t11, i10) { // from class: Sb.i4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20211b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p003a0.g f20212c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f20213d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ S.T0 f20214e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    float f16 = this.f20213d;
                    S.T0 t12 = this.f20214e;
                    C2234l4.a(this.f20210a, this.f20211b, this.f20212c, f16, t12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final String str, final p140g8.a aVar, final long j10, final p003a0.g gVar, final float f10, final S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1369055820);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(gVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(t9) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            c6994q = c6994qI;
            p446w0.S5.b(str, S.O0.e(K.E.a(f10, j10, O0.i.a.f14365a, gVar), t9), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, aVar.d(c6994qI), c6994q, i11 & 910, 24576, 114680);
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.k4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    float f11 = f10;
                    S.T0 t10 = t9;
                    C2234l4.b(str, aVar, j10, gVar, f11, t10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(p140g8.a aVar, long j10, p003a0.g gVar, float f10, S.T0 t9, InterfaceC6988n interfaceC6988n, final int i10) {
        p140g8.a aVar2;
        long j11;
        p003a0.g gVar2;
        float f11;
        S.T0 t10;
        final p140g8.a aVar3;
        final long j12;
        final p003a0.g gVar3;
        final float f12;
        final S.T0 t11;
        C6994q c6994qI = interfaceC6988n.i(-435420340);
        if (((i10 | 27794) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            j12 = j10;
            gVar3 = gVar;
            f12 = f10;
            t11 = t9;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                p140g8.a aVar4 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C;
                long j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35680e;
                float f13 = C2206h4.f20196a;
                float f14 = C2206h4.f20197b;
                float f15 = C2206h4.f20198c;
                aVar2 = aVar4;
                j11 = j13;
                gVar2 = gVar4;
                f11 = f13;
                t10 = new S.T0(f14, f15, f14, f15);
            } else {
                c6994qI.I();
                aVar2 = aVar;
                j11 = j10;
                gVar2 = gVar;
                f11 = f10;
                t10 = t9;
            }
            c6994qI.Z();
            b(O1.q.s(c6994qI, R.string.show_hasSDH), aVar2, j11, gVar2, f11, t10, c6994qI, 221184);
            aVar3 = aVar2;
            j12 = j11;
            gVar3 = gVar2;
            f12 = f11;
            t11 = t10;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(j12, gVar3, f12, t11, i10) { // from class: Sb.j4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20257b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p003a0.g f20258c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f20259d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ S.T0 f20260e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    float f16 = this.f20259d;
                    S.T0 t12 = this.f20260e;
                    C2234l4.c(this.f20256a, this.f20257b, this.f20258c, f16, t12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
