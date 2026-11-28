package dj;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;

/* JADX INFO: renamed from: dj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18167f implements Comparable<C18167f> {

    /* JADX INFO: renamed from: a */
    public final String f58414a;

    /* JADX INFO: renamed from: b */
    public final boolean f58415b;

    public C18167f(String str, boolean z10) {
        if (str == null) {
            m24180a(0);
            throw null;
        }
        this.f58414a = str;
        this.f58415b = z10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24180a(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = AMSStableIdentifier.COLUMN_IDENTIFIER;
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: n */
    public static C18167f m24181n(String str) {
        if (str != null) {
            return str.startsWith("<") ? m24184q(str) : m24182o(str);
        }
        m24180a(9);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public static C18167f m24182o(String str) {
        if (str != null) {
            return new C18167f(str, false);
        }
        m24180a(5);
        throw null;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m24183p(String str) {
        if (str == null) {
            m24180a(6);
            throw null;
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static C18167f m24184q(String str) {
        if (str == null) {
            m24180a(8);
            throw null;
        }
        if (str.startsWith("<")) {
            return new C18167f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': ".concat(str));
    }

    @Override // java.lang.Comparable
    public final int compareTo(C18167f c18167f) {
        return this.f58414a.compareTo(c18167f.f58414a);
    }

    /* JADX INFO: renamed from: e */
    public final String m24185e() {
        String str = this.f58414a;
        if (str != null) {
            return str;
        }
        m24180a(1);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18167f)) {
            return false;
        }
        C18167f c18167f = (C18167f) obj;
        return this.f58415b == c18167f.f58415b && this.f58414a.equals(c18167f.f58414a);
    }

    /* JADX INFO: renamed from: g */
    public final String m24186g() {
        if (this.f58415b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM24185e = m24185e();
        if (strM24185e != null) {
            return strM24185e;
        }
        m24180a(2);
        throw null;
    }

    public final int hashCode() {
        return (this.f58414a.hashCode() * 31) + (this.f58415b ? 1 : 0);
    }

    public final String toString() {
        return this.f58414a;
    }
}
