package Tf;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Tf.j<Character> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f21473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f21474b;

        public a(c cVar, c cVar2) {
            cVar.getClass();
            this.f21473a = cVar;
            cVar2.getClass();
            this.f21474b = cVar2;
        }

        @Override // Tf.j
        @Deprecated
        public final boolean apply(Character ch2) {
            return c(ch2.charValue());
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return this.f21473a.c(c10) && this.f21474b.c(c10);
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21473a);
            String strValueOf2 = String.valueOf(this.f21474b);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 19);
            sb2.append("CharMatcher.and(");
            sb2.append(strValueOf);
            sb2.append(", ");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f21475b = new b("CharMatcher.any()");

        @Override // Tf.c
        public final boolean c(char c10) {
            return true;
        }

        @Override // Tf.c.e, Tf.c
        public final c d() {
            return m.f21485b;
        }
    }

    /* JADX INFO: renamed from: Tf.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0225c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char[] f21476a;

        public C0225c(String str) {
            char[] charArray = str.toString().toCharArray();
            this.f21476a = charArray;
            Arrays.sort(charArray);
        }

        @Override // Tf.j
        @Deprecated
        public final boolean apply(Character ch2) {
            return c(ch2.charValue());
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return Arrays.binarySearch(this.f21476a, c10) >= 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c10 : this.f21476a) {
                sb2.append(c.a(c10));
            }
            sb2.append("\")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f21477b = new d("CharMatcher.ascii()");

        @Override // Tf.c
        public final boolean c(char c10) {
            return c10 <= 127;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends c {
        @Override // Tf.j
        @Deprecated
        public final boolean apply(Character ch2) {
            return c(ch2.charValue());
        }

        @Override // Tf.c
        public c d() {
            return new l(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21478a;

        public f(char c10) {
            this.f21478a = c10;
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return c10 == this.f21478a;
        }

        @Override // Tf.c.e, Tf.c
        public final c d() {
            return new h(this.f21478a);
        }

        public final String toString() {
            String strA = c.a(this.f21478a);
            StringBuilder sb2 = new StringBuilder(A.c.c(18, strA));
            sb2.append("CharMatcher.is('");
            sb2.append(strA);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final char f21480b;

        public g(char c10, char c11) {
            this.f21479a = c10;
            this.f21480b = c11;
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return c10 == this.f21479a || c10 == this.f21480b;
        }

        public final String toString() {
            String strA = c.a(this.f21479a);
            String strA2 = c.a(this.f21480b);
            StringBuilder sb2 = new StringBuilder(A.c.c(A.c.c(21, strA), strA2));
            sb2.append("CharMatcher.anyOf(\"");
            sb2.append(strA);
            sb2.append(strA2);
            sb2.append("\")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final char f21481a;

        public h(char c10) {
            this.f21481a = c10;
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return c10 != this.f21481a;
        }

        @Override // Tf.c.e, Tf.c
        public final c d() {
            return new f(this.f21481a);
        }

        public final String toString() {
            String strA = c.a(this.f21481a);
            StringBuilder sb2 = new StringBuilder(A.c.c(21, strA));
            sb2.append("CharMatcher.isNot('");
            sb2.append(strA);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f21482b = new i("CharMatcher.javaIsoControl()");

        @Override // Tf.c
        public final boolean c(char c10) {
            if (c10 > 31) {
                return c10 >= 127 && c10 <= 159;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class j extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21483a;

        public j(String str) {
            this.f21483a = str;
        }

        public final String toString() {
            return this.f21483a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f21484a;

        public k(c cVar) {
            cVar.getClass();
            this.f21484a = cVar;
        }

        @Override // Tf.j
        @Deprecated
        public final boolean apply(Character ch2) {
            return c(ch2.charValue());
        }

        @Override // Tf.c
        public final boolean c(char c10) {
            return !this.f21484a.c(c10);
        }

        @Override // Tf.c
        public final c d() {
            return this.f21484a;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21484a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 9);
            sb2.append(strValueOf);
            sb2.append(".negate()");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends k {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f21485b = new m("CharMatcher.none()");

        @Override // Tf.c
        public final boolean c(char c10) {
            return false;
        }

        @Override // Tf.c.e, Tf.c
        public final c d() {
            return b.f21475b;
        }
    }

    public static String a(char c10) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
            c10 = (char) (c10 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static c b(String str) {
        int length = str.length();
        if (length == 0) {
            return m.f21485b;
        }
        if (length != 1) {
            return length != 2 ? new C0225c(str) : new g(str.charAt(0), str.charAt(1));
        }
        return new f(str.charAt(0));
    }

    public abstract boolean c(char c10);

    public c d() {
        return new k(this);
    }
}
