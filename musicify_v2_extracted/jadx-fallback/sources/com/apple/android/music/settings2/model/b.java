package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.settings2.model.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f49935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.settings2.model.b.AbstractC0601b> f49937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.CharSequence f49938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f49940f;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(java.lang.String r2, java.util.List r3, java.lang.CharSequence r4, int r5) {
                r1 = this;
                r0 = r5 & 1
                if (r0 == 0) goto L6
                java.lang.String r2 = ""
            L6:
                r5 = r5 & 8
                if (r5 == 0) goto Lb
                r4 = 0
            Lb:
                r5 = 0
                float r5 = (float) r5
                java.lang.String r0 = "title"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f49935a = r2
                r2 = 1
                r1.f49936b = r2
                r1.f49937c = r3
                r1.f49938d = r4
                r1.f49939e = r2
                r1.f49940f = r5
                return
        }

        @Override // com.apple.android.music.settings2.model.b
        public final java.lang.String a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L45
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.a
                if (r0 != 0) goto L8
                goto L43
            L8:
                com.apple.android.music.settings2.model.b$a r3 = (com.apple.android.music.settings2.model.b.a) r3
                java.lang.String r0 = r3.f49935a
                java.lang.String r1 = r2.f49935a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L43
            L15:
                boolean r0 = r2.f49936b
                boolean r1 = r3.f49936b
                if (r0 == r1) goto L1c
                goto L43
            L1c:
                java.util.List<com.apple.android.music.settings2.model.b$b> r0 = r2.f49937c
                java.util.List<com.apple.android.music.settings2.model.b$b> r1 = r3.f49937c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L27
                goto L43
            L27:
                java.lang.CharSequence r0 = r2.f49938d
                java.lang.CharSequence r1 = r3.f49938d
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L32
                goto L43
            L32:
                boolean r0 = r2.f49939e
                boolean r1 = r3.f49939e
                if (r0 == r1) goto L39
                goto L43
            L39:
                float r2 = r2.f49940f
                float r3 = r3.f49940f
                boolean r2 = O1.f.e(r2, r3)
                if (r2 != 0) goto L45
            L43:
                r2 = 0
                return r2
            L45:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f49935a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f49936b
                int r0 = F9.j.b(r0, r1, r2)
                java.util.List<com.apple.android.music.settings2.model.b$b> r2 = r3.f49937c
                int r0 = F9.i.d(r0, r1, r2)
                java.lang.CharSequence r2 = r3.f49938d
                if (r2 != 0) goto L1b
                r2 = 0
                goto L1f
            L1b:
                int r2 = r2.hashCode()
            L1f:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r3.f49939e
                int r0 = F9.j.b(r0, r1, r2)
                float r3 = r3.f49940f
                int r3 = java.lang.Float.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                float r0 = r3.f49940f
                java.lang.String r0 = O1.f.g(r0)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "PreferenceCategory(title="
                r1.<init>(r2)
                java.lang.String r2 = r3.f49935a
                r1.append(r2)
                java.lang.String r2 = ", enabled="
                r1.append(r2)
                boolean r2 = r3.f49936b
                r1.append(r2)
                java.lang.String r2 = ", preferenceItems="
                r1.append(r2)
                java.util.List<com.apple.android.music.settings2.model.b$b> r2 = r3.f49937c
                r1.append(r2)
                java.lang.String r2 = ", summary="
                r1.append(r2)
                java.lang.CharSequence r2 = r3.f49938d
                r1.append(r2)
                java.lang.String r2 = ", hasDividers="
                r1.append(r2)
                boolean r3 = r3.f49939e
                r1.append(r3)
                java.lang.String r3 = ", dividerEndIndent="
                r1.append(r3)
                r1.append(r0)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0601b extends com.apple.android.music.settings2.model.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49941a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f49942b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49943c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49944d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.String f49945e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.String f49946f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.String f49947g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49948h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final p308oi.a<kotlin.Unit> f49949i;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public a(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, p308oi.a r6, int r7) {
                    r0 = this;
                    r7 = r7 & 64
                    if (r7 == 0) goto L5
                    r5 = 0
                L5:
                    java.lang.String r7 = "title"
                    kotlin.jvm.internal.l.g(r1, r7)
                    java.lang.String r7 = "usersInitials"
                    kotlin.jvm.internal.l.g(r3, r7)
                    r0.<init>()
                    r0.f49942b = r1
                    r0.f49943c = r2
                    r1 = 1
                    r0.f49944d = r1
                    r0.f49945e = r3
                    r0.f49946f = r4
                    r0.f49947g = r5
                    r0.f49948h = r1
                    r0.f49949i = r6
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49942b
                    return r0
            }

            public final boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.a
                    if (r1 != 0) goto L9
                    goto L4a
                L9:
                    com.apple.android.music.settings2.model.b$b$a r4 = (com.apple.android.music.settings2.model.b.AbstractC0601b.a) r4
                    java.lang.String r1 = r4.f49942b
                    java.lang.String r2 = r3.f49942b
                    boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                    if (r1 == 0) goto L4a
                    java.lang.String r1 = r3.f49943c
                    java.lang.String r2 = r4.f49943c
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                    if (r1 == 0) goto L4a
                    boolean r1 = r3.f49944d
                    boolean r2 = r4.f49944d
                    if (r1 != r2) goto L4a
                    java.lang.String r1 = r3.f49945e
                    java.lang.String r2 = r4.f49945e
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                    if (r1 == 0) goto L4a
                    java.lang.String r1 = r3.f49946f
                    java.lang.String r2 = r4.f49946f
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                    if (r1 == 0) goto L4a
                    java.lang.String r1 = r3.f49947g
                    java.lang.String r2 = r4.f49947g
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                    if (r1 == 0) goto L4a
                    boolean r3 = r3.f49948h
                    boolean r4 = r4.f49948h
                    if (r3 != r4) goto L4a
                    return r0
                L4a:
                    r3 = 0
                    return r3
            }

            public final int hashCode() {
                    r10 = this;
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    boolean r0 = r10.f49944d
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r10.f49948h
                    java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r5 = r10.f49946f
                    java.lang.String r6 = r10.f49947g
                    java.lang.String r0 = r10.f49942b
                    java.lang.String r2 = r10.f49943c
                    java.lang.String r4 = r10.f49945e
                    r7 = r1
                    r9 = r1
                    java.lang.Object[] r10 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
                    int r10 = java.util.Objects.hash(r10)
                    return r10
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0602b extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f49950b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49951c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49952d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.String f49953e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Sa.M f49954f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final boolean f49955g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49956h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final boolean f49957i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final p308oi.a<kotlin.Unit> f49958j;

            public C0602b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public C0602b(java.lang.String r7, java.lang.String r8, boolean r9, java.lang.String r10, Sa.M r11, p308oi.a r12, int r13) {
                    r6 = this;
                    r0 = r13 & 4
                    r1 = 0
                    if (r0 == 0) goto L6
                    r8 = r1
                L6:
                    r0 = r13 & 8
                    r2 = 1
                    if (r0 == 0) goto Lc
                    r9 = r2
                Lc:
                    r0 = r13 & 16
                    if (r0 == 0) goto L11
                    r10 = r1
                L11:
                    r0 = r13 & 32
                    if (r0 == 0) goto L16
                    r11 = r1
                L16:
                    r0 = r13 & 64
                    r3 = 0
                    if (r0 == 0) goto L1d
                    r0 = r3
                    goto L1e
                L1d:
                    r0 = r2
                L1e:
                    r4 = r13 & 128(0x80, float:1.8E-43)
                    if (r4 == 0) goto L24
                    r4 = r3
                    goto L25
                L24:
                    r4 = r2
                L25:
                    r5 = r13 & 256(0x100, float:3.59E-43)
                    if (r5 == 0) goto L2a
                    r2 = r3
                L2a:
                    r13 = r13 & 512(0x200, float:7.17E-43)
                    if (r13 == 0) goto L2f
                    r12 = r1
                L2f:
                    java.lang.String r13 = "title"
                    kotlin.jvm.internal.l.g(r7, r13)
                    r6.<init>()
                    r6.f49950b = r7
                    r6.f49951c = r8
                    r6.f49952d = r9
                    r6.f49953e = r10
                    r6.f49954f = r11
                    r6.f49955g = r0
                    r6.f49956h = r4
                    r6.f49957i = r2
                    r6.f49958j = r12
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49950b
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L3
                    goto L4a
                L3:
                    boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b
                    if (r0 != 0) goto L8
                    goto L4c
                L8:
                    com.apple.android.music.settings2.model.b$b$b r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b) r3
                    java.lang.String r0 = r3.f49950b
                    java.lang.String r1 = r2.f49950b
                    boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                    if (r0 == 0) goto L4c
                    java.lang.String r0 = r2.f49951c
                    java.lang.String r1 = r3.f49951c
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L4c
                    boolean r0 = r2.f49952d
                    boolean r1 = r3.f49952d
                    if (r0 != r1) goto L4c
                    java.lang.String r0 = r2.f49953e
                    java.lang.String r1 = r3.f49953e
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L4c
                    Sa.M r0 = r2.f49954f
                    Sa.M r1 = r3.f49954f
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L4c
                    boolean r0 = r2.f49955g
                    boolean r1 = r3.f49955g
                    if (r0 != r1) goto L4c
                    boolean r0 = r2.f49956h
                    boolean r1 = r3.f49956h
                    if (r0 != r1) goto L4c
                    boolean r2 = r2.f49957i
                    boolean r3 = r3.f49957i
                    if (r2 != r3) goto L4c
                L4a:
                    r2 = 1
                    return r2
                L4c:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r9 = this;
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    boolean r0 = r9.f49952d
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r9.f49955g
                    java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r9.f49956h
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r9.f49957i
                    java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r4 = r9.f49953e
                    Sa.M r5 = r9.f49954f
                    java.lang.String r0 = r9.f49950b
                    java.lang.String r2 = r9.f49951c
                    java.lang.Object[] r9 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                    int r9 = java.util.Objects.hash(r9)
                    return r9
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f49959b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49960c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49961d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.String f49962e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Sa.M f49963f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final boolean f49964g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49965h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final p308oi.l<java.lang.Boolean, kotlin.Unit> f49966i;

            public c() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public c(java.lang.String r3, java.lang.String r4, java.lang.String r5, Sa.M r6, boolean r7, boolean r8, p308oi.l r9, int r10) {
                    r2 = this;
                    r0 = r10 & 4
                    r1 = 0
                    if (r0 == 0) goto L6
                    r4 = r1
                L6:
                    r0 = r10 & 16
                    if (r0 == 0) goto Lb
                    r5 = r1
                Lb:
                    r10 = r10 & 32
                    if (r10 == 0) goto L10
                    r6 = r1
                L10:
                    r2.<init>()
                    r2.f49959b = r3
                    r2.f49960c = r4
                    r3 = 1
                    r2.f49961d = r3
                    r2.f49962e = r5
                    r2.f49963f = r6
                    r2.f49964g = r7
                    r2.f49965h = r8
                    r2.f49966i = r9
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49959b
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L3
                    goto L44
                L3:
                    boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.c
                    if (r0 != 0) goto L8
                    goto L46
                L8:
                    com.apple.android.music.settings2.model.b$b$c r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.c) r3
                    java.lang.String r0 = r3.f49959b
                    java.lang.String r1 = r2.f49959b
                    boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                    if (r0 == 0) goto L46
                    java.lang.String r0 = r2.f49960c
                    java.lang.String r1 = r3.f49960c
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L46
                    boolean r0 = r2.f49961d
                    boolean r1 = r3.f49961d
                    if (r0 != r1) goto L46
                    java.lang.String r0 = r2.f49962e
                    java.lang.String r1 = r3.f49962e
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L46
                    Sa.M r0 = r2.f49963f
                    Sa.M r1 = r3.f49963f
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L46
                    boolean r0 = r2.f49964g
                    boolean r1 = r3.f49964g
                    if (r0 != r1) goto L46
                    boolean r2 = r2.f49965h
                    boolean r3 = r3.f49965h
                    if (r2 != r3) goto L46
                L44:
                    r2 = 1
                    return r2
                L46:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r8 = this;
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    boolean r0 = r8.f49961d
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r8.f49964g
                    java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r8.f49965h
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r4 = r8.f49962e
                    Sa.M r5 = r8.f49963f
                    java.lang.String r0 = r8.f49959b
                    java.lang.String r2 = r8.f49960c
                    java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
                    int r8 = java.util.Objects.hash(r8)
                    return r8
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f49967b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49968c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f49969d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49970e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.util.List<Sa.Q> f49971f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final kotlin.jvm.internal.C5267k f49972g;

            public d(int r2, java.lang.String r3, java.lang.String r4, boolean r5, java.util.List<Sa.Q> r6, p308oi.l<? super java.lang.Integer, kotlin.Unit> r7) {
                    r1 = this;
                    java.lang.String r0 = "entries"
                    kotlin.jvm.internal.l.g(r6, r0)
                    r1.<init>()
                    r1.f49967b = r2
                    r1.f49968c = r3
                    r1.f49969d = r4
                    r1.f49970e = r5
                    r1.f49971f = r6
                    kotlin.jvm.internal.k r7 = (kotlin.jvm.internal.C5267k) r7
                    r1.f49972g = r7
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49968c
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.d
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.android.music.settings2.model.b$b$d r5 = (com.apple.android.music.settings2.model.b.AbstractC0601b.d) r5
                    int r1 = r5.f49967b
                    int r3 = r4.f49967b
                    if (r3 != r1) goto L37
                    java.lang.String r1 = r5.f49968c
                    java.lang.String r3 = r4.f49968c
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L37
                    java.lang.String r1 = r5.f49969d
                    java.lang.String r3 = r4.f49969d
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L37
                    boolean r1 = r5.f49970e
                    boolean r3 = r4.f49970e
                    if (r3 != r1) goto L37
                    java.util.List<Sa.Q> r4 = r4.f49971f
                    java.util.List<Sa.Q> r5 = r5.f49971f
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 == 0) goto L37
                    return r0
                L37:
                    return r2
            }

            public final int hashCode() {
                    r4 = this;
                    int r0 = r4.f49967b
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    boolean r1 = r4.f49970e
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    java.util.List<Sa.Q> r2 = r4.f49971f
                    java.lang.String r3 = r4.f49968c
                    java.lang.String r4 = r4.f49969d
                    java.lang.Object[] r4 = new java.lang.Object[]{r0, r3, r4, r1, r2}
                    int r4 = java.util.Objects.hash(r4)
                    return r4
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f49973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49974c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f49975d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49976e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p308oi.l<java.lang.Boolean, kotlin.Unit> f49977f;

            public e(boolean r2, java.lang.String r3, java.lang.String r4, boolean r5, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r6) {
                    r1 = this;
                    java.lang.String r0 = "title"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "onValueChanged"
                    kotlin.jvm.internal.l.g(r6, r0)
                    r1.<init>()
                    r1.f49973b = r2
                    r1.f49974c = r3
                    r1.f49975d = r4
                    r1.f49976e = r5
                    r1.f49977f = r6
                    return
            }

            public /* synthetic */ e(boolean r7, java.lang.String r8, java.lang.String r9, boolean r10, p308oi.l r11, int r12) {
                    r6 = this;
                    r0 = r12 & 4
                    if (r0 == 0) goto L5
                    r9 = 0
                L5:
                    r3 = r9
                    r9 = r12 & 8
                    if (r9 == 0) goto Lb
                    r10 = 1
                Lb:
                    r0 = r6
                    r1 = r7
                    r2 = r8
                    r4 = r10
                    r5 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49974c
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.e
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.android.music.settings2.model.b$b$e r5 = (com.apple.android.music.settings2.model.b.AbstractC0601b.e) r5
                    boolean r1 = r5.f49973b
                    boolean r3 = r4.f49973b
                    if (r3 != r1) goto L2d
                    java.lang.String r1 = r5.f49974c
                    java.lang.String r3 = r4.f49974c
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L2d
                    java.lang.String r1 = r5.f49975d
                    java.lang.String r3 = r4.f49975d
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L2d
                    boolean r5 = r5.f49976e
                    boolean r4 = r4.f49976e
                    if (r4 != r5) goto L2d
                    return r0
                L2d:
                    return r2
            }

            public final int hashCode() {
                    r3 = this;
                    boolean r0 = r3.f49973b
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    boolean r1 = r3.f49976e
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    java.lang.String r2 = r3.f49974c
                    java.lang.String r3 = r3.f49975d
                    java.lang.Object[] r3 = new java.lang.Object[]{r0, r2, r3, r1}
                    int r3 = java.util.Objects.hash(r3)
                    return r3
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends com.apple.android.music.settings2.model.b.AbstractC0601b {
            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    r0 = 0
                    return r0
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.f
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    com.apple.android.music.settings2.model.b$b$f r2 = (com.apple.android.music.settings2.model.b.AbstractC0601b.f) r2
                    r2.getClass()
                    return r0
            }

            public final int hashCode() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "ListPreference(value=null, title=null, summary=null, enabled=false, entries=null)"
                    return r0
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$g */
        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f49978b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f49979c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f49980d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49981e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f49982f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final p308oi.a<kotlin.Unit> f49983g;

            public g() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public g(java.lang.String r3, boolean r4, java.lang.String r5, boolean r6, boolean r7, p308oi.a r8, int r9) {
                    r2 = this;
                    r0 = r9 & 4
                    if (r0 == 0) goto L5
                    r5 = 0
                L5:
                    r0 = r9 & 8
                    r1 = 1
                    if (r0 == 0) goto Lb
                    r6 = r1
                Lb:
                    r9 = r9 & 16
                    if (r9 == 0) goto L10
                    r7 = r1
                L10:
                    java.lang.String r9 = "title"
                    kotlin.jvm.internal.l.g(r3, r9)
                    r2.<init>()
                    r2.f49978b = r3
                    r2.f49979c = r4
                    r2.f49980d = r5
                    r2.f49981e = r6
                    r2.f49982f = r7
                    r2.f49983g = r8
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49978b
                    return r0
            }

            @Override // com.apple.android.music.settings2.model.b.AbstractC0601b
            public final boolean b() {
                    r0 = this;
                    boolean r0 = r0.f49982f
                    return r0
            }

            public final boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.g
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.android.music.settings2.model.b$b$g r5 = (com.apple.android.music.settings2.model.b.AbstractC0601b.g) r5
                    java.lang.String r1 = r5.f49978b
                    java.lang.String r3 = r4.f49978b
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L33
                    boolean r1 = r5.f49979c
                    boolean r3 = r4.f49979c
                    if (r3 != r1) goto L33
                    java.lang.String r1 = r5.f49980d
                    java.lang.String r3 = r4.f49980d
                    boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                    if (r1 == 0) goto L33
                    boolean r1 = r5.f49981e
                    boolean r3 = r4.f49981e
                    if (r3 != r1) goto L33
                    boolean r5 = r5.f49982f
                    boolean r4 = r4.f49982f
                    if (r4 != r5) goto L33
                    return r0
                L33:
                    return r2
            }

            public final int hashCode() {
                    r4 = this;
                    boolean r0 = r4.f49979c
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    boolean r1 = r4.f49981e
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    boolean r2 = r4.f49982f
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                    java.lang.String r3 = r4.f49978b
                    java.lang.String r4 = r4.f49980d
                    java.lang.Object[] r4 = new java.lang.Object[]{r3, r0, r4, r1, r2}
                    int r4 = java.util.Objects.hash(r4)
                    return r4
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$h */
        /* JADX INFO: compiled from: MusicApp */
        public static final class h extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f49984b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49985c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49986d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49987e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p425ui.f f49988f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.String f49989g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final java.lang.String f49990h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final java.lang.String f49991i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final java.lang.String f49992j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final p308oi.l<java.lang.Integer, kotlin.Unit> f49993k;

            public h() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public h(int r1, p425ui.f r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.b r7) {
                    r0 = this;
                    r0.<init>()
                    r0.f49984b = r1
                    java.lang.String r1 = ""
                    r0.f49985c = r1
                    r1 = 1
                    r0.f49986d = r1
                    r0.f49987e = r1
                    r0.f49988f = r2
                    r0.f49989g = r3
                    r0.f49990h = r4
                    r0.f49991i = r5
                    r0.f49992j = r6
                    r0.f49993k = r7
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49985c
                    return r0
            }

            @Override // com.apple.android.music.settings2.model.b.AbstractC0601b
            public final boolean b() {
                    r0 = this;
                    boolean r0 = r0.f49987e
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L3
                    goto L58
                L3:
                    boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.h
                    if (r0 != 0) goto L8
                    goto L5a
                L8:
                    com.apple.android.music.settings2.model.b$b$h r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.h) r3
                    int r0 = r3.f49984b
                    int r1 = r2.f49984b
                    if (r1 != r0) goto L5a
                    java.lang.String r0 = r2.f49985c
                    java.lang.String r1 = r3.f49985c
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L5a
                    boolean r0 = r2.f49986d
                    boolean r1 = r3.f49986d
                    if (r0 != r1) goto L5a
                    boolean r0 = r2.f49987e
                    boolean r1 = r3.f49987e
                    if (r0 != r1) goto L5a
                    ui.f r0 = r2.f49988f
                    ui.f r1 = r3.f49988f
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L5a
                    java.lang.String r0 = r2.f49989g
                    java.lang.String r1 = r3.f49989g
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L5a
                    java.lang.String r0 = r2.f49990h
                    java.lang.String r1 = r3.f49990h
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L5a
                    java.lang.String r0 = r2.f49991i
                    java.lang.String r1 = r3.f49991i
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L5a
                    java.lang.String r2 = r2.f49992j
                    java.lang.String r3 = r3.f49992j
                    boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                    if (r2 == 0) goto L5a
                L58:
                    r2 = 1
                    return r2
                L5a:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r11 = this;
                    int r0 = r11.f49984b
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    boolean r0 = r11.f49986d
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r11.f49987e
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r7 = r11.f49989g
                    java.lang.String r8 = r11.f49990h
                    java.lang.String r2 = r11.f49985c
                    r3 = 0
                    ui.f r6 = r11.f49988f
                    java.lang.String r9 = r11.f49991i
                    java.lang.String r10 = r11.f49992j
                    java.lang.Object[] r11 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                    int r11 = java.util.Objects.hash(r11)
                    return r11
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$i */
        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Sa.N<java.lang.Boolean> f49994b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f49995c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.String f49996d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49997e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p308oi.l<java.lang.Boolean, kotlin.Unit> f49998f;

            public i() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public i(Sa.N r2, java.lang.String r3, java.lang.String r4, p308oi.l r5, int r6) {
                    r1 = this;
                    r0 = r6 & 4
                    if (r0 == 0) goto L5
                    r4 = 0
                L5:
                    r6 = r6 & 16
                    if (r6 == 0) goto Lf
                    I.Y0 r5 = new I.Y0
                    r6 = 4
                    r5.<init>(r6)
                Lf:
                    java.lang.String r6 = "onValueChanged"
                    kotlin.jvm.internal.l.g(r5, r6)
                    r1.<init>()
                    r1.f49994b = r2
                    r1.f49995c = r3
                    r1.f49996d = r4
                    r2 = 1
                    r1.f49997e = r2
                    r1.f49998f = r5
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49995c
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L3
                    goto L2e
                L3:
                    boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.i
                    if (r0 != 0) goto L8
                    goto L30
                L8:
                    com.apple.android.music.settings2.model.b$b$i r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.i) r3
                    Sa.N<java.lang.Boolean> r0 = r3.f49994b
                    Sa.N<java.lang.Boolean> r1 = r2.f49994b
                    boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                    if (r0 == 0) goto L30
                    java.lang.String r0 = r2.f49995c
                    java.lang.String r1 = r3.f49995c
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L30
                    java.lang.String r0 = r2.f49996d
                    java.lang.String r1 = r3.f49996d
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 == 0) goto L30
                    boolean r2 = r2.f49997e
                    boolean r3 = r3.f49997e
                    if (r2 != r3) goto L30
                L2e:
                    r2 = 1
                    return r2
                L30:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r3 = this;
                    boolean r0 = r3.f49997e
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    java.lang.String r1 = r3.f49995c
                    java.lang.String r2 = r3.f49996d
                    Sa.N<java.lang.Boolean> r3 = r3.f49994b
                    java.lang.Object[] r3 = new java.lang.Object[]{r3, r1, r2, r0}
                    int r3 = java.util.Objects.hash(r3)
                    return r3
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$j */
        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends com.apple.android.music.settings2.model.b.AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.String f49999b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.String f50000c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f50001d;

            public j(java.lang.String r1, java.lang.String r2, int r3) {
                    r0 = this;
                    r3 = r3 & 4
                    if (r3 == 0) goto L5
                    r2 = 0
                L5:
                    r0.<init>()
                    r0.f49999b = r1
                    r0.f50000c = r2
                    r1 = 1
                    r0.f50001d = r1
                    return
            }

            @Override // com.apple.android.music.settings2.model.b
            public final java.lang.String a() {
                    r0 = this;
                    java.lang.String r0 = r0.f49999b
                    return r0
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L3
                    goto L2b
                L3:
                    boolean r0 = r3 instanceof com.apple.android.music.settings2.model.b.AbstractC0601b.j
                    if (r0 != 0) goto L8
                    goto L29
                L8:
                    com.apple.android.music.settings2.model.b$b$j r3 = (com.apple.android.music.settings2.model.b.AbstractC0601b.j) r3
                    r3.getClass()
                    java.lang.String r0 = r2.f49999b
                    java.lang.String r1 = r3.f49999b
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 != 0) goto L18
                    goto L29
                L18:
                    java.lang.String r0 = r2.f50000c
                    java.lang.String r1 = r3.f50000c
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                    if (r0 != 0) goto L23
                    goto L29
                L23:
                    boolean r2 = r2.f50001d
                    boolean r3 = r3.f50001d
                    if (r2 == r3) goto L2b
                L29:
                    r2 = 0
                    return r2
                L2b:
                    r2 = 1
                    return r2
            }

            public final int hashCode() {
                    r2 = this;
                    java.lang.String r0 = r2.f49999b
                    int r0 = r0.hashCode()
                    int r0 = r0 * 31
                    java.lang.String r1 = r2.f50000c
                    if (r1 != 0) goto Le
                    r1 = 0
                    goto L12
                Le:
                    int r1 = r1.hashCode()
                L12:
                    int r0 = r0 + r1
                    int r0 = r0 * 31
                    boolean r2 = r2.f50001d
                    int r2 = java.lang.Boolean.hashCode(r2)
                    int r2 = r2 + r0
                    return r2
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "TextPreference(value=null, title="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.f49999b
                    r0.append(r1)
                    java.lang.String r1 = ", summary="
                    r0.append(r1)
                    java.lang.String r1 = r2.f50000c
                    r0.append(r1)
                    java.lang.String r1 = ", enabled="
                    r0.append(r1)
                    boolean r2 = r2.f50001d
                    java.lang.String r1 = ")"
                    java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
                    return r2
            }
        }

        public AbstractC0601b() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f49941a = r0
                return
        }

        public boolean b() {
                r0 = this;
                boolean r0 = r0.f49941a
                return r0
        }
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract java.lang.String a();
}
