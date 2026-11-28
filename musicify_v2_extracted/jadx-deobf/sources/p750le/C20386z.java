package p750le;

import java.util.Arrays;
import je.C19514d;
import ne.C20854l;

/* JADX INFO: renamed from: le.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20386z {

    /* JADX INFO: renamed from: a */
    public final C20352a f66116a;

    /* JADX INFO: renamed from: b */
    public final C19514d f66117b;

    public /* synthetic */ C20386z(C20352a c20352a, C19514d c19514d) {
        this.f66116a = c20352a;
        this.f66117b = c19514d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C20386z) {
            C20386z c20386z = (C20386z) obj;
            if (C20854l.m27418a(this.f66116a, c20386z.f66116a) && C20854l.m27418a(this.f66117b, c20386z.f66117b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f66116a, this.f66117b});
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        aVar.m27419a(this.f66116a, "key");
        aVar.m27419a(this.f66117b, "feature");
        return aVar.toString();
    }
}
