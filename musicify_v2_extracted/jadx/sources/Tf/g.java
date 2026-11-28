package Tf;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0226a f21490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C0226a f21491c;

        /* JADX INFO: renamed from: Tf.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0226a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Object f21492a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public C0226a f21493b;
        }

        public a(String str) {
            C0226a c0226a = new C0226a();
            this.f21490b = c0226a;
            this.f21491c = c0226a;
            this.f21489a = str;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f21489a);
            sb2.append('{');
            C0226a c0226a = this.f21490b.f21493b;
            String str = "";
            while (c0226a != null) {
                Object obj = c0226a.f21492a;
                sb2.append(str);
                if (obj == null || !obj.getClass().isArray()) {
                    sb2.append(obj);
                } else {
                    String strDeepToString = Arrays.deepToString(new Object[]{obj});
                    sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                }
                c0226a = c0226a.f21493b;
                str = ", ";
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static <T> T a(T t9, T t10) {
        if (t9 != null) {
            return t9;
        }
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
