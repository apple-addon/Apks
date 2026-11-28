package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class a extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xd.a.d f26320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xd.a.C0278a f26321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f26322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xd.a.c f26325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Xd.a.b f26326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f26327h;

    /* JADX INFO: renamed from: Xd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class C0278a extends p304oe.a {
        public static final android.os.Parcelable.Creator<Xd.a.C0278a> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f26329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f26330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f26331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f26332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.ArrayList f26333f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f26334g;

        static {
                Xd.m r0 = new Xd.m
                r0.<init>()
                Xd.a.C0278a.CREATOR = r0
                return
        }

        public C0278a(boolean r3, java.lang.String r4, java.lang.String r5, boolean r6, java.lang.String r7, java.util.ArrayList r8, boolean r9) {
                r2 = this;
                r2.<init>()
                r0 = 1
                if (r6 == 0) goto La
                if (r9 != 0) goto L9
                goto La
            L9:
                r0 = 0
            La:
                java.lang.String r1 = "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups."
                p283ne.C5538m.a(r1, r0)
                r2.f26328a = r3
                if (r3 == 0) goto L18
                java.lang.String r3 = "serverClientId must be provided if Google ID tokens are requested"
                p283ne.C5538m.i(r4, r3)
            L18:
                r2.f26329b = r4
                r2.f26330c = r5
                r2.f26331d = r6
                r3 = 0
                if (r8 == 0) goto L30
                boolean r4 = r8.isEmpty()
                if (r4 == 0) goto L28
                goto L30
            L28:
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>(r8)
                java.util.Collections.sort(r3)
            L30:
                r2.f26333f = r3
                r2.f26332e = r7
                r2.f26334g = r9
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof Xd.a.C0278a
                if (r0 != 0) goto L5
                goto L43
            L5:
                Xd.a$a r3 = (Xd.a.C0278a) r3
                boolean r0 = r3.f26328a
                boolean r1 = r2.f26328a
                if (r1 != r0) goto L43
                java.lang.String r0 = r2.f26329b
                java.lang.String r1 = r3.f26329b
                boolean r0 = p283ne.C5537l.a(r0, r1)
                if (r0 == 0) goto L43
                java.lang.String r0 = r2.f26330c
                java.lang.String r1 = r3.f26330c
                boolean r0 = p283ne.C5537l.a(r0, r1)
                if (r0 == 0) goto L43
                boolean r0 = r2.f26331d
                boolean r1 = r3.f26331d
                if (r0 != r1) goto L43
                java.lang.String r0 = r2.f26332e
                java.lang.String r1 = r3.f26332e
                boolean r0 = p283ne.C5537l.a(r0, r1)
                if (r0 == 0) goto L43
                java.util.ArrayList r0 = r2.f26333f
                java.util.ArrayList r1 = r3.f26333f
                boolean r0 = p283ne.C5537l.a(r0, r1)
                if (r0 == 0) goto L43
                boolean r2 = r2.f26334g
                boolean r3 = r3.f26334g
                if (r2 != r3) goto L43
                r2 = 1
                return r2
            L43:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r8 = this;
                boolean r0 = r8.f26328a
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                boolean r0 = r8.f26331d
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                boolean r0 = r8.f26334g
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
                java.lang.String r3 = r8.f26330c
                java.lang.String r5 = r8.f26332e
                java.lang.String r2 = r8.f26329b
                java.util.ArrayList r6 = r8.f26333f
                java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
                int r8 = java.util.Arrays.hashCode(r8)
                return r8
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r4, int r5) {
                r3 = this;
                r5 = 20293(0x4f45, float:2.8437E-41)
                int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
                r0 = 1
                r1 = 4
                com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
                boolean r0 = r3.f26328a
                r4.writeInt(r0)
                r0 = 2
                java.lang.String r2 = r3.f26329b
                com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
                r0 = 3
                java.lang.String r2 = r3.f26330c
                com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
                com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r1)
                boolean r0 = r3.f26331d
                r4.writeInt(r0)
                r0 = 5
                java.lang.String r2 = r3.f26332e
                com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
                r0 = 6
                java.util.ArrayList r2 = r3.f26333f
                com.google.android.gms.internal.measurement.C4609h0.t(r4, r0, r2)
                r0 = 7
                com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
                boolean r3 = r3.f26334g
                r4.writeInt(r3)
                com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class b extends p304oe.a {
        public static final android.os.Parcelable.Creator<Xd.a.b> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f26336b;

        static {
                Xd.n r0 = new Xd.n
                r0.<init>()
                Xd.a.b.CREATOR = r0
                return
        }

        public b(boolean r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                if (r1 == 0) goto L8
                p283ne.C5538m.h(r2)
            L8:
                r0.f26335a = r1
                r0.f26336b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Xd.a.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Xd.a$b r5 = (Xd.a.b) r5
                boolean r1 = r5.f26335a
                boolean r3 = r4.f26335a
                if (r3 != r1) goto L1d
                java.lang.String r4 = r4.f26336b
                java.lang.String r5 = r5.f26336b
                boolean r4 = p283ne.C5537l.a(r4, r5)
                if (r4 == 0) goto L1d
                return r0
            L1d:
                return r2
        }

        public final int hashCode() {
                r1 = this;
                boolean r0 = r1.f26335a
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.String r1 = r1.f26336b
                java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
                int r1 = java.util.Arrays.hashCode(r1)
                return r1
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                r4 = 20293(0x4f45, float:2.8437E-41)
                int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
                r0 = 4
                r1 = 1
                com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
                boolean r0 = r2.f26335a
                r3.writeInt(r0)
                r0 = 2
                java.lang.String r2 = r2.f26336b
                com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
                com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class c extends p304oe.a {
        public static final android.os.Parcelable.Creator<Xd.a.c> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f26338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f26339c;

        static {
                Xd.o r0 = new Xd.o
                r0.<init>()
                Xd.a.c.CREATOR = r0
                return
        }

        public c(boolean r1, byte[] r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                if (r1 == 0) goto Lb
                p283ne.C5538m.h(r2)
                p283ne.C5538m.h(r3)
            Lb:
                r0.f26337a = r1
                r0.f26338b = r2
                r0.f26339c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Xd.a.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Xd.a$c r5 = (Xd.a.c) r5
                boolean r1 = r5.f26337a
                boolean r3 = r4.f26337a
                if (r3 != r1) goto L27
                byte[] r1 = r4.f26338b
                byte[] r3 = r5.f26338b
                boolean r1 = java.util.Arrays.equals(r1, r3)
                if (r1 == 0) goto L27
                java.lang.String r4 = r4.f26339c
                java.lang.String r5 = r5.f26339c
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L27
                return r0
            L27:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                boolean r0 = r2.f26337a
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.String r1 = r2.f26339c
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
                int r0 = java.util.Objects.hash(r0)
                int r0 = r0 * 31
                byte[] r2 = r2.f26338b
                int r2 = java.util.Arrays.hashCode(r2)
                int r2 = r2 + r0
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                r4 = 20293(0x4f45, float:2.8437E-41)
                int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
                r0 = 4
                r1 = 1
                com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
                boolean r0 = r2.f26337a
                r3.writeInt(r0)
                r0 = 2
                byte[] r1 = r2.f26338b
                com.google.android.gms.internal.measurement.C4609h0.l(r3, r0, r1)
                r0 = 3
                java.lang.String r2 = r2.f26339c
                com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
                com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class d extends p304oe.a {
        public static final android.os.Parcelable.Creator<Xd.a.d> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f26340a;

        static {
                Xd.p r0 = new Xd.p
                r0.<init>()
                Xd.a.d.CREATOR = r0
                return
        }

        public d(boolean r1) {
                r0 = this;
                r0.<init>()
                r0.f26340a = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof Xd.a.d
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                Xd.a$d r3 = (Xd.a.d) r3
                boolean r2 = r2.f26340a
                boolean r3 = r3.f26340a
                if (r2 != r3) goto L10
                r2 = 1
                return r2
            L10:
                return r1
        }

        public final int hashCode() {
                r0 = this;
                boolean r0 = r0.f26340a
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                int r0 = java.util.Arrays.hashCode(r0)
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                r4 = 20293(0x4f45, float:2.8437E-41)
                int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
                r0 = 4
                r1 = 1
                com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
                boolean r2 = r2.f26340a
                r3.writeInt(r2)
                com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
                return
        }
    }

    static {
            Xd.h r0 = new Xd.h
            r0.<init>()
            Xd.a.CREATOR = r0
            return
    }

    public a(Xd.a.d r1, Xd.a.C0278a r2, java.lang.String r3, boolean r4, int r5, Xd.a.c r6, Xd.a.b r7, boolean r8) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f26320a = r1
            p283ne.C5538m.h(r2)
            r0.f26321b = r2
            r0.f26322c = r3
            r0.f26323d = r4
            r0.f26324e = r5
            r1 = 0
            r2 = 0
            if (r6 != 0) goto L1c
            Xd.a$c r6 = new Xd.a$c
            r6.<init>(r2, r1, r1)
        L1c:
            r0.f26325f = r6
            if (r7 != 0) goto L25
            Xd.a$b r7 = new Xd.a$b
            r7.<init>(r2, r1)
        L25:
            r0.f26326g = r7
            r0.f26327h = r8
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Xd.a
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            Xd.a r4 = (Xd.a) r4
            Xd.a$d r0 = r4.f26320a
            Xd.a$d r2 = r3.f26320a
            boolean r0 = p283ne.C5537l.a(r2, r0)
            if (r0 == 0) goto L4e
            Xd.a$a r0 = r3.f26321b
            Xd.a$a r2 = r4.f26321b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L4e
            Xd.a$c r0 = r3.f26325f
            Xd.a$c r2 = r4.f26325f
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L4e
            Xd.a$b r0 = r3.f26326g
            Xd.a$b r2 = r4.f26326g
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L4e
            java.lang.String r0 = r3.f26322c
            java.lang.String r2 = r4.f26322c
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L4e
            boolean r0 = r3.f26323d
            boolean r2 = r4.f26323d
            if (r0 != r2) goto L4e
            int r0 = r3.f26324e
            int r2 = r4.f26324e
            if (r0 != r2) goto L4e
            boolean r3 = r3.f26327h
            boolean r4 = r4.f26327h
            if (r3 != r4) goto L4e
            r3 = 1
            return r3
        L4e:
            return r1
    }

    public final int hashCode() {
            r9 = this;
            boolean r0 = r9.f26323d
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
            int r0 = r9.f26324e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            boolean r0 = r9.f26327h
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            Xd.a$d r1 = r9.f26320a
            Xd.a$a r2 = r9.f26321b
            Xd.a$c r3 = r9.f26325f
            Xd.a$b r4 = r9.f26326g
            java.lang.String r5 = r9.f26322c
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8}
            int r9 = java.util.Arrays.hashCode(r9)
            return r9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            Xd.a$d r2 = r4.f26320a
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 2
            Xd.a$a r2 = r4.f26321b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 3
            java.lang.String r2 = r4.f26322c
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r1)
            boolean r2 = r4.f26323d
            r5.writeInt(r2)
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            int r2 = r4.f26324e
            r5.writeInt(r2)
            r2 = 6
            Xd.a$c r3 = r4.f26325f
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r2 = 7
            Xd.a$b r3 = r4.f26326g
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r6 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            boolean r4 = r4.f26327h
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
