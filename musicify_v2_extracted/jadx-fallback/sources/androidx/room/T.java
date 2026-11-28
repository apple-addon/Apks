package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends androidx.room.C2976j.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.C2976j f33717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ref.WeakReference<androidx.room.C2976j.a> f33718c;

    public T(androidx.room.C2976j r2, androidx.room.C2976j.a r3) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String[] r0 = r3.f33761a
            r1.<init>(r0)
            r1.f33717b = r2
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            r1.f33718c = r2
            return
    }

    @Override // androidx.room.C2976j.a
    public final void a(java.util.Set<java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "tables"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.ref.WeakReference<androidx.room.j$a> r0 = r1.f33718c
            java.lang.Object r0 = r0.get()
            androidx.room.j$a r0 = (androidx.room.C2976j.a) r0
            if (r0 != 0) goto L15
            androidx.room.j r2 = r1.f33717b
            r2.b(r1)
            return
        L15:
            r0.a(r2)
            return
    }
}
