package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends java.lang.ClassLoader {
    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.lang.ClassLoader
    public final java.lang.Class loadClass(java.lang.String r2, boolean r3) throws java.lang.ClassNotFoundException {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.iid.MessengerCompat"
            boolean r0 = java.util.Objects.equals(r2, r0)
            if (r0 == 0) goto L11
            java.lang.String r1 = "CloudMessengerCompat"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)
            java.lang.Class<ie.l> r1 = p186ie.l.class
            return r1
        L11:
            java.lang.Class r1 = super.loadClass(r2, r3)
            return r1
    }
}
