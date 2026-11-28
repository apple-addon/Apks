package p352r2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p352r2.f f74668b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p352r2.h f74669a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f74670a = 0;

        static {
                java.util.Locale r0 = new java.util.Locale
                java.lang.String r1 = "en"
                java.lang.String r2 = "XA"
                r0.<init>(r1, r2)
                java.util.Locale r0 = new java.util.Locale
                java.lang.String r1 = "ar"
                java.lang.String r2 = "XB"
                r0.<init>(r1, r2)
                return
        }
    }

    static {
            r0 = 0
            java.util.Locale[] r0 = new java.util.Locale[r0]
            android.os.LocaleList r1 = new android.os.LocaleList
            r1.<init>(r0)
            r2.f r0 = new r2.f
            r2.h r2 = new r2.h
            r2.<init>(r1)
            r0.<init>(r2)
            p352r2.f.f74668b = r0
            return
    }

    public f(p352r2.h r1) {
            r0 = this;
            r0.<init>()
            r0.f74669a = r1
            return
    }

    public static p352r2.f a(java.lang.String r5) {
            if (r5 == 0) goto L33
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L9
            goto L33
        L9:
            java.lang.String r0 = ","
            r1 = -1
            java.lang.String[] r5 = r5.split(r0, r1)
            int r0 = r5.length
            java.util.Locale[] r1 = new java.util.Locale[r0]
            r2 = 0
        L14:
            if (r2 >= r0) goto L23
            r3 = r5[r2]
            int r4 = r2.f.a.f74670a
            java.util.Locale r3 = java.util.Locale.forLanguageTag(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L14
        L23:
            android.os.LocaleList r5 = new android.os.LocaleList
            r5.<init>(r1)
            r2.f r0 = new r2.f
            r2.h r1 = new r2.h
            r1.<init>(r5)
            r0.<init>(r1)
            return r0
        L33:
            r2.f r5 = p352r2.f.f74668b
            return r5
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p352r2.f
            if (r0 == 0) goto L12
            r2.f r2 = (p352r2.f) r2
            r2.h r2 = r2.f74669a
            r2.h r1 = r1.f74669a
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            r2.h r0 = r0.f74669a
            android.os.LocaleList r0 = r0.f74671a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            r2.h r0 = r0.f74669a
            android.os.LocaleList r0 = r0.f74671a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
