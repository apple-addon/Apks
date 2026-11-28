package p798od;

import java.io.Serializable;

/* JADX INFO: renamed from: od.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21201s implements Serializable {

    /* JADX INFO: renamed from: od.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {
        @Override // p798od.C21201s.c
        /* JADX INFO: renamed from: e */
        public final String mo27960e(String str) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder((length >> 1) + length);
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                char lowerCase = Character.toLowerCase(cCharAt);
                if (lowerCase == cCharAt) {
                    if (i10 > 1) {
                        sb2.insert(sb2.length() - 1, '-');
                    }
                    i10 = 0;
                } else {
                    if (i10 == 0 && i11 > 0) {
                        sb2.append('-');
                    }
                    i10++;
                }
                sb2.append(lowerCase);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: od.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends c {
        @Override // p798od.C21201s.c
        /* JADX INFO: renamed from: e */
        public final String mo27960e(String str) {
            return str.toLowerCase();
        }
    }

    /* JADX INFO: renamed from: od.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c extends C21201s {
        @Override // p798od.C21201s
        /* JADX INFO: renamed from: a */
        public final String mo27956a(String str) {
            return mo27960e(str);
        }

        @Override // p798od.C21201s
        /* JADX INFO: renamed from: b */
        public final String mo27957b(String str) {
            return mo27960e(str);
        }

        @Override // p798od.C21201s
        /* JADX INFO: renamed from: c */
        public final String mo27958c(String str) {
            return mo27960e(str);
        }

        @Override // p798od.C21201s
        /* JADX INFO: renamed from: d */
        public final String mo27959d(String str) {
            return mo27960e(str);
        }

        /* JADX INFO: renamed from: e */
        public abstract String mo27960e(String str);
    }

    /* JADX INFO: renamed from: od.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {
        @Override // p798od.C21201s.c
        /* JADX INFO: renamed from: e */
        public final String mo27960e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(length * 2);
            int i10 = 0;
            boolean z10 = false;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (i11 > 0 || cCharAt != '_') {
                    if (Character.isUpperCase(cCharAt)) {
                        if (!z10 && i10 > 0 && sb2.charAt(i10 - 1) != '_') {
                            sb2.append('_');
                            i10++;
                        }
                        cCharAt = Character.toLowerCase(cCharAt);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb2.append(cCharAt);
                    i10++;
                }
            }
            return i10 > 0 ? sb2.toString() : str;
        }
    }

    /* JADX INFO: renamed from: od.s$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends c {
        @Override // p798od.C21201s.c
        /* JADX INFO: renamed from: e */
        public final String mo27960e(String str) {
            char cCharAt;
            char upperCase;
            if (str == null || str.length() == 0 || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(str);
            sb2.setCharAt(0, upperCase);
            return sb2.toString();
        }
    }

    static {
        new d();
        new e();
        new C21201s();
        new b();
        new a();
    }

    /* JADX INFO: renamed from: a */
    public String mo27956a(String str) {
        return str;
    }

    /* JADX INFO: renamed from: b */
    public String mo27957b(String str) {
        return str;
    }

    /* JADX INFO: renamed from: c */
    public String mo27958c(String str) {
        return str;
    }

    /* JADX INFO: renamed from: d */
    public String mo27959d(String str) {
        return str;
    }
}
