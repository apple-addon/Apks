package I3;

/* JADX INFO: renamed from: I3.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1281b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f7017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f7018b;

    public void a() {
            r1 = this;
            r0 = 0
            r1.f7017a = r0
            r1.f7018b = r0
            return
    }

    public java.lang.String b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "string"
            java.lang.Object r1 = r2.f7018b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r2.f7017a
            android.content.res.Resources r2 = (android.content.res.Resources) r2
            int r3 = r2.getIdentifier(r3, r0, r1)
            if (r3 != 0) goto L12
            r2 = 0
            return r2
        L12:
            java.lang.String r2 = r2.getString(r3)
            return r2
    }
}
