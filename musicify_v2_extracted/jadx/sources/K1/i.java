package K1;

import H.C1151a;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f9875b = new i(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f9876c = new i(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f9877d = new i(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9878a;

    public i(int i10) {
        this.f9878a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.f9878a == ((i) obj).f9878a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9878a;
    }

    public final String toString() {
        int i10 = this.f9878a;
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
            return C1151a.f(new StringBuilder("TextDecoration["), Q1.a.b(arrayList, ", ", null, 62), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}
