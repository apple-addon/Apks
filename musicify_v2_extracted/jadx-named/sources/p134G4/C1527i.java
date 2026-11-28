package p134G4;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p047C3.C0497K;
import p047C3.C0534l;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: G4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1527i {

    /* JADX INFO: renamed from: a */
    public final int f4807a;

    /* JADX INFO: renamed from: b */
    public final List<C25739r> f4808b;

    public C1527i(int i10, List<C25739r> list) {
        this.f4807a = i10;
        this.f4808b = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005d  */
    /* JADX INFO: renamed from: a */
    public final InterfaceC1515K m2629a(int i10, InterfaceC1515K.b bVar) {
        if (i10 != 2) {
            String str = bVar.f4725a;
            if (i10 == 3 || i10 == 4) {
                return new C1542x(new C1537s(str, bVar.m2610a(), "video/mp2t"));
            }
            if (i10 == 21) {
                return new C1542x(new C1535q());
            }
            if (i10 == 27) {
                if (m2631c(4)) {
                    return null;
                }
                return new C1542x(new C1533o(new C1510F(m2630b(bVar)), m2631c(1), m2631c(8)));
            }
            if (i10 == 36) {
                return new C1542x(new C1534p(new C1510F(m2630b(bVar))));
            }
            if (i10 == 45) {
                return new C1542x(new C1538t());
            }
            if (i10 == 89) {
                return new C1542x(new C1529k(bVar.f4727c));
            }
            if (i10 == 172) {
                return new C1542x(new C1523e(str, bVar.m2610a(), "video/mp2t"));
            }
            if (i10 == 257) {
                return new C1508D(new C1541w("application/vnd.dvb.ait"));
            }
            if (i10 != 138) {
                if (i10 == 139) {
                    return new C1542x(new C1528j(str, bVar.m2610a(), 5408));
                }
                switch (i10) {
                    case 15:
                        if (m2631c(2)) {
                            return null;
                        }
                        return new C1542x(new C1526h(str, "video/mp2t", bVar.m2610a(), false));
                    case 16:
                        return new C1542x(new C1532n(new C1518N(m2630b(bVar))));
                    case 17:
                        if (m2631c(2)) {
                            return null;
                        }
                        return new C1542x(new C1536r(str, bVar.m2610a()));
                    default:
                        switch (i10) {
                            case 128:
                                break;
                            case 129:
                                return new C1542x(new C1520b(str, bVar.m2610a(), "video/mp2t"));
                            case 130:
                                if (!m2631c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case 134:
                                        if (m2631c(16)) {
                                            return null;
                                        }
                                        return new C1508D(new C1541w(MimeTypes.APPLICATION_SCTE35));
                                    case 135:
                                        return new C1542x(new C1520b(str, bVar.m2610a(), "video/mp2t"));
                                    case C13449BR.explanation /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new C1542x(new C1528j(str, bVar.m2610a(), 4096));
        }
        return new C1542x(new C1531m(new C1518N(m2630b(bVar)), "video/mp2t"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX INFO: renamed from: b */
    public final List<C25739r> m2630b(InterfaceC1515K.b bVar) {
        String str;
        int i10;
        List<byte[]> listSingletonList;
        boolean zM2631c = m2631c(32);
        List<C25739r> list = this.f4808b;
        if (zM2631c) {
            return list;
        }
        C0497K c0497k = new C0497K(bVar.f4728d);
        ArrayList arrayList = list;
        while (c0497k.m885a() > 0) {
            int iM870A = c0497k.m870A();
            int iM870A2 = c0497k.f1632b + c0497k.m870A();
            if (iM870A == 134) {
                arrayList = new ArrayList();
                int iM870A3 = c0497k.m870A() & 31;
                for (int i11 = 0; i11 < iM870A3; i11++) {
                    String strM906y = c0497k.m906y(3, StandardCharsets.UTF_8);
                    int iM870A4 = c0497k.m870A();
                    boolean z10 = (iM870A4 & 128) != 0;
                    if (z10) {
                        i10 = iM870A4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i10 = 1;
                    }
                    byte bM870A = (byte) c0497k.m870A();
                    c0497k.m884O(1);
                    if (z10) {
                        boolean z11 = (bM870A & 64) != 0;
                        byte[] bArr = C0534l.f1769a;
                        listSingletonList = Collections.singletonList(z11 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    C25739r.a aVar = new C25739r.a();
                    aVar.f88893n = C25700A.m32069n(str);
                    aVar.f88883d = strM906y;
                    aVar.f88869K = i10;
                    aVar.f88896q = listSingletonList;
                    arrayList.add(new C25739r(aVar));
                }
            }
            c0497k.m883N(iM870A2);
            arrayList = arrayList;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m2631c(int i10) {
        return (this.f4807a & i10) != 0;
    }
}
