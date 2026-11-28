package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements p312p1.g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f67860a;

    public V(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f67860a = r1
            return
    }

    @Override // p312p1.g1
    public final void a(java.lang.String r4) {
            r3 = this;
            android.content.Context r3 = r3.f67860a     // Catch: android.content.ActivityNotFoundException -> L11
            android.content.Intent r0 = new android.content.Intent     // Catch: android.content.ActivityNotFoundException -> L11
            java.lang.String r1 = "android.intent.action.VIEW"
            android.net.Uri r2 = android.net.Uri.parse(r4)     // Catch: android.content.ActivityNotFoundException -> L11
            r0.<init>(r1, r2)     // Catch: android.content.ActivityNotFoundException -> L11
            r3.startActivity(r0)     // Catch: android.content.ActivityNotFoundException -> L11
            return
        L11:
            r3 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Can't open "
            r2 = 46
            java.lang.String r4 = J3.J.c(r2, r1, r4)
            r0.<init>(r4, r3)
            throw r0
    }
}
