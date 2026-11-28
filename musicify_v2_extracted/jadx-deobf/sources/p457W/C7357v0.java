package p457W;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import java.util.Map;
import p108F.C1185L;
import p108F.C1197Y;
import p151H0.C1852h;
import p234L0.C3419l;
import p234L0.C3422o;
import p234L0.C3424q;
import p234L0.InterfaceC3413f;
import p234L0.InterfaceC3421n;
import p293O.C4271z1;
import p424U5.C6630N;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7357v0 implements InterfaceC3421n, InterfaceC3413f {

    /* JADX INFO: renamed from: a */
    public final C3422o f24950a;

    /* JADX INFO: renamed from: b */
    public final C3419l f24951b;

    /* JADX INFO: renamed from: c */
    public final C1185L<Object> f24952c;

    public C7357v0(InterfaceC3421n interfaceC3421n, Map map, C3419l c3419l) {
        C6630N c6630n = new C6630N(interfaceC3421n, 1);
        C25519E1 c25519e1 = C3424q.f11477a;
        this.f24950a = new C3422o(map, c6630n);
        this.f24951b = c3419l;
        this.f24952c = C1197Y.m2083a();
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: a */
    public final boolean mo5327a(Object obj) {
        return this.f24950a.mo5327a(obj);
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: b */
    public final InterfaceC3421n.a mo5328b(String str, InterfaceC21222a<? extends Object> interfaceC21222a) {
        return this.f24950a.mo5328b(str, interfaceC21222a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[LOOP:0: B:5:0x000d->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051 A[EDGE_INSN: B:21:0x0051->B:18:0x0051 BREAK  A[LOOP:0: B:5:0x000d->B:17:0x004e], SYNTHETIC] */
    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: c */
    public final Map<String, List<Object>> mo5329c() {
        C1185L<Object> c1185l = this.f24952c;
        Object[] objArr = c1185l.f3565b;
        long[] jArr = c1185l.f3564a;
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
                            C3419l c3419l = this.f24951b;
                            if (c3419l.f11466b.m2044k(obj) == null) {
                                c3419l.f11465a.remove(obj);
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
        return this.f24950a.mo5329c();
    }

    @Override // p234L0.InterfaceC3421n
    /* JADX INFO: renamed from: d */
    public final Object mo5330d(String str) {
        return this.f24950a.mo5330d(str);
    }

    @Override // p234L0.InterfaceC3413f
    /* JADX INFO: renamed from: e */
    public final void mo5326e(Object obj, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-858296452);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            this.f24951b.mo5326e(obj, c1852h, c25613qMo31819i, i11 & 126);
            boolean zMo31797C = c25613qMo31819i.mo31797C(this) | c25613qMo31819i.mo31797C(obj);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C4271z1(this, 3, obj);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25555V.m31750c(obj, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7351s0(this, obj, c1852h, i10, 0);
        }
    }
}
