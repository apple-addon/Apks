package p274n4;

import C3.d0;
import J3.C;
import Uf.E;
import Uf.l0;
import Yf.b;
import java.util.ArrayList;
import java.util.Objects;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E<String> f65721c;

    public m(String str, String str2, l0 l0Var) {
        super(str);
        F3.m.n(!l0Var.isEmpty());
        this.f65720b = str2;
        E<String> eY = E.y(l0Var);
        this.f65721c = eY;
        eY.get(0);
    }

    public static ArrayList b(String str) {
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

    @Override // z3.z.a
    public final void a(y.a aVar) {
        byte b10;
        String str = this.f65708a;
        E<String> e10 = this.f65721c;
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
                    aVar.f87205c = e10.get(0);
                    break;
                case 1:
                case 11:
                    aVar.f87193A = e10.get(0);
                    break;
                case 2:
                case 13:
                    String str2 = e10.get(0);
                    int i10 = Integer.parseInt(str2.substring(2, 4));
                    int i11 = Integer.parseInt(str2.substring(0, 2));
                    aVar.f87222u = Integer.valueOf(i10);
                    aVar.f87223v = Integer.valueOf(i11);
                    break;
                case 3:
                case 18:
                    aVar.f87204b = e10.get(0);
                    break;
                case 4:
                case 19:
                    aVar.f87206d = e10.get(0);
                    break;
                case 5:
                case 20:
                    aVar.f87194B = e10.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = e10.get(0);
                    int i12 = d0.f1720a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i13 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    aVar.f87216o = Integer.valueOf(i13);
                    aVar.f87217p = numValueOf;
                    break;
                case 7:
                case 17:
                    aVar.f87203a = e10.get(0);
                    break;
                case 8:
                case 16:
                    aVar.f87226z = e10.get(0);
                    break;
                case 9:
                case 22:
                    aVar.f87221t = Integer.valueOf(Integer.parseInt(e10.get(0)));
                    break;
                case 12:
                    Integer numO1 = b.o1(e10.get(0));
                    if (numO1 != null) {
                        String strA = i.a(numO1.intValue());
                        if (strA != null) {
                            aVar.f87197E = strA;
                        }
                    } else {
                        aVar.f87197E = e10.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListB = b(e10.get(0));
                    int size = arrayListB.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aVar.f87223v = (Integer) arrayListB.get(2);
                            }
                        }
                        aVar.f87222u = (Integer) arrayListB.get(1);
                    }
                    aVar.f87221t = (Integer) arrayListB.get(0);
                    break;
                case 15:
                    ArrayList arrayListB2 = b(e10.get(0));
                    int size2 = arrayListB2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aVar.f87225y = (Integer) arrayListB2.get(2);
                            }
                        }
                        aVar.f87224x = (Integer) arrayListB2.get(1);
                    }
                    aVar.w = (Integer) arrayListB2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.f65708a, mVar.f65708a) && Objects.equals(this.f65720b, mVar.f65720b) && this.f65721c.equals(mVar.f65721c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = C.a(527, 31, this.f65708a);
        String str = this.f65720b;
        return this.f65721c.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": description=" + this.f65720b + ": values=" + this.f65721c;
    }
}
