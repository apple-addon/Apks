package p593d2;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p000A.C0002c;
import p000A.C0004e;
import p138G8.C1592m;
import p439V1.C7022d;
import p573c2.C10108b;
import p573c2.C10111e;
import p573c2.C10112f;

/* JADX INFO: renamed from: d2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18046o {

    /* JADX INFO: renamed from: f */
    public static int f58053f;

    /* JADX INFO: renamed from: a */
    public ArrayList<C10111e> f58054a;

    /* JADX INFO: renamed from: b */
    public int f58055b;

    /* JADX INFO: renamed from: c */
    public int f58056c;

    /* JADX INFO: renamed from: d */
    public ArrayList<a> f58057d;

    /* JADX INFO: renamed from: e */
    public int f58058e;

    /* JADX INFO: renamed from: d2.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    /* JADX INFO: renamed from: a */
    public final void m24056a(ArrayList<C18046o> arrayList) {
        int size = this.f58054a.size();
        if (this.f58058e != -1 && size > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                C18046o c18046o = arrayList.get(i10);
                if (this.f58058e == c18046o.f58055b) {
                    m24058c(this.f58056c, c18046o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m24057b(C7022d c7022d, int i10) {
        int iM9499n;
        int iM9499n2;
        ArrayList<C10111e> arrayList = this.f58054a;
        if (arrayList.size() == 0) {
            return 0;
        }
        C10112f c10112f = (C10112f) arrayList.get(0).f36988W;
        c7022d.m9518t();
        c10112f.mo14072f(c7022d, false);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList.get(i11).mo14072f(c7022d, false);
        }
        if (i10 == 0 && c10112f.f37044E0 > 0) {
            C10108b.m14500a(c10112f, c7022d, arrayList, 0);
        }
        if (i10 == 1 && c10112f.f37045F0 > 0) {
            C10108b.m14500a(c10112f, c7022d, arrayList, 1);
        }
        try {
            c7022d.m9514p();
        } catch (Exception e10) {
            System.err.println(e10.toString() + "\n" + Arrays.toString(e10.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f58057d = new ArrayList<>();
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            C10111e c10111e = arrayList.get(i12);
            a aVar = new a();
            new WeakReference(c10111e);
            C7022d.m9499n(c10111e.f36976K);
            C7022d.m9499n(c10111e.f36977L);
            C7022d.m9499n(c10111e.f36978M);
            C7022d.m9499n(c10111e.f36979N);
            C7022d.m9499n(c10111e.f36980O);
            this.f58057d.add(aVar);
        }
        if (i10 == 0) {
            iM9499n = C7022d.m9499n(c10112f.f36976K);
            iM9499n2 = C7022d.m9499n(c10112f.f36978M);
            c7022d.m9518t();
        } else {
            iM9499n = C7022d.m9499n(c10112f.f36977L);
            iM9499n2 = C7022d.m9499n(c10112f.f36979N);
            c7022d.m9518t();
        }
        return iM9499n2 - iM9499n;
    }

    /* JADX INFO: renamed from: c */
    public final void m24058c(int i10, C18046o c18046o) {
        for (C10111e c10111e : this.f58054a) {
            ArrayList<C10111e> arrayList = c18046o.f58054a;
            if (!arrayList.contains(c10111e)) {
                arrayList.add(c10111e);
            }
            int i11 = c18046o.f58055b;
            if (i10 == 0) {
                c10111e.f37031t0 = i11;
            } else {
                c10111e.f37033u0 = i11;
            }
        }
        this.f58058e = c18046o.f58055b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f58056c;
        if (i10 == 0) {
            str = "Horizontal";
        } else if (i10 == 1) {
            str = "Vertical";
        } else {
            str = i10 == 2 ? "Both" : "Unknown";
        }
        sb2.append(str);
        sb2.append(" [");
        String strM2677b = C1592m.m2677b(this.f58055b, "] <", sb2);
        for (C10111e c10111e : this.f58054a) {
            StringBuilder sbM32e = C0004e.m32e(strM2677b, " ");
            sbM32e.append(c10111e.f37015l0);
            strM2677b = sbM32e.toString();
        }
        return C0002c.m10d(strM2677b, " >");
    }
}
