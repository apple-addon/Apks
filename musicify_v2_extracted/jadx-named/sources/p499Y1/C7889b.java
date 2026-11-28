package p499Y1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import p006A6.C0087m;
import p118F9.C1357c;
import p118F9.C1364j;
import p150H.C1787a;

/* JADX INFO: renamed from: Y1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C7889b extends C7890c {

    /* JADX INFO: renamed from: e */
    public ArrayList<C7890c> f26950e;

    public C7889b(char[] cArr) {
        super(cArr);
        this.f26950e = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    public final C7890c m10342A(int i10) throws C7894g {
        if (i10 < 0 || i10 >= this.f26950e.size()) {
            throw new C7894g(C1357c.m2282a(i10, "no element at index "), this);
        }
        return this.f26950e.get(i10);
    }

    /* JADX INFO: renamed from: B */
    public final C7890c m10343B(String str) throws C7894g {
        Iterator<C7890c> it = this.f26950e.iterator();
        while (it.hasNext()) {
            C7891d c7891d = (C7891d) it.next();
            if (c7891d.m10360f().equals(str)) {
                if (c7891d.f26950e.size() > 0) {
                    return c7891d.f26950e.get(0);
                }
                return null;
            }
        }
        throw new C7894g(C1364j.m2297c("no element for key <", str, ">"), this);
    }

    /* JADX INFO: renamed from: D */
    public final float m10344D(int i10) throws C7894g {
        C7890c c7890cM10342A = m10342A(i10);
        if (c7890cM10342A != null) {
            return c7890cM10342A.mo10361g();
        }
        throw new C7894g(C1357c.m2282a(i10, "no float at index "), this);
    }

    /* JADX INFO: renamed from: E */
    public final float m10345E(String str) throws C7894g {
        C7890c c7890cM10343B = m10343B(str);
        if (c7890cM10343B != null) {
            return c7890cM10343B.mo10361g();
        }
        StringBuilder sbM3022h = C1787a.m3022h("no float found for key <", str, ">, found [");
        sbM3022h.append(c7890cM10343B.m10363q());
        sbM3022h.append("] : ");
        sbM3022h.append(c7890cM10343B);
        throw new C7894g(sbM3022h.toString(), this);
    }

    /* JADX INFO: renamed from: F */
    public final int m10346F(int i10) throws C7894g {
        C7890c c7890cM10342A = m10342A(i10);
        if (c7890cM10342A != null) {
            return c7890cM10342A.mo10362n();
        }
        throw new C7894g(C1357c.m2282a(i10, "no int at index "), this);
    }

    /* JADX INFO: renamed from: H */
    public final C7890c m10347H(int i10) {
        if (i10 < 0 || i10 >= this.f26950e.size()) {
            return null;
        }
        return this.f26950e.get(i10);
    }

    /* JADX INFO: renamed from: I */
    public final C7890c m10348I(String str) {
        Iterator<C7890c> it = this.f26950e.iterator();
        while (it.hasNext()) {
            C7891d c7891d = (C7891d) it.next();
            if (c7891d.m10360f().equals(str)) {
                if (c7891d.f26950e.size() <= 0) {
                    break;
                }
                return c7891d.f26950e.get(0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final String m10349J(int i10) throws C7894g {
        C7890c c7890cM10342A = m10342A(i10);
        if (c7890cM10342A instanceof C7895h) {
            return c7890cM10342A.m10360f();
        }
        throw new C7894g(C1357c.m2282a(i10, "no string at index "), this);
    }

    /* JADX INFO: renamed from: K */
    public final String m10350K(String str) throws C7894g {
        C7890c c7890cM10343B = m10343B(str);
        if (c7890cM10343B instanceof C7895h) {
            return c7890cM10343B.m10360f();
        }
        StringBuilder sbM226b = C0087m.m226b("no string found for key <", str, ">, found [", c7890cM10343B != null ? c7890cM10343B.m10363q() : null, "] : ");
        sbM226b.append(c7890cM10343B);
        throw new C7894g(sbM226b.toString(), this);
    }

    /* JADX INFO: renamed from: M */
    public final String m10351M(String str) {
        C7890c c7890cM10348I = m10348I(str);
        if (c7890cM10348I instanceof C7895h) {
            return c7890cM10348I.m10360f();
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m10352N(String str) {
        for (C7890c c7890c : this.f26950e) {
            if ((c7890c instanceof C7891d) && ((C7891d) c7890c).m10360f().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    public final ArrayList<String> m10353O() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (C7890c c7890c : this.f26950e) {
            if (c7890c instanceof C7891d) {
                arrayList.add(((C7891d) c7890c).m10360f());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public final void m10354P(String str, C7890c c7890c) {
        Iterator<C7890c> it = this.f26950e.iterator();
        while (it.hasNext()) {
            C7891d c7891d = (C7891d) it.next();
            if (c7891d.m10360f().equals(str)) {
                if (c7891d.f26950e.size() > 0) {
                    c7891d.f26950e.set(0, c7890c);
                    return;
                } else {
                    c7891d.f26950e.add(c7890c);
                    return;
                }
            }
        }
        C7891d c7891d2 = new C7891d(str.toCharArray());
        c7891d2.f26952b = 0L;
        c7891d2.m10364r(str.length() - 1);
        if (c7891d2.f26950e.size() > 0) {
            c7891d2.f26950e.set(0, c7890c);
        } else {
            c7891d2.f26950e.add(c7890c);
        }
        this.f26950e.add(c7891d2);
    }

    /* JADX INFO: renamed from: Q */
    public final void m10355Q(String str, float f10) {
        m10354P(str, new C7892e(f10));
    }

    /* JADX INFO: renamed from: R */
    public final void m10356R(String str, String str2) {
        C7895h c7895h = new C7895h(str2.toCharArray());
        c7895h.f26952b = 0L;
        c7895h.m10364r(str2.length() - 1);
        m10354P(str, c7895h);
    }

    @Override // p499Y1.C7890c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7889b) {
            return this.f26950e.equals(((C7889b) obj).f26950e);
        }
        return false;
    }

    @Override // p499Y1.C7890c
    public int hashCode() {
        return Objects.hash(this.f26950e, Integer.valueOf(super.hashCode()));
    }

    /* JADX INFO: renamed from: s */
    public final void m10358s(C7890c c7890c) {
        this.f26950e.add(c7890c);
    }

    @Override // p499Y1.C7890c
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (C7890c c7890c : this.f26950e) {
            if (sb2.length() > 0) {
                sb2.append("; ");
            }
            sb2.append(c7890c);
        }
        return super.toString() + " = <" + ((Object) sb2) + " >";
    }

    @Override // p499Y1.C7890c
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C7889b clone() {
        C7889b c7889b = (C7889b) super.clone();
        ArrayList<C7890c> arrayList = new ArrayList<>(this.f26950e.size());
        Iterator<C7890c> it = this.f26950e.iterator();
        while (it.hasNext()) {
            C7890c c7890cMo10357e = it.next().clone();
            c7890cMo10357e.f26954d = c7889b;
            arrayList.add(c7890cMo10357e);
        }
        c7889b.f26950e = arrayList;
        return c7889b;
    }
}
