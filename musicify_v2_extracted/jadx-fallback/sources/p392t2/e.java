package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.C1114w<t2.e.a, android.content.pm.ProviderInfo> f75830a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p392t2.d f75831b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f75832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f75833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.List<java.util.List<byte[]>> f75834c;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof t2.e.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                t2.e$a r5 = (t2.e.a) r5
                java.lang.String r1 = r5.f75832a
                java.lang.String r3 = r4.f75832a
                boolean r1 = java.util.Objects.equals(r3, r1)
                if (r1 == 0) goto L2b
                java.lang.String r1 = r4.f75833b
                java.lang.String r3 = r5.f75833b
                boolean r1 = java.util.Objects.equals(r1, r3)
                if (r1 == 0) goto L2b
                java.util.List<java.util.List<byte[]>> r4 = r4.f75834c
                java.util.List<java.util.List<byte[]>> r5 = r5.f75834c
                boolean r4 = java.util.Objects.equals(r4, r5)
                if (r4 == 0) goto L2b
                return r0
            L2b:
                return r2
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f75833b
                java.util.List<java.util.List<byte[]>> r1 = r2.f75834c
                java.lang.String r2 = r2.f75832a
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
                int r2 = java.util.Objects.hash(r2)
                return r2
        }
    }

    static {
            F.w r0 = new F.w
            r1 = 2
            r0.<init>(r1)
            p392t2.e.f75830a = r0
            t2.d r0 = new t2.d
            r0.<init>()
            p392t2.e.f75831b = r0
            return
    }

    public static p392t2.l a(android.content.Context r5, java.util.List r6) throws android.content.pm.PackageManager.NameNotFoundException {
            java.lang.String r0 = "FontProvider.getFontFamilyResult"
            p415u5.a.b(r0)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L43
            r0.<init>()     // Catch: java.lang.Throwable -> L43
            r1 = 0
        Lb:
            int r2 = r6.size()     // Catch: java.lang.Throwable -> L43
            if (r1 >= r2) goto L3a
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.Throwable -> L43
            t2.f r2 = (p392t2.f) r2     // Catch: java.lang.Throwable -> L43
            android.content.pm.PackageManager r3 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L43
            android.content.res.Resources r4 = r5.getResources()     // Catch: java.lang.Throwable -> L43
            android.content.pm.ProviderInfo r3 = b(r3, r2, r4)     // Catch: java.lang.Throwable -> L43
            if (r3 != 0) goto L2e
            t2.l r5 = new t2.l     // Catch: java.lang.Throwable -> L43
            r5.<init>()     // Catch: java.lang.Throwable -> L43
            android.os.Trace.endSection()
            return r5
        L2e:
            java.lang.String r3 = r3.authority     // Catch: java.lang.Throwable -> L43
            t2.m[] r2 = c(r5, r2, r3)     // Catch: java.lang.Throwable -> L43
            r0.add(r2)     // Catch: java.lang.Throwable -> L43
            int r1 = r1 + 1
            goto Lb
        L3a:
            t2.l r5 = new t2.l     // Catch: java.lang.Throwable -> L43
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L43
            android.os.Trace.endSection()
            return r5
        L43:
            r5 = move-exception
            android.os.Trace.endSection()
            throw r5
    }

    public static android.content.pm.ProviderInfo b(android.content.pm.PackageManager r9, p392t2.f r10, android.content.res.Resources r11) throws android.content.pm.PackageManager.NameNotFoundException {
            java.lang.String r0 = "Found content provider "
            java.lang.String r1 = "No package found for authority: "
            java.lang.String r2 = "FontProvider.getProvider"
            p415u5.a.b(r2)
            java.util.List<java.util.List<byte[]>> r2 = r10.f75838d     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r3 = r10.f75835a
            java.lang.String r10 = r10.f75836b
            r4 = 0
            if (r2 == 0) goto L13
            goto L17
        L13:
            java.util.List r2 = p253m2.e.b(r11, r4)     // Catch: java.lang.Throwable -> Ld9
        L17:
            t2.e$a r11 = new t2.e$a     // Catch: java.lang.Throwable -> Ld9
            r11.<init>()     // Catch: java.lang.Throwable -> Ld9
            r11.f75832a = r3     // Catch: java.lang.Throwable -> Ld9
            r11.f75833b = r10     // Catch: java.lang.Throwable -> Ld9
            r11.f75834c = r2     // Catch: java.lang.Throwable -> Ld9
            F.w<t2.e$a, android.content.pm.ProviderInfo> r5 = p392t2.e.f75830a
            java.lang.Object r6 = r5.c(r11)     // Catch: java.lang.Throwable -> Ld9
            android.content.pm.ProviderInfo r6 = (android.content.pm.ProviderInfo) r6     // Catch: java.lang.Throwable -> Ld9
            if (r6 == 0) goto L30
            android.os.Trace.endSection()
            return r6
        L30:
            android.content.pm.ProviderInfo r6 = r9.resolveContentProvider(r3, r4)     // Catch: java.lang.Throwable -> Ld9
            if (r6 == 0) goto Lc7
            java.lang.String r1 = r6.packageName     // Catch: java.lang.Throwable -> Ld9
            boolean r1 = r1.equals(r10)     // Catch: java.lang.Throwable -> Ld9
            if (r1 == 0) goto Lad
            java.lang.String r10 = r6.packageName     // Catch: java.lang.Throwable -> Ld9
            r0 = 64
            android.content.pm.PackageInfo r9 = r9.getPackageInfo(r10, r0)     // Catch: java.lang.Throwable -> Ld9
            android.content.pm.Signature[] r9 = r9.signatures     // Catch: java.lang.Throwable -> Ld9
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld9
            r10.<init>()     // Catch: java.lang.Throwable -> Ld9
            int r0 = r9.length     // Catch: java.lang.Throwable -> Ld9
            r1 = r4
        L4f:
            if (r1 >= r0) goto L5d
            r3 = r9[r1]     // Catch: java.lang.Throwable -> Ld9
            byte[] r3 = r3.toByteArray()     // Catch: java.lang.Throwable -> Ld9
            r10.add(r3)     // Catch: java.lang.Throwable -> Ld9
            int r1 = r1 + 1
            goto L4f
        L5d:
            t2.d r9 = p392t2.e.f75831b
            java.util.Collections.sort(r10, r9)     // Catch: java.lang.Throwable -> Ld9
            r0 = r4
        L63:
            int r1 = r2.size()     // Catch: java.lang.Throwable -> Ld9
            if (r0 >= r1) goto La8
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld9
            java.lang.Object r3 = r2.get(r0)     // Catch: java.lang.Throwable -> Ld9
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> Ld9
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Ld9
            java.util.Collections.sort(r1, r9)     // Catch: java.lang.Throwable -> Ld9
            int r3 = r10.size()     // Catch: java.lang.Throwable -> Ld9
            int r7 = r1.size()     // Catch: java.lang.Throwable -> Ld9
            if (r3 == r7) goto L82
            goto L9b
        L82:
            r3 = r4
        L83:
            int r7 = r10.size()     // Catch: java.lang.Throwable -> Ld9
            if (r3 >= r7) goto La1
            java.lang.Object r7 = r10.get(r3)     // Catch: java.lang.Throwable -> Ld9
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Throwable -> Ld9
            java.lang.Object r8 = r1.get(r3)     // Catch: java.lang.Throwable -> Ld9
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Throwable -> Ld9
            boolean r7 = java.util.Arrays.equals(r7, r8)     // Catch: java.lang.Throwable -> Ld9
            if (r7 != 0) goto L9e
        L9b:
            int r0 = r0 + 1
            goto L63
        L9e:
            int r3 = r3 + 1
            goto L83
        La1:
            r5.d(r11, r6)     // Catch: java.lang.Throwable -> Ld9
            android.os.Trace.endSection()
            return r6
        La8:
            android.os.Trace.endSection()
            r9 = 0
            return r9
        Lad:
            android.content.pm.PackageManager$NameNotFoundException r9 = new android.content.pm.PackageManager$NameNotFoundException     // Catch: java.lang.Throwable -> Ld9
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld9
            r11.<init>(r0)     // Catch: java.lang.Throwable -> Ld9
            r11.append(r3)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r0 = ", but package was not "
            r11.append(r0)     // Catch: java.lang.Throwable -> Ld9
            r11.append(r10)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> Ld9
            r9.<init>(r10)     // Catch: java.lang.Throwable -> Ld9
            throw r9     // Catch: java.lang.Throwable -> Ld9
        Lc7:
            android.content.pm.PackageManager$NameNotFoundException r9 = new android.content.pm.PackageManager$NameNotFoundException     // Catch: java.lang.Throwable -> Ld9
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld9
            r10.<init>(r1)     // Catch: java.lang.Throwable -> Ld9
            r10.append(r3)     // Catch: java.lang.Throwable -> Ld9
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Ld9
            r9.<init>(r10)     // Catch: java.lang.Throwable -> Ld9
            throw r9     // Catch: java.lang.Throwable -> Ld9
        Ld9:
            r9 = move-exception
            android.os.Trace.endSection()
            throw r9
    }

    public static p392t2.m[] c(android.content.Context r18, p392t2.f r19, java.lang.String r20) {
            r0 = r20
            java.lang.String r1 = "content"
            java.lang.String r2 = "FontProvider.query"
            p415u5.a.b(r2)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L130
            r2.<init>()     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r3 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L130
            r3.<init>()     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r3 = r3.scheme(r1)     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r3 = r3.authority(r0)     // Catch: java.lang.Throwable -> L130
            android.net.Uri r5 = r3.build()     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r3 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L130
            r3.<init>()     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r1 = r3.scheme(r1)     // Catch: java.lang.Throwable -> L130
            android.net.Uri$Builder r0 = r1.authority(r0)     // Catch: java.lang.Throwable -> L130
            java.lang.String r1 = "file"
            android.net.Uri$Builder r0 = r0.appendPath(r1)     // Catch: java.lang.Throwable -> L130
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L130
            android.content.ContentResolver r1 = r18.getContentResolver()     // Catch: java.lang.Throwable -> L130
            android.content.ContentProviderClient r4 = r1.acquireUnstableContentProviderClient(r5)     // Catch: java.lang.Throwable -> L130
            r1 = 0
            java.lang.String r6 = "_id"
            java.lang.String r7 = "file_id"
            java.lang.String r8 = "font_ttc_index"
            java.lang.String r9 = "font_variation_settings"
            java.lang.String r10 = "font_weight"
            java.lang.String r11 = "font_italic"
            java.lang.String r12 = "result_code"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12}     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r3 = "ContentQueryWrapper.query"
            p415u5.a.b(r3)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r7 = "query = ?"
            r3 = r19
            java.lang.String r3 = r3.f75837c     // Catch: java.lang.Throwable -> L11e
            java.lang.String[] r8 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L11e
            if (r4 != 0) goto L63
            goto L6e
        L63:
            r9 = 0
            r10 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9, r10)     // Catch: android.os.RemoteException -> L6e java.lang.Throwable -> L11e
            goto L6e
        L6a:
            r18 = r4
            goto L121
        L6e:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lb2
            if (r1 == 0) goto L105
            int r6 = r1.getCount()     // Catch: java.lang.Throwable -> Lb2
            if (r6 <= 0) goto L105
            java.lang.String r2 = "result_code"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Throwable -> Lb2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb2
            r6.<init>()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r7 = "_id"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = "file_id"
            int r8 = r1.getColumnIndex(r8)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r9 = "font_ttc_index"
            int r9 = r1.getColumnIndex(r9)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r10 = "font_weight"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r11 = "font_italic"
            int r11 = r1.getColumnIndex(r11)     // Catch: java.lang.Throwable -> Lb2
        La2:
            boolean r12 = r1.moveToNext()     // Catch: java.lang.Throwable -> Lb2
            if (r12 == 0) goto L101
            r12 = -1
            if (r2 == r12) goto Lb7
            int r13 = r1.getInt(r2)     // Catch: java.lang.Throwable -> Lb2
            r17 = r13
            goto Lb9
        Lb2:
            r0 = move-exception
            r18 = r4
            goto L125
        Lb7:
            r17 = 0
        Lb9:
            if (r9 == r12) goto Lc1
            int r13 = r1.getInt(r9)     // Catch: java.lang.Throwable -> Lb2
            r14 = r13
            goto Lc2
        Lc1:
            r14 = 0
        Lc2:
            if (r8 != r12) goto Ld2
            r18 = r4
            long r3 = r1.getLong(r7)     // Catch: java.lang.Throwable -> Ld0
            android.net.Uri r3 = android.content.ContentUris.withAppendedId(r5, r3)     // Catch: java.lang.Throwable -> Ld0
        Lce:
            r13 = r3
            goto Ldd
        Ld0:
            r0 = move-exception
            goto L125
        Ld2:
            r18 = r4
            long r3 = r1.getLong(r8)     // Catch: java.lang.Throwable -> Ld0
            android.net.Uri r3 = android.content.ContentUris.withAppendedId(r0, r3)     // Catch: java.lang.Throwable -> Ld0
            goto Lce
        Ldd:
            if (r10 == r12) goto Le5
            int r3 = r1.getInt(r10)     // Catch: java.lang.Throwable -> Ld0
        Le3:
            r15 = r3
            goto Le8
        Le5:
            r3 = 400(0x190, float:5.6E-43)
            goto Le3
        Le8:
            if (r11 == r12) goto Lf4
            int r3 = r1.getInt(r11)     // Catch: java.lang.Throwable -> Ld0
            r4 = 1
            if (r3 != r4) goto Lf4
            r16 = r4
            goto Lf6
        Lf4:
            r16 = 0
        Lf6:
            t2.m r12 = new t2.m     // Catch: java.lang.Throwable -> Ld0
            r12.<init>(r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Ld0
            r6.add(r12)     // Catch: java.lang.Throwable -> Ld0
            r4 = r18
            goto La2
        L101:
            r18 = r4
            r2 = r6
            goto L107
        L105:
            r18 = r4
        L107:
            if (r1 == 0) goto L10c
            r1.close()     // Catch: java.lang.Throwable -> L130
        L10c:
            if (r18 == 0) goto L111
            r18.close()     // Catch: java.lang.Throwable -> L130
        L111:
            r0 = 0
            t2.m[] r0 = new p392t2.m[r0]     // Catch: java.lang.Throwable -> L130
            java.lang.Object[] r0 = r2.toArray(r0)     // Catch: java.lang.Throwable -> L130
            t2.m[] r0 = (p392t2.m[]) r0     // Catch: java.lang.Throwable -> L130
            android.os.Trace.endSection()
            return r0
        L11e:
            r0 = move-exception
            goto L6a
        L121:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Ld0
            throw r0     // Catch: java.lang.Throwable -> Ld0
        L125:
            if (r1 == 0) goto L12a
            r1.close()     // Catch: java.lang.Throwable -> L130
        L12a:
            if (r18 == 0) goto L12f
            r18.close()     // Catch: java.lang.Throwable -> L130
        L12f:
            throw r0     // Catch: java.lang.Throwable -> L130
        L130:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
    }
}
