package p206Je;

import java.util.Arrays;
import p195J3.C2446B;

/* JADX INFO: renamed from: Je.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2880O extends AbstractC2881P {

    /* JADX INFO: renamed from: a */
    public final String f9457a;

    public C2880O(String str) {
        this.f9457a = str;
    }

    @Override // p206Je.AbstractC2881P
    /* JADX INFO: renamed from: a */
    public final int mo4726a() {
        return 3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC2881P abstractC2881P = (AbstractC2881P) obj;
        if (3 != abstractC2881P.mo4726a()) {
            return 3 - abstractC2881P.mo4726a();
        }
        String str = ((C2880O) abstractC2881P).f9457a;
        int length = str.length();
        String str2 = this.f9457a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2880O.class == obj.getClass()) {
            return this.f9457a.equals(((C2880O) obj).f9457a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.f9457a});
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("\""), this.f9457a, "\"");
    }
}
