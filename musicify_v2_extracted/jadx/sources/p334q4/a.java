package p334q4;

import Fi.i;
import J3.C;
import Yf.b;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f69367b;

    public a(String str, String str2) {
        this.f69366a = i.o(str);
        this.f69367b = str2;
    }

    @Override // z3.z.a
    public final void a(y.a aVar) {
        String str = this.f69366a;
        str.getClass();
        String str2 = this.f69367b;
        switch (str) {
            case "TOTALTRACKS":
                Integer numO1 = b.o1(str2);
                if (numO1 != null) {
                    aVar.f87217p = numO1;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numO2 = b.o1(str2);
                if (numO2 != null) {
                    aVar.f87196D = numO2;
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numO3 = b.o1(str2);
                if (numO3 != null) {
                    aVar.f87216o = numO3;
                    break;
                }
                break;
            case "ALBUM":
                aVar.f87205c = str2;
                break;
            case "GENRE":
                aVar.f87197E = str2;
                break;
            case "TITLE":
                aVar.f87203a = str2;
                break;
            case "DESCRIPTION":
                aVar.f87209g = str2;
                break;
            case "DISCNUMBER":
                Integer numO4 = b.o1(str2);
                if (numO4 != null) {
                    aVar.f87195C = numO4;
                    break;
                }
                break;
            case "ALBUMARTIST":
                aVar.f87206d = str2;
                break;
            case "ARTIST":
                aVar.f87204b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f69366a.equals(aVar.f69366a) && this.f69367b.equals(aVar.f69367b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f69367b.hashCode() + C.a(527, 31, this.f69366a);
    }

    public final String toString() {
        return "VC: " + this.f69366a + "=" + this.f69367b;
    }
}
