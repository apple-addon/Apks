package p445vi;

import kotlin.jvm.internal.l;
import p020ai.n;
import p503yi.e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f77887c = new r(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f77888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f77889b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77890a;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77890a = iArr;
        }
    }

    public r(s sVar, e0 e0Var) {
        String str;
        this.f77888a = sVar;
        this.f77889b = e0Var;
        if ((sVar == null) == (e0Var == null)) {
            return;
        }
        if (sVar == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + sVar + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f77888a == rVar.f77888a && l.c(this.f77889b, rVar.f77889b);
    }

    public final int hashCode() {
        s sVar = this.f77888a;
        int iHashCode = (sVar == null ? 0 : sVar.hashCode()) * 31;
        e0 e0Var = this.f77889b;
        return iHashCode + (e0Var != null ? e0Var.hashCode() : 0);
    }

    public final String toString() {
        s sVar = this.f77888a;
        int i10 = sVar == null ? -1 : a.f77890a[sVar.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        e0 e0Var = this.f77889b;
        if (i10 == 1) {
            return String.valueOf(e0Var);
        }
        if (i10 == 2) {
            return "in " + e0Var;
        }
        if (i10 != 3) {
            throw new n();
        }
        return "out " + e0Var;
    }
}
