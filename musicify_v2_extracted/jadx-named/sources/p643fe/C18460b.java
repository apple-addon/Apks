package p643fe;

import java.util.Arrays;

/* JADX INFO: renamed from: fe.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18460b {

    /* JADX INFO: renamed from: a */
    public int f59663a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18460b)) {
            return false;
        }
        C18460b c18460b = (C18460b) obj;
        c18460b.getClass();
        return this.f59663a == c18460b.f59663a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{0, Integer.valueOf(this.f59663a), 0, 0, 0, Boolean.FALSE});
    }
}
