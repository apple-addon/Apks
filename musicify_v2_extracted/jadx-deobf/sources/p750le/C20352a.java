package p750le;

import java.util.Arrays;
import ke.C19920a;
import ke.C19920a.d;
import ne.C20854l;

/* JADX INFO: renamed from: le.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20352a<O extends C19920a.d> {

    /* JADX INFO: renamed from: a */
    public final int f66025a;

    /* JADX INFO: renamed from: b */
    public final C19920a f66026b;

    /* JADX INFO: renamed from: c */
    public final C19920a.d f66027c;

    /* JADX INFO: renamed from: d */
    public final String f66028d;

    public C20352a(C19920a c19920a, C19920a.d dVar, String str) {
        this.f66026b = c19920a;
        this.f66027c = dVar;
        this.f66028d = str;
        this.f66025a = Arrays.hashCode(new Object[]{c19920a, dVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C20352a)) {
            return false;
        }
        C20352a c20352a = (C20352a) obj;
        return C20854l.m27418a(this.f66026b, c20352a.f66026b) && C20854l.m27418a(this.f66027c, c20352a.f66027c) && C20854l.m27418a(this.f66028d, c20352a.f66028d);
    }

    public final int hashCode() {
        return this.f66025a;
    }
}
