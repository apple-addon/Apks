package Zg;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28528a;

    public m(String str) {
        this.f28528a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && kotlin.jvm.internal.l.c(this.f28528a, ((m) obj).f28528a);
    }

    public final int hashCode() {
        String str = this.f28528a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("FirebaseSessionsData(sessionId="), this.f28528a, ')');
    }
}
