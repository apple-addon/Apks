package p033b9;

import E1.M;
import K1.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p140g8.a;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public static final void a(final String str, final a aVar, i.a aVar2, float f10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        final float f11;
        int i12;
        int i13;
        float f12;
        i.a aVar3;
        C6994q c6994q;
        final i.a aVar4;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-789619376);
        int i14 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | BR.showDescription;
        if ((i11 & 8) == 0) {
            f11 = f10;
            int i15 = c6994qI.d(f11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i12 = i14 | i15;
            if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    i.a aVar5 = i.a.f14365a;
                    if ((i11 & 8) != 0) {
                        f11 = M.f(c6994qI, R.dimen.padding_14);
                        i12 &= -7169;
                    }
                    i13 = i12;
                    f12 = f11;
                    aVar3 = aVar5;
                } else {
                    c6994qI.I();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    i13 = i12;
                    f12 = f11;
                    aVar3 = aVar2;
                }
                c6994qI.Z();
                c6994q = c6994qI;
                S5.b(str, O0.j(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.margin_24), f12, M.f(c6994qI, R.dimen.margin_24), 0.0f, 8), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new h(3), 0L, 0, false, 0, 0, null, aVar.d(c6994qI), c6994q, i13 & 14, 0, 130040);
                aVar4 = aVar3;
                f11 = f12;
            } else {
                c6994qI.I();
                aVar4 = aVar2;
                c6994q = c6994qI;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(str, aVar, aVar4, f11, i10, i11) { // from class: b9.T

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ String f35445a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ a f35446b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ i.a f35447c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ float f35448d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ int f35449e;

                    {
                        this.f35449e = i11;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        a aVar6 = this.f35446b;
                        float f13 = this.f35448d;
                        int i16 = this.f35449e;
                        U.a(this.f35445a, aVar6, this.f35447c, f13, (InterfaceC6988n) obj, iM, i16);
                        return Unit.f62964a;
                    }
                };
            }
        }
        f11 = f10;
        i12 = i14 | i15;
        if ((i12 & 1171) == 1170) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                i.a aVar6 = i.a.f14365a;
                if ((i11 & 8) != 0) {
                    f11 = M.f(c6994qI, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f12 = f11;
                aVar3 = aVar6;
            } else {
                i.a aVar7 = i.a.f14365a;
                if ((i11 & 8) != 0) {
                    f11 = M.f(c6994qI, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f12 = f11;
                aVar3 = aVar7;
            }
            c6994qI.Z();
            c6994q = c6994qI;
            S5.b(str, O0.j(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.margin_24), f12, M.f(c6994qI, R.dimen.margin_24), 0.0f, 8), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new h(3), 0L, 0, false, 0, 0, null, aVar.d(c6994qI), c6994q, i13 & 14, 0, 130040);
            aVar4 = aVar3;
            f11 = f12;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                i.a aVar8 = i.a.f14365a;
                if ((i11 & 8) != 0) {
                    f11 = M.f(c6994qI, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f12 = f11;
                aVar3 = aVar8;
            } else {
                i.a aVar9 = i.a.f14365a;
                if ((i11 & 8) != 0) {
                    f11 = M.f(c6994qI, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f12 = f11;
                aVar3 = aVar9;
            }
            c6994qI.Z();
            c6994q = c6994qI;
            S5.b(str, O0.j(C2062f1.e(aVar3, 1.0f), M.f(c6994qI, R.dimen.margin_24), f12, M.f(c6994qI, R.dimen.margin_24), 0.0f, 8), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new h(3), 0L, 0, false, 0, 0, null, aVar.d(c6994qI), c6994q, i13 & 14, 0, 130040);
            aVar4 = aVar3;
            f11 = f12;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, aVar, aVar4, f11, i10, i11) { // from class: b9.T

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f35445a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f35446b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i.a f35447c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f35448d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f35449e;

                {
                    this.f35449e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    a aVar10 = this.f35446b;
                    float f13 = this.f35448d;
                    int i16 = this.f35449e;
                    U.a(this.f35445a, aVar10, this.f35447c, f13, (InterfaceC6988n) obj, iM, i16);
                    return Unit.f62964a;
                }
            };
        }
    }
}
