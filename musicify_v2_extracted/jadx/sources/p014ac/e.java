package p014ac;

import O0.i;
import Rb.n;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    public static final void a(i.a aVar, final String text, X x10, long j10, int i10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        long j11;
        int i13;
        i.a aVar2;
        int i14;
        int i15;
        long j12;
        X x11;
        C6994q c6994q;
        final i.a aVar3;
        final long j13;
        final int i16;
        final X x12;
        S0 s0A0;
        l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-349114722);
        int i17 = i11 | 6 | (c6994qI.O(text) ? 32 : 16) | 128;
        if ((i12 & 8) == 0) {
            j11 = j10;
            int i18 = c6994qI.f(j11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i13 = i17 | i18 | 24576;
            if ((i13 & 9363) == 9362 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i11 & 1) != 0 || c6994qI.g0()) {
                    aVar2 = i.a.f14365a;
                    X xD = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                    i14 = i13 & (-897);
                    if ((i12 & 8) != 0) {
                        j11 = ((a) c6994qI.y(n.f17009d)).f35667z;
                        i14 = i13 & (-8065);
                    }
                    i15 = 1;
                    j12 = j11;
                    x11 = xD;
                } else {
                    c6994qI.I();
                    int i19 = i13 & (-897);
                    if ((i12 & 8) != 0) {
                        i19 = i13 & (-8065);
                    }
                    x11 = x10;
                    i15 = i10;
                    j12 = j11;
                    i14 = i19;
                    aVar2 = aVar;
                }
                c6994qI.Z();
                int i20 = i14 >> 3;
                c6994q = c6994qI;
                aVar3 = aVar2;
                S5.b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, x11, c6994q, (i20 & 14) | 48 | (i20 & 896), 196608, 98296);
                j13 = j12;
                i16 = i15;
                x12 = x11;
            } else {
                c6994qI.I();
                i16 = i10;
                c6994q = c6994qI;
                j13 = j11;
                aVar3 = aVar;
                x12 = x10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(text, x12, j13, i16, i11, i12) { // from class: ac.d

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ String f28979b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ X f28980c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ long f28981d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ int f28982e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f28983f;

                    {
                        this.f28983f = i12;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        int i21 = this.f28982e;
                        int i22 = this.f28983f;
                        e.a(this.f28978a, this.f28979b, this.f28980c, this.f28981d, i21, (InterfaceC6988n) obj, iM, i22);
                        return Unit.f62964a;
                    }
                };
            }
        }
        j11 = j10;
        i13 = i17 | i18 | 24576;
        if ((i13 & 9363) == 9362) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                aVar2 = i.a.f14365a;
                X xD2 = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35667z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                x11 = xD2;
            } else {
                aVar2 = i.a.f14365a;
                X xD3 = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35667z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                x11 = xD3;
            }
            c6994qI.Z();
            int i21 = i14 >> 3;
            c6994q = c6994qI;
            aVar3 = aVar2;
            S5.b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, x11, c6994q, (i21 & 14) | 48 | (i21 & 896), 196608, 98296);
            j13 = j12;
            i16 = i15;
            x12 = x11;
        } else {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                aVar2 = i.a.f14365a;
                X xD4 = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35667z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                x11 = xD4;
            } else {
                aVar2 = i.a.f14365a;
                X xD5 = ((g) c6994qI.y(n.f17010e)).f35716t.d(c6994qI);
                i14 = i13 & (-897);
                if ((i12 & 8) != 0) {
                    j11 = ((a) c6994qI.y(n.f17009d)).f35667z;
                    i14 = i13 & (-8065);
                }
                i15 = 1;
                j12 = j11;
                x11 = xD5;
            }
            c6994qI.Z();
            int i22 = i14 >> 3;
            c6994q = c6994qI;
            aVar3 = aVar2;
            S5.b(text, aVar3, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, i15, null, x11, c6994q, (i22 & 14) | 48 | (i22 & 896), 196608, 98296);
            j13 = j12;
            i16 = i15;
            x12 = x11;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(text, x12, j13, i16, i11, i12) { // from class: ac.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f28979b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ X f28980c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f28981d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f28982e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f28983f;

                {
                    this.f28983f = i12;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    int i23 = this.f28982e;
                    int i24 = this.f28983f;
                    e.a(this.f28978a, this.f28979b, this.f28980c, this.f28981d, i23, (InterfaceC6988n) obj, iM, i24);
                    return Unit.f62964a;
                }
            };
        }
    }
}
