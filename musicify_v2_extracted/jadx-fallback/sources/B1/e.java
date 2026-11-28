package B1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements B1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f783b;

    public e(java.lang.CharSequence r1, B1.d r2) {
            r0 = this;
            r0.<init>()
            r0.f782a = r1
            r0.f783b = r2
            return
    }

    @Override // B1.c
    public int a(int r4) {
            r3 = this;
        L0:
            java.lang.Object r0 = r3.f783b
            B1.d r0 = (B1.d) r0
            int r4 = r0.h(r4)
            r0 = -1
            if (r4 == r0) goto L21
            java.lang.Object r1 = r3.f782a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r2 = r1.length()
            if (r4 != r2) goto L16
            goto L21
        L16:
            char r0 = r1.charAt(r4)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r4
        L21:
            return r0
    }

    @Override // B1.c
    public int b(int r2) {
            r1 = this;
        L0:
            java.lang.Object r0 = r1.f783b
            B1.d r0 = (B1.d) r0
            int r2 = r0.i(r2)
            r0 = -1
            if (r2 != r0) goto Lc
            return r0
        Lc:
            java.lang.Object r0 = r1.f782a
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            char r0 = r0.charAt(r2)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r2
    }

    @Override // B1.c
    public int c(int r3) {
            r2 = this;
        L0:
            java.lang.Object r0 = r2.f783b
            B1.d r0 = (B1.d) r0
            int r3 = r0.h(r3)
            r0 = -1
            if (r3 != r0) goto Lc
            return r0
        Lc:
            int r0 = r3 + (-1)
            java.lang.Object r1 = r2.f782a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r0 = r1.charAt(r0)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r3
    }

    @Override // B1.c
    public int d(int r3) {
            r2 = this;
        L0:
            java.lang.Object r0 = r2.f783b
            B1.d r0 = (B1.d) r0
            int r3 = r0.i(r3)
            r0 = -1
            if (r3 == r0) goto L1e
            if (r3 == 0) goto L1e
            int r0 = r3 + (-1)
            java.lang.Object r1 = r2.f782a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            char r0 = r1.charAt(r0)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r3
        L1e:
            return r0
    }

    public void e(android.os.Bundle r4) {
            r3 = this;
            java.util.Locale r0 = java.util.Locale.US
            java.util.Objects.toString(r4)
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)
            java.lang.String r0 = "name"
            java.lang.String r0 = r4.getString(r0)
            if (r0 == 0) goto L3d
            java.lang.String r1 = "params"
            android.os.Bundle r4 = r4.getBundle(r1)
            if (r4 != 0) goto L20
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
        L20:
            java.lang.String r1 = "_o"
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r2 = "clx"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L33
            java.lang.Object r3 = r3.f782a
            tg.c r3 = (p405tg.c) r3
            goto L37
        L33:
            java.lang.Object r3 = r3.f783b
            tg.d r3 = (p405tg.d) r3
        L37:
            if (r3 != 0) goto L3a
            goto L3d
        L3a:
            r3.b(r0, r4)
        L3d:
            return
    }
}
