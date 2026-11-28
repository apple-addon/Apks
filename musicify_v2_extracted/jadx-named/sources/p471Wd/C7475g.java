package p471Wd;

import java.util.Arrays;
import ke.C19920a;
import ne.C20854l;

/* JADX INFO: renamed from: Wd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C7475g implements C19920a.d {

    /* JADX INFO: renamed from: c */
    public static final C7475g f25337c;

    /* JADX INFO: renamed from: a */
    public final boolean f25338a;

    /* JADX INFO: renamed from: b */
    public final String f25339b;

    static {
        C7474f c7474f = new C7474f();
        c7474f.f25335a = Boolean.FALSE;
        f25337c = new C7475g(c7474f);
    }

    public C7475g(C7474f c7474f) {
        this.f25338a = c7474f.f25335a.booleanValue();
        this.f25339b = c7474f.f25336b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7475g)) {
            return false;
        }
        C7475g c7475g = (C7475g) obj;
        c7475g.getClass();
        return C20854l.m27418a(null, null) && this.f25338a == c7475g.f25338a && C20854l.m27418a(this.f25339b, c7475g.f25339b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f25338a), this.f25339b});
    }
}
