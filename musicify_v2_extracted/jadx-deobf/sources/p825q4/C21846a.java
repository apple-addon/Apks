package p825q4;

import p127Fi.C1443i;
import p195J3.C2448C;
import p512Yf.C7992b;
import p987z3.C25746y;
import p987z3.C25747z;

/* JADX INFO: renamed from: q4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21846a implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final String f71071a;

    /* JADX INFO: renamed from: b */
    public final String f71072b;

    public C21846a(String str, String str2) {
        this.f71071a = C1443i.m2495o(str);
        this.f71072b = str2;
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        String str = this.f71071a;
        str.getClass();
        String str2 = this.f71072b;
        switch (str) {
            case "TOTALTRACKS":
                Integer numM10455o1 = C7992b.m10455o1(str2);
                if (numM10455o1 != null) {
                    aVar.f89161p = numM10455o1;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM10455o2 = C7992b.m10455o1(str2);
                if (numM10455o2 != null) {
                    aVar.f89139D = numM10455o2;
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM10455o3 = C7992b.m10455o1(str2);
                if (numM10455o3 != null) {
                    aVar.f89160o = numM10455o3;
                    break;
                }
                break;
            case "ALBUM":
                aVar.f89148c = str2;
                break;
            case "GENRE":
                aVar.f89140E = str2;
                break;
            case "TITLE":
                aVar.f89146a = str2;
                break;
            case "DESCRIPTION":
                aVar.f89152g = str2;
                break;
            case "DISCNUMBER":
                Integer numM10455o4 = C7992b.m10455o1(str2);
                if (numM10455o4 != null) {
                    aVar.f89138C = numM10455o4;
                    break;
                }
                break;
            case "ALBUMARTIST":
                aVar.f89149d = str2;
                break;
            case "ARTIST":
                aVar.f89147b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C21846a.class == obj.getClass()) {
            C21846a c21846a = (C21846a) obj;
            if (this.f71071a.equals(c21846a.f71071a) && this.f71072b.equals(c21846a.f71072b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f71072b.hashCode() + C2448C.m3853a(527, 31, this.f71071a);
    }

    public final String toString() {
        return "VC: " + this.f71071a + "=" + this.f71072b;
    }
}
