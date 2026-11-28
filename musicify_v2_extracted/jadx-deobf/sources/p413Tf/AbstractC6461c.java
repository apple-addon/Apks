package p413Tf;

import java.util.Arrays;
import p000A.C0002c;

/* JADX INFO: renamed from: Tf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6461c implements InterfaceC6468j<Character> {

    /* JADX INFO: renamed from: Tf.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6461c {

        /* JADX INFO: renamed from: a */
        public final AbstractC6461c f21739a;

        /* JADX INFO: renamed from: b */
        public final AbstractC6461c f21740b;

        public a(AbstractC6461c abstractC6461c, AbstractC6461c abstractC6461c2) {
            abstractC6461c.getClass();
            this.f21739a = abstractC6461c;
            abstractC6461c2.getClass();
            this.f21740b = abstractC6461c2;
        }

        @Override // p413Tf.InterfaceC6468j
        @Deprecated
        public final boolean apply(Character ch2) {
            return mo8694c(ch2.charValue());
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return this.f21739a.mo8694c(c10) && this.f21740b.mo8694c(c10);
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21739a);
            String strValueOf2 = String.valueOf(this.f21740b);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 19);
            sb2.append("CharMatcher.and(");
            sb2.append(strValueOf);
            sb2.append(", ");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends j {

        /* JADX INFO: renamed from: b */
        public static final b f21741b = new b("CharMatcher.any()");

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return true;
        }

        @Override // p413Tf.AbstractC6461c.e, p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public final AbstractC6461c mo8695d() {
            return m.f21751b;
        }
    }

    /* JADX INFO: renamed from: Tf.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6461c {

        /* JADX INFO: renamed from: a */
        public final char[] f21742a;

        public c(String str) {
            char[] charArray = str.toString().toCharArray();
            this.f21742a = charArray;
            Arrays.sort(charArray);
        }

        @Override // p413Tf.InterfaceC6468j
        @Deprecated
        public final boolean apply(Character ch2) {
            return mo8694c(ch2.charValue());
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return Arrays.binarySearch(this.f21742a, c10) >= 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c10 : this.f21742a) {
                sb2.append(AbstractC6461c.m8692a(c10));
            }
            sb2.append("\")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends j {

        /* JADX INFO: renamed from: b */
        public static final d f21743b = new d("CharMatcher.ascii()");

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return c10 <= 127;
        }
    }

    /* JADX INFO: renamed from: Tf.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC6461c {
        @Override // p413Tf.InterfaceC6468j
        @Deprecated
        public final boolean apply(Character ch2) {
            return mo8694c(ch2.charValue());
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public AbstractC6461c mo8695d() {
            return new l(this);
        }
    }

    /* JADX INFO: renamed from: Tf.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends e {

        /* JADX INFO: renamed from: a */
        public final char f21744a;

        public f(char c10) {
            this.f21744a = c10;
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return c10 == this.f21744a;
        }

        @Override // p413Tf.AbstractC6461c.e, p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public final AbstractC6461c mo8695d() {
            return new h(this.f21744a);
        }

        public final String toString() {
            String strM8692a = AbstractC6461c.m8692a(this.f21744a);
            StringBuilder sb2 = new StringBuilder(C0002c.m9c(18, strM8692a));
            sb2.append("CharMatcher.is('");
            sb2.append(strM8692a);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends e {

        /* JADX INFO: renamed from: a */
        public final char f21745a;

        /* JADX INFO: renamed from: b */
        public final char f21746b;

        public g(char c10, char c11) {
            this.f21745a = c10;
            this.f21746b = c11;
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return c10 == this.f21745a || c10 == this.f21746b;
        }

        public final String toString() {
            String strM8692a = AbstractC6461c.m8692a(this.f21745a);
            String strM8692a2 = AbstractC6461c.m8692a(this.f21746b);
            StringBuilder sb2 = new StringBuilder(C0002c.m9c(C0002c.m9c(21, strM8692a), strM8692a2));
            sb2.append("CharMatcher.anyOf(\"");
            sb2.append(strM8692a);
            sb2.append(strM8692a2);
            sb2.append("\")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends e {

        /* JADX INFO: renamed from: a */
        public final char f21747a;

        public h(char c10) {
            this.f21747a = c10;
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return c10 != this.f21747a;
        }

        @Override // p413Tf.AbstractC6461c.e, p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public final AbstractC6461c mo8695d() {
            return new f(this.f21747a);
        }

        public final String toString() {
            String strM8692a = AbstractC6461c.m8692a(this.f21747a);
            StringBuilder sb2 = new StringBuilder(C0002c.m9c(21, strM8692a));
            sb2.append("CharMatcher.isNot('");
            sb2.append(strM8692a);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends j {

        /* JADX INFO: renamed from: b */
        public static final i f21748b = new i("CharMatcher.javaIsoControl()");

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            if (c10 > 31) {
                return c10 >= 127 && c10 <= 159;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: Tf.c$j */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class j extends e {

        /* JADX INFO: renamed from: a */
        public final String f21749a;

        public j(String str) {
            this.f21749a = str;
        }

        public final String toString() {
            return this.f21749a;
        }
    }

    /* JADX INFO: renamed from: Tf.c$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC6461c {

        /* JADX INFO: renamed from: a */
        public final AbstractC6461c f21750a;

        public k(AbstractC6461c abstractC6461c) {
            abstractC6461c.getClass();
            this.f21750a = abstractC6461c;
        }

        @Override // p413Tf.InterfaceC6468j
        @Deprecated
        public final boolean apply(Character ch2) {
            return mo8694c(ch2.charValue());
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return !this.f21750a.mo8694c(c10);
        }

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public final AbstractC6461c mo8695d() {
            return this.f21750a;
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21750a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 9);
            sb2.append(strValueOf);
            sb2.append(".negate()");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.c$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends k {
    }

    /* JADX INFO: renamed from: Tf.c$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends j {

        /* JADX INFO: renamed from: b */
        public static final m f21751b = new m("CharMatcher.none()");

        @Override // p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: c */
        public final boolean mo8694c(char c10) {
            return false;
        }

        @Override // p413Tf.AbstractC6461c.e, p413Tf.AbstractC6461c
        /* JADX INFO: renamed from: d */
        public final AbstractC6461c mo8695d() {
            return b.f21741b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m8692a(char c10) {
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

    /* JADX INFO: renamed from: b */
    public static AbstractC6461c m8693b(String str) {
        int length = str.length();
        if (length == 0) {
            return m.f21751b;
        }
        if (length != 1) {
            return length != 2 ? new c(str) : new g(str.charAt(0), str.charAt(1));
        }
        return new f(str.charAt(0));
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo8694c(char c10);

    /* JADX INFO: renamed from: d */
    public AbstractC6461c mo8695d() {
        return new k(this);
    }
}
