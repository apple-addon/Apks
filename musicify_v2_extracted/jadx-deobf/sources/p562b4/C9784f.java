package p562b4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import p003A3.C0051f;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25700A;
import p987z3.C25739r;

/* JADX INFO: renamed from: b4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9784f implements InterfaceC9779a {

    /* JADX INFO: renamed from: a */
    public final C6809l0 f35616a;

    /* JADX INFO: renamed from: b */
    public final int f35617b;

    public C9784f(int i10, C6809l0 c6809l0) {
        this.f35617b = i10;
        this.f35616a = c6809l0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: b */
    public static C9784f m14087b(int i10, C0497K c0497k) {
        String str;
        InterfaceC9779a c9785g;
        String str2;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int i11 = c0497k.f1633c;
        int iM14084a = -2;
        while (c0497k.m885a() > 8) {
            int iM896o = c0497k.m896o();
            int iM896o2 = c0497k.f1632b + c0497k.m896o();
            c0497k.m882M(iM896o2);
            if (iM896o != 1414744396) {
                C9782d c9782d = null;
                switch (iM896o) {
                    case 1718776947:
                        if (iM14084a != 2) {
                            if (iM14084a == 1) {
                                int iM901t = c0497k.m901t();
                                if (iM901t == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (iM901t == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (iM901t == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (iM901t != 8192) {
                                    str = iM901t != 8193 ? null : MimeTypes.AUDIO_DTS;
                                } else {
                                    str = MimeTypes.AUDIO_AC3;
                                }
                                if (str != null) {
                                    int iM901t2 = c0497k.m901t();
                                    int iM896o3 = c0497k.m896o();
                                    c0497k.m884O(6);
                                    int iM901t3 = c0497k.m901t();
                                    int i12 = C0519d0.f1713a;
                                    int iM956A = C0519d0.m956A(iM901t3, ByteOrder.LITTLE_ENDIAN);
                                    int iM901t4 = c0497k.m885a() > 0 ? c0497k.m901t() : 0;
                                    C25739r.a aVar2 = new C25739r.a();
                                    aVar2.f88893n = C25700A.m32069n(str);
                                    aVar2.f88864F = iM901t2;
                                    aVar2.f88865G = iM896o3;
                                    if (str.equals(MimeTypes.AUDIO_RAW) && iM956A != 0) {
                                        aVar2.f88866H = iM956A;
                                    }
                                    if (str.equals(MimeTypes.AUDIO_AAC) && iM901t4 > 0) {
                                        byte[] bArr = new byte[iM901t4];
                                        c0497k.m892k(bArr, 0, iM901t4);
                                        aVar2.f88896q = AbstractC6765E.m9119E(bArr);
                                    }
                                    c9785g = new C9785g(new C25739r(aVar2));
                                } else {
                                    C0051f.m134f(iM901t, "Ignoring track with unsupported format tag ");
                                }
                            } else {
                                C0550x.m1062g("Ignoring strf box for unsupported track type: " + C0519d0.m959D(iM14084a));
                            }
                            c9785g = c9782d;
                            break;
                        } else {
                            c0497k.m884O(4);
                            int iM896o4 = c0497k.m896o();
                            int iM896o5 = c0497k.m896o();
                            c0497k.m884O(4);
                            int iM896o6 = c0497k.m896o();
                            switch (iM896o6) {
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
                                C25739r.a aVar3 = new C25739r.a();
                                aVar3.f88900u = iM896o4;
                                aVar3.f88901v = iM896o5;
                                aVar3.f88893n = C25700A.m32069n(str2);
                                c9785g = new C9785g(new C25739r(aVar3));
                            } else {
                                C0051f.m134f(iM896o6, "Ignoring track with unsupported compression ");
                                c9785g = c9782d;
                            }
                        }
                        break;
                    case 1751742049:
                        int iM896o7 = c0497k.m896o();
                        c0497k.m884O(8);
                        int iM896o8 = c0497k.m896o();
                        int iM896o9 = c0497k.m896o();
                        c0497k.m884O(4);
                        c0497k.m896o();
                        c0497k.m884O(12);
                        c9785g = new C9781c(iM896o7, iM896o8, iM896o9);
                        break;
                    case 1752331379:
                        int iM896o10 = c0497k.m896o();
                        c0497k.m884O(12);
                        c0497k.m896o();
                        int iM896o11 = c0497k.m896o();
                        int iM896o12 = c0497k.m896o();
                        c0497k.m884O(4);
                        int iM896o13 = c0497k.m896o();
                        int iM896o14 = c0497k.m896o();
                        c0497k.m884O(4);
                        c9782d = new C9782d(iM896o10, iM896o11, iM896o12, iM896o13, iM896o14, c0497k.m896o());
                        c9785g = c9782d;
                        break;
                    case 1852994675:
                        c9785g = new C9786h(c0497k.m906y(c0497k.m885a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        c9785g = c9782d;
                        break;
                }
            } else {
                c9785g = m14087b(c0497k.m896o(), c0497k);
            }
            if (c9785g != null) {
                if (c9785g.getType() == 1752331379) {
                    iM14084a = ((C9782d) c9785g).m14084a();
                }
                aVar.m9111c(c9785g);
            }
            c0497k.m883N(iM896o2);
            c0497k.m882M(i11);
        }
        return new C9784f(i10, aVar.m9128g());
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC9779a> T m14088a(Class<T> cls) {
        AbstractC6765E.b bVarListIterator = this.f35616a.listIterator(0);
        while (bVarListIterator.hasNext()) {
            T t9 = (T) bVarListIterator.next();
            if (t9.getClass() == cls) {
                return t9;
            }
        }
        return null;
    }

    @Override // p562b4.InterfaceC9779a
    public final int getType() {
        return this.f35617b;
    }
}
