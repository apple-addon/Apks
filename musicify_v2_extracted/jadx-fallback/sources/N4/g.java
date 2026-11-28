package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f12787a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f12788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f12789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f12790c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.HashSet f12791d;

        public a(N4.g r3) {
                r2 = this;
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f12789b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f12790c = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r2.f12791d = r0
                if (r3 == 0) goto L36
                android.os.Bundle r0 = new android.os.Bundle
                android.os.Bundle r1 = r3.f12787a
                r0.<init>(r1)
                r2.f12788a = r0
                java.util.ArrayList r0 = r3.c()
                r2.f12789b = r0
                java.util.ArrayList r0 = r3.b()
                r2.f12790c = r0
                java.util.HashSet r3 = r3.a()
                r2.f12791d = r3
                return
            L36:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "descriptor must not be null"
                r2.<init>(r3)
                throw r2
        }

        public a(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f12789b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f12790c = r0
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f12791d = r0
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                r1.f12788a = r0
                if (r2 == 0) goto L36
                java.lang.String r1 = "id"
                r0.putString(r1, r2)
                if (r3 == 0) goto L2e
                java.lang.String r1 = "name"
                r0.putString(r1, r3)
                return
            L2e:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r2 = "name must not be null"
                r1.<init>(r2)
                throw r1
            L36:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r2 = "id must not be null"
                r1.<init>(r2)
                throw r1
        }

        public final void a(java.util.ArrayList r4) {
                r3 = this;
                if (r4 == 0) goto L27
                boolean r0 = r4.isEmpty()
                if (r0 != 0) goto L26
                java.util.Iterator r4 = r4.iterator()
            Lc:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L26
                java.lang.Object r0 = r4.next()
                android.content.IntentFilter r0 = (android.content.IntentFilter) r0
                if (r0 == 0) goto Lc
                java.util.ArrayList r1 = r3.f12790c
                boolean r2 = r1.contains(r0)
                if (r2 != 0) goto Lc
                r1.add(r0)
                goto Lc
            L26:
                return
            L27:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "filters must not be null"
                r3.<init>(r4)
                throw r3
        }

        public final void b(java.util.ArrayList r4) {
                r3 = this;
                boolean r0 = r4.isEmpty()
                if (r0 != 0) goto L30
                java.util.Iterator r4 = r4.iterator()
            La:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L30
                java.lang.Object r0 = r4.next()
                java.lang.String r0 = (java.lang.String) r0
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 != 0) goto L28
                java.util.ArrayList r1 = r3.f12789b
                boolean r2 = r1.contains(r0)
                if (r2 != 0) goto La
                r1.add(r0)
                goto La
            L28:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "groupMemberId must not be empty"
                r3.<init>(r4)
                throw r3
            L30:
                return
        }

        public final N4.g c() {
                r3 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.ArrayList r1 = r3.f12790c
                r0.<init>(r1)
                java.lang.String r1 = "controlFilters"
                android.os.Bundle r2 = r3.f12788a
                r2.putParcelableArrayList(r1, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.ArrayList r1 = r3.f12789b
                r0.<init>(r1)
                java.lang.String r1 = "groupMemberIds"
                r2.putStringArrayList(r1, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.HashSet r3 = r3.f12791d
                r0.<init>(r3)
                java.lang.String r3 = "allowedPackages"
                r2.putStringArrayList(r3, r0)
                N4.g r3 = new N4.g
                r3.<init>(r2)
                return r3
        }
    }

    public g(android.os.Bundle r1) {
            r0 = this;
            r0.<init>()
            r0.f12787a = r1
            return
    }

    public final java.util.HashSet a() {
            r2 = this;
            android.os.Bundle r2 = r2.f12787a
            java.lang.String r0 = "allowedPackages"
            boolean r1 = r2.containsKey(r0)
            if (r1 != 0) goto L10
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            return r2
        L10:
            java.util.HashSet r1 = new java.util.HashSet
            java.util.ArrayList r2 = r2.getStringArrayList(r0)
            r1.<init>(r2)
            return r1
    }

    public final java.util.ArrayList b() {
            r2 = this;
            android.os.Bundle r2 = r2.f12787a
            java.lang.String r0 = "controlFilters"
            boolean r1 = r2.containsKey(r0)
            if (r1 != 0) goto L10
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            return r2
        L10:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.ArrayList r2 = r2.getParcelableArrayList(r0)
            r1.<init>(r2)
            return r1
    }

    public final java.util.ArrayList c() {
            r2 = this;
            android.os.Bundle r2 = r2.f12787a
            java.lang.String r0 = "groupMemberIds"
            boolean r1 = r2.containsKey(r0)
            if (r1 != 0) goto L10
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            return r2
        L10:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.ArrayList r2 = r2.getStringArrayList(r0)
            r1.<init>(r2)
            return r1
    }

    public final java.lang.String d() {
            r1 = this;
            android.os.Bundle r1 = r1.f12787a
            java.lang.String r0 = "id"
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    public final boolean e() {
            r2 = this;
            java.lang.String r0 = r2.d()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L26
            android.os.Bundle r0 = r2.f12787a
            java.lang.String r1 = "name"
            java.lang.String r0 = r0.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L26
            java.util.ArrayList r2 = r2.b()
            r0 = 0
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L24
            goto L26
        L24:
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaRouteDescriptor{ id="
            r0.<init>(r1)
            java.lang.String r1 = r6.d()
            r0.append(r1)
            java.lang.String r1 = ", groupMemberIds="
            r0.append(r1)
            java.util.ArrayList r1 = r6.c()
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = "name"
            android.os.Bundle r2 = r6.f12787a
            java.lang.String r1 = r2.getString(r1)
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = "status"
            java.lang.String r1 = r2.getString(r1)
            r0.append(r1)
            java.lang.String r1 = ", iconUri="
            r0.append(r1)
            java.lang.String r1 = "iconUri"
            java.lang.String r1 = r2.getString(r1)
            if (r1 != 0) goto L47
            r1 = 0
            goto L4b
        L47:
            android.net.Uri r1 = android.net.Uri.parse(r1)
        L4b:
            r0.append(r1)
            java.lang.String r1 = ", isEnabled="
            r0.append(r1)
            java.lang.String r1 = "enabled"
            r3 = 1
            boolean r1 = r2.getBoolean(r1, r3)
            r0.append(r1)
            java.lang.String r1 = ", isSystemRoute="
            r0.append(r1)
            java.lang.String r1 = "isSystemRoute"
            r4 = 0
            boolean r1 = r2.getBoolean(r1, r4)
            r0.append(r1)
            java.lang.String r1 = ", connectionState="
            r0.append(r1)
            java.lang.String r1 = "connectionState"
            int r1 = r2.getInt(r1, r4)
            r0.append(r1)
            java.lang.String r1 = ", controlFilters="
            r0.append(r1)
            java.util.ArrayList r1 = r6.b()
            java.lang.Object[] r1 = r1.toArray()
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", playbackType="
            r0.append(r1)
            java.lang.String r1 = "playbackType"
            int r1 = r2.getInt(r1, r3)
            r0.append(r1)
            java.lang.String r1 = ", playbackStream="
            r0.append(r1)
            java.lang.String r1 = "playbackStream"
            r5 = -1
            int r1 = r2.getInt(r1, r5)
            r0.append(r1)
            java.lang.String r1 = ", deviceType="
            r0.append(r1)
            java.lang.String r1 = "deviceType"
            int r1 = r2.getInt(r1)
            r0.append(r1)
            java.lang.String r1 = ", volume="
            r0.append(r1)
            java.lang.String r1 = "volume"
            int r1 = r2.getInt(r1)
            r0.append(r1)
            java.lang.String r1 = ", volumeMax="
            r0.append(r1)
            java.lang.String r1 = "volumeMax"
            int r1 = r2.getInt(r1)
            r0.append(r1)
            java.lang.String r1 = ", volumeHandling="
            r0.append(r1)
            java.lang.String r1 = "volumeHandling"
            int r1 = r2.getInt(r1, r4)
            r0.append(r1)
            java.lang.String r1 = ", presentationDisplayId="
            r0.append(r1)
            java.lang.String r1 = "presentationDisplayId"
            int r1 = r2.getInt(r1, r5)
            r0.append(r1)
            java.lang.String r1 = ", extras="
            r0.append(r1)
            java.lang.String r1 = "extras"
            android.os.Bundle r1 = r2.getBundle(r1)
            r0.append(r1)
            java.lang.String r1 = ", isValid="
            r0.append(r1)
            boolean r1 = r6.e()
            r0.append(r1)
            java.lang.String r1 = ", minClientVersion="
            r0.append(r1)
            java.lang.String r1 = "minClientVersion"
            int r1 = r2.getInt(r1, r3)
            r0.append(r1)
            java.lang.String r1 = ", maxClientVersion="
            r0.append(r1)
            java.lang.String r1 = "maxClientVersion"
            r4 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.getInt(r1, r4)
            r0.append(r1)
            java.lang.String r1 = ", isVisibilityPublic="
            r0.append(r1)
            java.lang.String r1 = "isVisibilityPublic"
            boolean r1 = r2.getBoolean(r1, r3)
            r0.append(r1)
            java.lang.String r1 = ", allowedPackages="
            r0.append(r1)
            java.util.HashSet r6 = r6.a()
            java.lang.Object[] r6 = r6.toArray()
            java.lang.String r6 = java.util.Arrays.toString(r6)
            r0.append(r6)
            java.lang.String r6 = " }"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
