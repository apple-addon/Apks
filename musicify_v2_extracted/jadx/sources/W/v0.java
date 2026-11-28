package W;

import O.z1;
import com.apple.android.music.playback.BR;
import java.util.List;
import java.util.Map;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v0 implements L0.n, L0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L0.o f24628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L0.l f24629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.L<Object> f24630c;

    public v0(L0.n nVar, Map map, L0.l lVar) {
        U5.N n10 = new U5.N(nVar, 1);
        E1 e10 = L0.q.f11351a;
        this.f24628a = new L0.o(map, n10);
        this.f24629b = lVar;
        this.f24630c = F.Y.a();
    }

    @Override // L0.n
    public final boolean a(Object obj) {
        return this.f24628a.a(obj);
    }

    @Override // L0.n
    public final L0.n.a b(String str, p308oi.a<? extends Object> aVar) {
        return this.f24628a.b(str, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[LOOP:0: B:5:0x000d->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051 A[EDGE_INSN: B:21:0x0051->B:18:0x0051 BREAK  A[LOOP:0: B:5:0x000d->B:17:0x004e], SYNTHETIC] */
    @Override // L0.n
    public final Map<String, List<Object>> c() {
        F.L<Object> l = this.f24630c;
        Object[] objArr = l.f3555b;
        long[] jArr = l.f3554a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            L0.l lVar = this.f24629b;
                            if (lVar.f11340b.k(obj) == null) {
                                lVar.f11339a.remove(obj);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return this.f24628a.c();
    }

    @Override // L0.n
    public final Object d(String str) {
        return this.f24628a.d(str);
    }

    @Override // L0.f
    public final void e(Object obj, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-858296452);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(this) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            this.f24629b.e(obj, hVar, c6994qI, i11 & 126);
            boolean zC = c6994qI.C(this) | c6994qI.C(obj);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new z1(this, 3, obj);
                c6994qI.t(objA);
            }
            p506z0.V.c(obj, (p308oi.l) objA, c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new s0(this, obj, hVar, i10, 0);
        }
    }
}
