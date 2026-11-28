package Y1;

import A6.m;
import F9.j;
import H.C1151a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<c> f26592e;

    public b(char[] cArr) {
        super(cArr);
        this.f26592e = new ArrayList<>();
    }

    public final c A(int i10) throws g {
        if (i10 < 0 || i10 >= this.f26592e.size()) {
            throw new g(F9.c.a(i10, "no element at index "), this);
        }
        return this.f26592e.get(i10);
    }

    public final c B(String str) throws g {
        Iterator<c> it = this.f26592e.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f().equals(str)) {
                if (dVar.f26592e.size() > 0) {
                    return dVar.f26592e.get(0);
                }
                return null;
            }
        }
        throw new g(j.c("no element for key <", str, ">"), this);
    }

    public final float D(int i10) throws g {
        c cVarA = A(i10);
        if (cVarA != null) {
            return cVarA.g();
        }
        throw new g(F9.c.a(i10, "no float at index "), this);
    }

    public final float E(String str) throws g {
        c cVarB = B(str);
        if (cVarB != null) {
            return cVarB.g();
        }
        StringBuilder sbH = C1151a.h("no float found for key <", str, ">, found [");
        sbH.append(cVarB.q());
        sbH.append("] : ");
        sbH.append(cVarB);
        throw new g(sbH.toString(), this);
    }

    public final int F(int i10) throws g {
        c cVarA = A(i10);
        if (cVarA != null) {
            return cVarA.n();
        }
        throw new g(F9.c.a(i10, "no int at index "), this);
    }

    public final c H(int i10) {
        if (i10 < 0 || i10 >= this.f26592e.size()) {
            return null;
        }
        return this.f26592e.get(i10);
    }

    public final c I(String str) {
        Iterator<c> it = this.f26592e.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f().equals(str)) {
                if (dVar.f26592e.size() <= 0) {
                    break;
                }
                return dVar.f26592e.get(0);
            }
        }
        return null;
    }

    public final String J(int i10) throws g {
        c cVarA = A(i10);
        if (cVarA instanceof h) {
            return cVarA.f();
        }
        throw new g(F9.c.a(i10, "no string at index "), this);
    }

    public final String K(String str) throws g {
        c cVarB = B(str);
        if (cVarB instanceof h) {
            return cVarB.f();
        }
        StringBuilder sbB = m.b("no string found for key <", str, ">, found [", cVarB != null ? cVarB.q() : null, "] : ");
        sbB.append(cVarB);
        throw new g(sbB.toString(), this);
    }

    public final String M(String str) {
        c cVarI = I(str);
        if (cVarI instanceof h) {
            return cVarI.f();
        }
        return null;
    }

    public final boolean N(String str) {
        for (c cVar : this.f26592e) {
            if ((cVar instanceof d) && ((d) cVar).f().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList<String> O() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (c cVar : this.f26592e) {
            if (cVar instanceof d) {
                arrayList.add(((d) cVar).f());
            }
        }
        return arrayList;
    }

    public final void P(String str, c cVar) {
        Iterator<c> it = this.f26592e.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f().equals(str)) {
                if (dVar.f26592e.size() > 0) {
                    dVar.f26592e.set(0, cVar);
                    return;
                } else {
                    dVar.f26592e.add(cVar);
                    return;
                }
            }
        }
        d dVar2 = new d(str.toCharArray());
        dVar2.f26594b = 0L;
        dVar2.r(str.length() - 1);
        if (dVar2.f26592e.size() > 0) {
            dVar2.f26592e.set(0, cVar);
        } else {
            dVar2.f26592e.add(cVar);
        }
        this.f26592e.add(dVar2);
    }

    public final void Q(String str, float f10) {
        P(str, new e(f10));
    }

    public final void R(String str, String str2) {
        h hVar = new h(str2.toCharArray());
        hVar.f26594b = 0L;
        hVar.r(str2.length() - 1);
        P(str, hVar);
    }

    @Override // Y1.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f26592e.equals(((b) obj).f26592e);
        }
        return false;
    }

    @Override // Y1.c
    public int hashCode() {
        return Objects.hash(this.f26592e, Integer.valueOf(super.hashCode()));
    }

    public final void s(c cVar) {
        this.f26592e.add(cVar);
    }

    @Override // Y1.c
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (c cVar : this.f26592e) {
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(cVar);
        }
        return super.toString() + " = <" + ((Object) sb2) + " >";
    }

    @Override // Y1.c
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b clone() {
        b bVar = (b) super.clone();
        ArrayList<c> arrayList = new ArrayList<>(this.f26592e.size());
        Iterator<c> it = this.f26592e.iterator();
        while (it.hasNext()) {
            c cVarClone = it.next().clone();
            cVarClone.f26596d = bVar;
            arrayList.add(cVarClone);
        }
        bVar.f26592e = arrayList;
        return bVar;
    }
}
