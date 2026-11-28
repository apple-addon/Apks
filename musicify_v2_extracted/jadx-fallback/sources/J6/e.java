package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet<java.lang.String> f9180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> f9181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.r f9182c;

    public e() {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f9180a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f9181b = r0
            J6.r r0 = new J6.r
            r0.<init>()
            r1.f9182c = r0
            return
    }

    public final void a() {
            r1 = this;
            java.util.HashSet<java.lang.String> r0 = r1.f9180a
            r0.clear()
            java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> r0 = r1.f9181b
            r0.clear()
            J6.r r1 = r1.f9182c
            java.util.HashMap<java.lang.String, J6.r$a> r1 = r1.f9234a
            r1.clear()
            return
    }

    public final void b(java.lang.String r5, long r6, java.lang.String r8, com.apple.android.music.model.CollectionItemView r9) {
            r4 = this;
            java.lang.String r0 = "storeIDParam"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.HashSet<java.lang.String> r0 = r4.f9180a
            r0.size()
            r0.add(r5)
            if (r8 != 0) goto L10
            r8 = r5
        L10:
            r0.size()
            java.util.LinkedHashMap<java.lang.String, java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView>> r0 = r4.f9181b
            java.lang.Object r1 = r0.get(r8)
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L23
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L28
        L23:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
        L28:
            r1.size()
            boolean r2 = Gj.A.Q(r5)
            if (r2 != 0) goto L39
            java.lang.String r2 = "0"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L3d
        L39:
            java.lang.String r5 = java.lang.String.valueOf(r6)
        L3d:
            r1.put(r5, r9)
            r2 = 0
            int r9 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r9 <= 0) goto L4c
            r9 = 1
            J6.r r4 = r4.f9182c
            r4.b(r9, r5, r6)
        L4c:
            r1.size()
            r0.put(r8, r1)
            return
    }
}
