package p283ne;

import java.util.Arrays;
import p227ke.a;

/* JADX INFO: renamed from: ne.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5542q implements a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C5542q f66044b = new C5542q(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66045a;

    public /* synthetic */ C5542q(String str) {
        this.f66045a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5542q) {
            return C5537l.a(this.f66045a, ((C5542q) obj).f66045a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f66045a});
    }
}
