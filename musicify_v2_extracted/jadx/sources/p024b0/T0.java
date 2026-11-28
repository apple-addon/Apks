package p024b0;

import E1.C1057p;
import E1.C1058q;
import E1.C1060t;
import E1.C1061u;
import G1.c;
import I.W;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final T0 f34369g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f34371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f34374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f34375f;

    static {
        int i10 = 0;
        f34369g = new T0(i10, i10, i10, 127);
    }

    public T0(int i10, Boolean bool, int i11, int i12, Boolean bool2, c cVar) {
        this.f34370a = i10;
        this.f34371b = bool;
        this.f34372c = i11;
        this.f34373d = i12;
        this.f34374e = bool2;
        this.f34375f = cVar;
    }

    public final int a() {
        int i10 = this.f34373d;
        C1057p c1057p = new C1057p(i10);
        if (i10 == -1) {
            c1057p = null;
        }
        if (c1057p != null) {
            return c1057p.f3146a;
        }
        return 1;
    }

    public final boolean b() {
        return this.f34370a == -1 && this.f34371b == null && this.f34372c == 0 && this.f34373d == -1 && this.f34374e == null && this.f34375f == null;
    }

    public final C1058q c(boolean z10) {
        int i10 = this.f34370a;
        C1060t c1060t = new C1060t(i10);
        if (i10 == -1) {
            c1060t = null;
        }
        int i11 = c1060t != null ? c1060t.f3158a : 0;
        Boolean bool = this.f34371b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i12 = this.f34372c;
        C1061u c1061u = i12 != 0 ? new C1061u(i12) : null;
        int i13 = c1061u != null ? c1061u.f3159a : 1;
        int iA = a();
        c cVar = this.f34375f;
        if (cVar == null) {
            cVar = c.f4537c;
        }
        return new C1058q(z10, i11, zBooleanValue, i13, iA, cVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t9 = (T0) obj;
        if (this.f34370a != t9.f34370a || !l.c(this.f34371b, t9.f34371b)) {
            return false;
        }
        if (this.f34372c == t9.f34372c) {
            if (this.f34373d == t9.f34373d) {
                t9.getClass();
                return l.c(this.f34374e, t9.f34374e) && l.c(this.f34375f, t9.f34375f);
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f34370a) * 31;
        Boolean bool = this.f34371b;
        int iA = W.a(this.f34373d, W.a(this.f34372c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.f34374e;
        int iHashCode2 = (iA + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        c cVar = this.f34375f;
        return iHashCode2 + (cVar != null ? cVar.f4538a.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C1060t.a(this.f34370a)) + ", autoCorrectEnabled=" + this.f34371b + ", keyboardType=" + ((Object) C1061u.a(this.f34372c)) + ", imeAction=" + ((Object) C1057p.a(this.f34373d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.f34374e + ", hintLocales=" + this.f34375f + ')';
    }

    public /* synthetic */ T0(int i10, int i11, int i12, int i13) {
        this((i13 & 1) != 0 ? -1 : i10, (i13 & 2) != 0 ? null : Boolean.FALSE, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? -1 : i12, null, null);
    }
}
