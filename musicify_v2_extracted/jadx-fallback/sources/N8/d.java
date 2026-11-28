package N8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.C1093a f13252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f13253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.ArrayList f13254c;

    public d() {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.f13252a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f13253b = r0
            return
    }

    public static void n(N8.c r4) {
            if (r4 != 0) goto L3
            goto L3a
        L3:
            java.util.List<java.util.Map<java.lang.String, java.lang.Long>> r4 = r4.f13222k
            if (r4 == 0) goto L3a
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L3a
            r0 = 1
            java.lang.Object r4 = J3.C1366x.b(r0, r4)
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r0 = "s"
            java.lang.Object r0 = r4.get(r0)
            boolean r1 = r0 instanceof java.lang.Long
            r2 = 0
            if (r1 == 0) goto L27
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            goto L28
        L27:
            r0 = r2
        L28:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L3a
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r1 = "d"
            r4.put(r1, r0)
        L3a:
            return
    }

    public final void a(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f13253b
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto Lb
            r1.add(r2)
        Lb:
            return
    }

    public final void b(java.lang.String r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f13254c
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f13254c = r0
        Lb:
            java.util.ArrayList r1 = r1.f13254c
            r1.add(r2)
            return
    }

    public java.util.ArrayList c() {
            r0 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    public final N8.c d(com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3) {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            if (r3 == 0) goto L1a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.getId()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            goto L1e
        L1a:
            java.lang.String r2 = r2.getId()
        L1e:
            N8.c r1 = r1.e(r2)
            return r1
    }

    public final N8.c e(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L16
            java.lang.String r0 = r2.trim()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            goto L16
        Ld:
            F.a r1 = r1.f13252a
            java.lang.Object r1 = r1.get(r2)
            N8.c r1 = (N8.c) r1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public java.util.ArrayList f() {
            r1 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            F.a r1 = r1.f13252a
            java.util.Collection r1 = r1.values()
            r0.addAll(r1)
            return r0
    }

    public final void g(int r7, int r8, int r9, java.lang.String r10, java.lang.String r11) {
            r6 = this;
            if (r10 != 0) goto L3
            goto L68
        L3:
            F.a r6 = r6.f13252a
            boolean r0 = r6.containsKey(r10)
            if (r0 != 0) goto L68
            long r0 = java.lang.System.currentTimeMillis()
            boolean r2 = r6.containsKey(r11)
            r3 = 0
            if (r2 == 0) goto L1f
            java.lang.Object r11 = r6.get(r11)
            N8.c r11 = (N8.c) r11
            int r11 = r11.f13213b
            goto L20
        L1f:
            r11 = r3
        L20:
            r2 = 37
            if (r9 != r2) goto L26
            java.lang.String r10 = "Profile_0"
        L26:
            N8.c r2 = new N8.c
            int r4 = r6.f3590c
            int r4 = r4 + 1
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r2.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r2.f13217f = r5
            r2.f13212a = r10
            r2.f13213b = r4
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r2.f13214c = r8
            r2.f13216e = r7
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            r5.add(r7)
            N8.c$c r7 = N8.c.Companion
            r7.getClass()
            java.lang.String r7 = N8.c.C0128c.a(r9)
            r2.f13215d = r7
            r2.f13218g = r11
            r7 = 0
            r2.f13220i = r7
            r2.f13221j = r7
            r2.f13219h = r7
            r2.f13229s = r3
            r2.f13228r = r3
            r6.put(r10, r2)
        L68:
            return
    }

    public final void h(N8.c r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = r5.f13212a
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "hint"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Lf
            java.lang.String r0 = r5.f13224n
        Lf:
            F.a r4 = r4.f13252a
            boolean r1 = r4.containsKey(r0)
            if (r1 != 0) goto L45
            long r1 = java.lang.System.currentTimeMillis()
            boolean r3 = r4.containsKey(r6)
            if (r3 == 0) goto L2e
            java.lang.Object r6 = r4.get(r6)
            N8.c r6 = (N8.c) r6
            int r6 = r6.f13213b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L2f
        L2e:
            r6 = 0
        L2f:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.util.List<java.lang.Long> r2 = r5.f13217f
            r2.add(r1)
            if (r6 == 0) goto L3c
            r5.f13218g = r6
        L3c:
            int r6 = r4.f3590c
            int r6 = r6 + 1
            r5.f13213b = r6
            r4.put(r0, r5)
        L45:
            return
    }

    public final void i(com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L23
        L3:
            if (r3 == 0) goto L19
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.getId()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
            goto L1d
        L19:
            java.lang.String r2 = r2.getId()
        L1d:
            N8.c r1 = r1.e(r2)
            if (r1 != 0) goto L24
        L23:
            return
        L24:
            n(r1)
            return
    }

    public final void j(java.lang.String r1) {
            r0 = this;
            if (r1 != 0) goto L3
            goto L9
        L3:
            N8.c r0 = r0.e(r1)
            if (r0 != 0) goto La
        L9:
            return
        La:
            n(r0)
            return
    }

    public final void k(N8.c r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = r4.f13212a
            if (r0 != 0) goto L5
            return
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            F.a r3 = r3.f13252a
            boolean r2 = r3.containsKey(r5)
            if (r2 == 0) goto L21
            java.lang.Object r2 = r3.get(r5)
            N8.c r2 = (N8.c) r2
            java.util.Objects.requireNonNull(r2)
            int r2 = r2.f13213b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L22
        L21:
            r2 = 0
        L22:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.util.List<java.lang.Long> r1 = r4.f13217f
            r1.add(r0)
            if (r2 == 0) goto L2f
            r4.f13218g = r2
        L2f:
            if (r5 == 0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.f13212a
            java.lang.String r5 = J3.B.a(r0, r1, r5)
            goto L3f
        L3d:
            java.lang.String r5 = r4.f13212a
        L3f:
            boolean r0 = r3.containsKey(r5)
            if (r0 != 0) goto L4c
            int r0 = r3.f3590c
            int r0 = r0 + 1
            r4.f13213b = r0
            goto L5f
        L4c:
            java.lang.Object r0 = r3.get(r5)
            N8.c r0 = (N8.c) r0
            int r1 = r0.f13213b
            r4.f13213b = r1
            int r1 = r4.f13216e
            r2 = -1
            if (r1 != r2) goto L5f
            int r0 = r0.f13216e
            r4.f13216e = r0
        L5f:
            r3.put(r5, r4)
            return
    }

    public final void l(java.lang.String r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f13254c
            if (r0 != 0) goto L5
            return
        L5:
            r0.remove(r1)
            return
    }

    public final void m(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.util.ArrayList r1 = r1.f13253b
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto Lb
            r1.remove(r2)
        Lb:
            return
    }
}
