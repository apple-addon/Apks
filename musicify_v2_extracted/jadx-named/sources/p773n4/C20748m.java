package p773n4;

import java.util.ArrayList;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p195J3.C2448C;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p512Yf.C7992b;
import p987z3.C25746y;

/* JADX INFO: renamed from: n4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20748m extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67376b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6765E<String> f67377c;

    public C20748m(String str, String str2, C6809l0 c6809l0) {
        super(str);
        C1255m.m2200n(!c6809l0.isEmpty());
        this.f67376b = str2;
        AbstractC6765E<String> abstractC6765EM9125y = AbstractC6765E.m9125y(c6809l0);
        this.f67377c = abstractC6765EM9125y;
        abstractC6765EM9125y.get(0);
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m27334b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        byte b10;
        String str = this.f67364a;
        AbstractC6765E<String> abstractC6765E = this.f67377c;
        switch (str) {
            case "TAL":
                b10 = 0;
                break;
            case "TCM":
                b10 = 1;
                break;
            case "TDA":
                b10 = 2;
                break;
            case "TP1":
                b10 = 3;
                break;
            case "TP2":
                b10 = 4;
                break;
            case "TP3":
                b10 = 5;
                break;
            case "TRK":
                b10 = 6;
                break;
            case "TT2":
                b10 = 7;
                break;
            case "TXT":
                b10 = 8;
                break;
            case "TYE":
                b10 = 9;
                break;
            case "TALB":
                b10 = 10;
                break;
            case "TCOM":
                b10 = 11;
                break;
            case "TCON":
                b10 = 12;
                break;
            case "TDAT":
                b10 = 13;
                break;
            case "TDRC":
                b10 = 14;
                break;
            case "TDRL":
                b10 = 15;
                break;
            case "TEXT":
                b10 = 16;
                break;
            case "TIT2":
                b10 = 17;
                break;
            case "TPE1":
                b10 = 18;
                break;
            case "TPE2":
                b10 = 19;
                break;
            case "TPE3":
                b10 = 20;
                break;
            case "TRCK":
                b10 = 21;
                break;
            case "TYER":
                b10 = 22;
                break;
            default:
                b10 = -1;
                break;
        }
        try {
            switch (b10) {
                case 0:
                case 10:
                    aVar.f89148c = abstractC6765E.get(0);
                    break;
                case 1:
                case 11:
                    aVar.f89136A = abstractC6765E.get(0);
                    break;
                case 2:
                case 13:
                    String str2 = abstractC6765E.get(0);
                    int i10 = Integer.parseInt(str2.substring(2, 4));
                    int i11 = Integer.parseInt(str2.substring(0, 2));
                    aVar.f89166u = Integer.valueOf(i10);
                    aVar.f89167v = Integer.valueOf(i11);
                    break;
                case 3:
                case 18:
                    aVar.f89147b = abstractC6765E.get(0);
                    break;
                case 4:
                case 19:
                    aVar.f89149d = abstractC6765E.get(0);
                    break;
                case 5:
                case 20:
                    aVar.f89137B = abstractC6765E.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = abstractC6765E.get(0);
                    int i12 = C0519d0.f1713a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i13 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    aVar.f89160o = Integer.valueOf(i13);
                    aVar.f89161p = numValueOf;
                    break;
                case 7:
                case 17:
                    aVar.f89146a = abstractC6765E.get(0);
                    break;
                case 8:
                case 16:
                    aVar.f89171z = abstractC6765E.get(0);
                    break;
                case 9:
                case 22:
                    aVar.f89165t = Integer.valueOf(Integer.parseInt(abstractC6765E.get(0)));
                    break;
                case 12:
                    Integer numM10455o1 = C7992b.m10455o1(abstractC6765E.get(0));
                    if (numM10455o1 != null) {
                        String strM27333a = C20744i.m27333a(numM10455o1.intValue());
                        if (strM27333a != null) {
                            aVar.f89140E = strM27333a;
                        }
                    } else {
                        aVar.f89140E = abstractC6765E.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListM27334b = m27334b(abstractC6765E.get(0));
                    int size = arrayListM27334b.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aVar.f89167v = (Integer) arrayListM27334b.get(2);
                            }
                        }
                        aVar.f89166u = (Integer) arrayListM27334b.get(1);
                    }
                    aVar.f89165t = (Integer) arrayListM27334b.get(0);
                    break;
                case 15:
                    ArrayList arrayListM27334b2 = m27334b(abstractC6765E.get(0));
                    int size2 = arrayListM27334b2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aVar.f89170y = (Integer) arrayListM27334b2.get(2);
                            }
                        }
                        aVar.f89169x = (Integer) arrayListM27334b2.get(1);
                    }
                    aVar.f89168w = (Integer) arrayListM27334b2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20748m.class == obj.getClass()) {
            C20748m c20748m = (C20748m) obj;
            if (Objects.equals(this.f67364a, c20748m.f67364a) && Objects.equals(this.f67376b, c20748m.f67376b) && this.f67377c.equals(c20748m.f67377c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(527, 31, this.f67364a);
        String str = this.f67376b;
        return this.f67377c.hashCode() + ((iM3853a + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": description=" + this.f67376b + ": values=" + this.f67377c;
    }
}
