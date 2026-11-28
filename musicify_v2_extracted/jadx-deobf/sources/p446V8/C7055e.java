package p446V8;

import p195J3.C2446B;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: V8.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7055e {

    /* JADX INFO: renamed from: a */
    public String f23823a;

    /* JADX INFO: renamed from: b */
    public String f23824b;

    /* JADX INFO: renamed from: c */
    public EnumC19326a f23825c;

    public final boolean equals(Object obj) {
        EnumC19326a enumC19326a;
        if (!(obj instanceof C7055e)) {
            return false;
        }
        C7055e c7055e = (C7055e) obj;
        EnumC19326a enumC19326a2 = c7055e.f23825c;
        return c7055e.f23824b.equals(this.f23824b) && ((enumC19326a2 == null || (enumC19326a = this.f23825c) == null) ? true : enumC19326a2.equals(enumC19326a));
    }

    public final int hashCode() {
        return this.f23824b.hashCode();
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("ThumbnailModel{requestedURL="), this.f23823a, "}");
    }
}
