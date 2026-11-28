package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.storeapi.bplist.a.c f50554b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.storeapi.bplist.a.d f50555c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f50556a;

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.bplist.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0612a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50557a;

        public C0612a(int r1) {
                r0 = this;
                r0.<init>()
                int[] r1 = new int[r1]
                r0.f50557a = r1
                return
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ArrayMarker\n{"
                r0.<init>(r1)
                r1 = 0
            L8:
                int[] r2 = r4.f50557a
                int r3 = r2.length
                if (r1 >= r3) goto L26
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r2 = r2[r1]
                r3.append(r2)
                java.lang.String r2 = " "
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r0.append(r2)
                int r1 = r1 + 1
                goto L8
            L26:
                java.lang.String r4 = "}"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f50559b;

        public b(int r2) {
                r1 = this;
                r1.<init>()
                int[] r0 = new int[r2]
                r1.f50558a = r0
                int[] r2 = new int[r2]
                r1.f50559b = r2
                return
        }

        public final java.lang.String toString() {
                r5 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DictionaryMarker\n{"
                r0.<init>(r1)
                r1 = 0
            L8:
                int[] r2 = r5.f50558a
                int r3 = r2.length
                if (r1 >= r3) goto L34
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "["
                r3.<init>(r4)
                r2 = r2[r1]
                r3.append(r2)
                java.lang.String r2 = ":"
                r3.append(r2)
                int[] r2 = r5.f50559b
                r2 = r2[r1]
                r3.append(r2)
                java.lang.String r2 = "], "
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r0.append(r2)
                int r1 = r1 + 1
                goto L8
            L34:
                java.lang.String r5 = "}"
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f50560a;

        public e(int r1) {
                r0 = this;
                r0.<init>()
                int[] r1 = new int[r1]
                r0.f50560a = r1
                return
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "SetMarker\n{"
                r0.<init>(r1)
                r1 = 0
            L8:
                int[] r2 = r4.f50560a
                int r3 = r2.length
                if (r1 >= r3) goto L26
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r2 = r2[r1]
                r3.append(r2)
                java.lang.String r2 = " "
                r3.append(r2)
                java.lang.String r2 = r3.toString()
                r0.append(r2)
                int r1 = r1 + 1
                goto L8
            L26:
                java.lang.String r4 = "}"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    static {
            com.apple.android.music.storeapi.bplist.a$c r0 = new com.apple.android.music.storeapi.bplist.a$c
            r0.<init>()
            com.apple.android.music.storeapi.bplist.a.f50554b = r0
            com.apple.android.music.storeapi.bplist.a$d r0 = new com.apple.android.music.storeapi.bplist.a$d
            r0.<init>()
            com.apple.android.music.storeapi.bplist.a.f50555c = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f50556a = r0
            return
    }

    public a(int r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 1
            r2.<init>(r0)
            r1.f50556a = r2
            return
    }

    public static void b(int r5, java.lang.Object r6, java.lang.String r7, java.lang.StringBuilder r8) {
            r0 = 0
            r1 = r0
        L2:
            if (r1 >= r5) goto Lc
            java.lang.String r2 = "  "
            r8.append(r2)
            int r1 = r1 + 1
            goto L2
        Lc:
            if (r7 == 0) goto L17
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L17
            r8.append(r7)
        L17:
            boolean r7 = r6 instanceof java.util.List
            java.lang.String r1 = ": "
            java.lang.String r2 = "]\n"
            if (r7 == 0) goto L56
            java.util.List r6 = (java.util.List) r6
            int r7 = r6.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "List["
            r3.<init>(r4)
            r3.append(r7)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r8.append(r2)
        L39:
            if (r0 >= r7) goto Ld6
            java.lang.Object r2 = r6.get(r0)
            int r3 = r5 + 1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            b(r3, r2, r4, r8)
            int r0 = r0 + 1
            goto L39
        L56:
            boolean r7 = r6 instanceof java.util.Set
            if (r7 == 0) goto L93
            java.util.Set r6 = (java.util.Set) r6
            int r7 = r6.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Set["
            r3.<init>(r4)
            r3.append(r7)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r8.append(r2)
            java.lang.Object[] r6 = r6.toArray()
        L78:
            if (r0 >= r7) goto Ld6
            r2 = r6[r0]
            int r3 = r5 + 1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            b(r3, r2, r4, r8)
            int r0 = r0 + 1
            goto L78
        L93:
            boolean r7 = r6 instanceof java.util.Map
            if (r7 == 0) goto Ld7
            java.util.Map r6 = (java.util.Map) r6
            int r7 = r6.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Map["
            r1.<init>(r3)
            r1.append(r7)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r8.append(r1)
            java.util.Set r6 = r6.entrySet()
            java.lang.Object[] r6 = r6.toArray()
        Lb9:
            if (r0 >= r7) goto Ld6
            r1 = r6[r0]
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            int r3 = r5 + 1
            java.lang.String r4 = "key: "
            b(r3, r2, r4, r8)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r2 = "value: "
            b(r3, r1, r2, r8)
            int r0 = r0 + 1
            goto Lb9
        Ld6:
            return
        Ld7:
            java.lang.String r5 = r6.toString()
            r8.append(r5)
            java.lang.String r5 = "\n"
            r8.append(r5)
            return
    }

    public final void a(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f50556a
            r0.add(r1)
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bplist\n"
            r0.<init>(r1)
            java.util.ArrayList r6 = r6.f50556a
            int r1 = r6.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L1c
            java.lang.Object r4 = r6.get(r3)
            r5 = 0
            b(r2, r4, r5, r0)
            int r3 = r3 + 1
            goto Lf
        L1c:
            java.lang.String r6 = r0.toString()
            return r6
    }
}
