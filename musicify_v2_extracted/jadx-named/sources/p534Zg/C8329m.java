package p534Zg;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: Zg.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8329m {

    /* JADX INFO: renamed from: a */
    public final String f28935a;

    public C8329m(String str) {
        this.f28935a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8329m) && C19981l.m26521c(this.f28935a, ((C8329m) obj).f28935a);
    }

    public final int hashCode() {
        String str = this.f28935a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("FirebaseSessionsData(sessionId="), this.f28935a, ')');
    }
}
