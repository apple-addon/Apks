package p028b4;

import C3.C1005x;
import C3.K;
import C3.d0;
import Uf.E;
import Uf.l0;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f35070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35071b;

    public f(int i10, l0 l0Var) {
        this.f35071b = i10;
        this.f35070a = l0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static f b(int i10, K k10) {
        String str;
        a gVar;
        String str2;
        E.a aVar = new E.a();
        int i11 = k10.f1640c;
        int iA = -2;
        while (k10.a() > 8) {
            int iO = k10.o();
            int iO2 = k10.f1639b + k10.o();
            k10.M(iO2);
            if (iO != 1414744396) {
                d dVar = null;
                switch (iO) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iT = k10.t();
                                if (iT == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (iT == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (iT == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (iT != 8192) {
                                    str = iT != 8193 ? null : MimeTypes.AUDIO_DTS;
                                } else {
                                    str = MimeTypes.AUDIO_AC3;
                                }
                                if (str != null) {
                                    int iT2 = k10.t();
                                    int iO3 = k10.o();
                                    k10.O(6);
                                    int iT3 = k10.t();
                                    int i12 = d0.f1720a;
                                    int iA2 = d0.A(iT3, ByteOrder.LITTLE_ENDIAN);
                                    int iT4 = k10.a() > 0 ? k10.t() : 0;
                                    r.a aVar2 = new r.a();
                                    aVar2.f86959n = A.n(str);
                                    aVar2.f86931F = iT2;
                                    aVar2.f86932G = iO3;
                                    if (str.equals(MimeTypes.AUDIO_RAW) && iA2 != 0) {
                                        aVar2.f86933H = iA2;
                                    }
                                    if (str.equals(MimeTypes.AUDIO_AAC) && iT4 > 0) {
                                        byte[] bArr = new byte[iT4];
                                        k10.k(bArr, 0, iT4);
                                        aVar2.f86962q = E.E(bArr);
                                    }
                                    gVar = new g(new r(aVar2));
                                } else {
                                    A3.f.f(iT, "Ignoring track with unsupported format tag ");
                                }
                            } else {
                                C1005x.g("Ignoring strf box for unsupported track type: " + d0.D(iA));
                            }
                            gVar = dVar;
                            break;
                        } else {
                            k10.O(4);
                            int iO4 = k10.o();
                            int iO5 = k10.o();
                            k10.O(4);
                            int iO6 = k10.o();
                            switch (iO6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = MimeTypes.VIDEO_H264;
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                r.a aVar3 = new r.a();
                                aVar3.f86966u = iO4;
                                aVar3.f86967v = iO5;
                                aVar3.f86959n = A.n(str2);
                                gVar = new g(new r(aVar3));
                            } else {
                                A3.f.f(iO6, "Ignoring track with unsupported compression ");
                                gVar = dVar;
                            }
                        }
                        break;
                    case 1751742049:
                        int iO7 = k10.o();
                        k10.O(8);
                        int iO8 = k10.o();
                        int iO9 = k10.o();
                        k10.O(4);
                        k10.o();
                        k10.O(12);
                        gVar = new c(iO7, iO8, iO9);
                        break;
                    case 1752331379:
                        int iO10 = k10.o();
                        k10.O(12);
                        k10.o();
                        int iO11 = k10.o();
                        int iO12 = k10.o();
                        k10.O(4);
                        int iO13 = k10.o();
                        int iO14 = k10.o();
                        k10.O(4);
                        dVar = new d(iO10, iO11, iO12, iO13, iO14, k10.o());
                        gVar = dVar;
                        break;
                    case 1852994675:
                        gVar = new h(k10.y(k10.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        gVar = dVar;
                        break;
                }
            } else {
                gVar = b(k10.o(), k10);
            }
            if (gVar != null) {
                if (gVar.getType() == 1752331379) {
                    iA = ((d) gVar).a();
                }
                aVar.c(gVar);
            }
            k10.N(iO2);
            k10.M(i11);
        }
        return new f(i10, aVar.g());
    }

    public final <T extends a> T a(Class<T> cls) {
        E.b bVarListIterator = this.f35070a.listIterator(0);
        while (bVarListIterator.hasNext()) {
            T t9 = (T) bVarListIterator.next();
            if (t9.getClass() == cls) {
                return t9;
            }
        }
        return null;
    }

    @Override // p028b4.a
    public final int getType() {
        return this.f35071b;
    }
}
