package G4;

import C3.C0994l;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: G4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1141i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<p509z3.r> f4782b;

    public C1141i(int i10, List<p509z3.r> list) {
        this.f4781a = i10;
        this.f4782b = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    public final K a(int i10, K.b bVar) {
        if (i10 != 2) {
            String str = bVar.f4703a;
            if (i10 == 3 || i10 == 4) {
                return new x(new s(str, bVar.a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new x(new q());
            }
            if (i10 == 27) {
                if (c(4)) {
                    return null;
                }
                return new x(new o(new F(b(bVar)), c(1), c(8)));
            }
            if (i10 == 36) {
                return new x(new p(new F(b(bVar))));
            }
            if (i10 == 45) {
                return new x(new t());
            }
            if (i10 == 89) {
                return new x(new C1143k(bVar.f4705c));
            }
            if (i10 == 172) {
                return new x(new C1137e(str, bVar.a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new D(new w("application/vnd.dvb.ait"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new x(new C1142j(str, bVar.a(), 5408));
                }
                switch (i10) {
                    case 15:
                        if (c(2)) {
                            return null;
                        }
                        return new x(new C1140h(str, "video/mp2t", bVar.a(), false));
                    case 16:
                        return new x(new C1146n(new N(b(bVar))));
                    case 17:
                        if (c(2)) {
                            return null;
                        }
                        return new x(new r(str, bVar.a()));
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                return new x(new C1134b(str, bVar.a(), "video/mp2t"));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new D(new w(MimeTypes.APPLICATION_SCTE35));
                                    case 135:
                                        return new x(new C1134b(str, bVar.a(), "video/mp2t"));
                                    case BR.explanation /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new x(new C1142j(str, bVar.a(), 4096));
        }
        return new x(new C1145m(new N(b(bVar)), "video/mp2t"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    public final List<p509z3.r> b(K.b bVar) {
        String str;
        int i10;
        List<byte[]> listSingletonList;
        boolean zC = c(32);
        List<p509z3.r> list = this.f4782b;
        if (zC) {
            return list;
        }
        C3.K k10 = new C3.K(bVar.f4706d);
        ArrayList arrayList = list;
        while (k10.a() > 0) {
            int iA = k10.A();
            int iA2 = k10.f1639b + k10.A();
            if (iA == 134) {
                arrayList = new ArrayList();
                int iA3 = k10.A() & 31;
                for (int i11 = 0; i11 < iA3; i11++) {
                    String strY = k10.y(3, StandardCharsets.UTF_8);
                    int iA4 = k10.A();
                    boolean z10 = (iA4 & 128) != 0;
                    if (z10) {
                        i10 = iA4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i10 = 1;
                    }
                    byte bA = (byte) k10.A();
                    k10.O(1);
                    if (z10) {
                        boolean z11 = (bA & 64) != 0;
                        byte[] bArr = C0994l.f1775a;
                        listSingletonList = Collections.singletonList(z11 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    z3.r.a aVar = new z3.r.a();
                    aVar.f86959n = p509z3.A.n(str);
                    aVar.f86950d = strY;
                    aVar.f86936K = i10;
                    aVar.f86962q = listSingletonList;
                    arrayList.add(new p509z3.r(aVar));
                }
            }
            k10.N(iA2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    public final boolean c(int i10) {
        return (this.f4781a & i10) != 0;
    }
}
