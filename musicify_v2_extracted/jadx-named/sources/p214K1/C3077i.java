package p214K1;

import java.util.ArrayList;
import p150H.C1787a;
import p337Q1.C4719a;

/* JADX INFO: renamed from: K1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3077i {

    /* JADX INFO: renamed from: b */
    public static final C3077i f9987b = new C3077i(0);

    /* JADX INFO: renamed from: c */
    public static final C3077i f9988c = new C3077i(1);

    /* JADX INFO: renamed from: d */
    public static final C3077i f9989d = new C3077i(2);

    /* JADX INFO: renamed from: a */
    public final int f9990a;

    public C3077i(int i10) {
        this.f9990a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3077i) {
            return this.f9990a == ((C3077i) obj).f9990a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9990a;
    }

    public final String toString() {
        int i10 = this.f9990a;
        if (i10 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return C1787a.m3020f(new StringBuilder("TextDecoration["), C4719a.m7008b(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
