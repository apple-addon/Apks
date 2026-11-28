package p413Tf;

import java.util.Arrays;

/* JADX INFO: renamed from: Tf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6465g {

    /* JADX INFO: renamed from: Tf.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f21755a;

        /* JADX INFO: renamed from: b */
        public final C26037a f21756b;

        /* JADX INFO: renamed from: c */
        public C26037a f21757c;

        /* JADX INFO: renamed from: Tf.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26037a {

            /* JADX INFO: renamed from: a */
            public Object f21758a;

            /* JADX INFO: renamed from: b */
            public C26037a f21759b;
        }

        public a(String str) {
            C26037a c26037a = new C26037a();
            this.f21756b = c26037a;
            this.f21757c = c26037a;
            this.f21755a = str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f21755a);
            sb2.append('{');
            C26037a c26037a = this.f21756b.f21759b;
            String str = "";
            while (c26037a != null) {
                Object obj = c26037a.f21758a;
                sb2.append(str);
                if (obj == null || !obj.getClass().isArray()) {
                    sb2.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                c26037a = c26037a.f21759b;
                str = ", ";
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m8699a(T t9, T t10) {
        if (t9 != null) {
            return t9;
        }
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
