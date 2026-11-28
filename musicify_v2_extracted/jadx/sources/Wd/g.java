package Wd;

import java.util.Arrays;
import p283ne.C5537l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class g implements ke.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f25002c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25004b;

    static {
        f fVar = new f();
        fVar.f25000a = Boolean.FALSE;
        f25002c = new g(fVar);
    }

    public g(f fVar) {
        this.f25003a = fVar.f25000a.booleanValue();
        this.f25004b = fVar.f25001b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.getClass();
        return C5537l.a(null, null) && this.f25003a == gVar.f25003a && C5537l.a(this.f25004b, gVar.f25004b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f25003a), this.f25004b});
    }
}
