package Re;

/* JADX INFO: renamed from: Re.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2000x {
    public static java.util.HashSet a(android.database.sqlite.SQLiteDatabase r3, java.lang.String r4) {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SELECT * FROM "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " LIMIT 0"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            android.database.Cursor r3 = r3.rawQuery(r4, r1)
            java.lang.String[] r4 = r3.getColumnNames()     // Catch: java.lang.Throwable -> L28
            java.util.Collections.addAll(r0, r4)     // Catch: java.lang.Throwable -> L28
            r3.close()
            return r0
        L28:
            r4 = move-exception
            r3.close()
            throw r4
    }

    public static void b(Re.C1947m0 r2, android.database.sqlite.SQLiteDatabase r3) {
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.getPath()
            int r1 = com.google.android.gms.internal.measurement.AbstractC4574c0.f53697a
            r0.<init>(r3)
            r3 = 0
            boolean r1 = r0.setReadable(r3, r3)
            Re.o0 r2 = r2.f17994j
            if (r1 != 0) goto L19
            java.lang.String r1 = "Failed to turn off database read permission"
            r2.b(r1)
        L19:
            boolean r3 = r0.setWritable(r3, r3)
            if (r3 != 0) goto L24
            java.lang.String r3 = "Failed to turn off database write permission"
            r2.b(r3)
        L24:
            r3 = 1
            boolean r1 = r0.setReadable(r3, r3)
            if (r1 != 0) goto L30
            java.lang.String r1 = "Failed to turn on database read permission for owner"
            r2.b(r1)
        L30:
            boolean r3 = r0.setWritable(r3, r3)
            if (r3 != 0) goto L3b
            java.lang.String r3 = "Failed to turn on database write permission for owner"
            r2.b(r3)
        L3b:
            return
    }

    public static void c(Re.C1947m0 r14, android.database.sqlite.SQLiteDatabase r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String[] r19) throws android.database.sqlite.SQLiteException {
            r9 = r16
            r10 = r19
            Re.o0 r11 = r14.f17994j
            r12 = 0
            r13 = 0
            java.lang.String r2 = "SQLITE_MASTER"
            java.lang.String r0 = "name"
            java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L26 android.database.sqlite.SQLiteException -> L2a
            java.lang.String r4 = "name=?"
            java.lang.String[] r5 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L26 android.database.sqlite.SQLiteException -> L2a
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r15
            android.database.Cursor r13 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L26 android.database.sqlite.SQLiteException -> L2a
            boolean r0 = r13.moveToFirst()     // Catch: java.lang.Throwable -> L26 android.database.sqlite.SQLiteException -> L2a
            r13.close()
            goto L36
        L26:
            r0 = move-exception
            r14 = r0
            goto La7
        L2a:
            r0 = move-exception
            java.lang.String r2 = "Error querying for table"
            r11.c(r2, r9, r0)     // Catch: java.lang.Throwable -> L26
            if (r13 == 0) goto L35
            r13.close()
        L35:
            r0 = r12
        L36:
            if (r0 != 0) goto L3d
            r2 = r17
            r15.execSQL(r2)
        L3d:
            java.util.HashSet r0 = a(r15, r16)     // Catch: android.database.sqlite.SQLiteException -> L74
            java.lang.String r2 = ","
            r3 = r18
            java.lang.String[] r2 = r3.split(r2)     // Catch: android.database.sqlite.SQLiteException -> L74
            int r3 = r2.length     // Catch: android.database.sqlite.SQLiteException -> L74
            r4 = r12
        L4b:
            if (r4 >= r3) goto L76
            r5 = r2[r4]     // Catch: android.database.sqlite.SQLiteException -> L74
            boolean r6 = r0.remove(r5)     // Catch: android.database.sqlite.SQLiteException -> L74
            if (r6 == 0) goto L58
            int r4 = r4 + 1
            goto L4b
        L58:
            android.database.sqlite.SQLiteException r0 = new android.database.sqlite.SQLiteException     // Catch: android.database.sqlite.SQLiteException -> L74
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.database.sqlite.SQLiteException -> L74
            java.lang.String r2 = "Table "
            r1.<init>(r2)     // Catch: android.database.sqlite.SQLiteException -> L74
            r1.append(r9)     // Catch: android.database.sqlite.SQLiteException -> L74
            java.lang.String r2 = " is missing required column: "
            r1.append(r2)     // Catch: android.database.sqlite.SQLiteException -> L74
            r1.append(r5)     // Catch: android.database.sqlite.SQLiteException -> L74
            java.lang.String r1 = r1.toString()     // Catch: android.database.sqlite.SQLiteException -> L74
            r0.<init>(r1)     // Catch: android.database.sqlite.SQLiteException -> L74
            throw r0     // Catch: android.database.sqlite.SQLiteException -> L74
        L74:
            r0 = move-exception
            goto L9f
        L76:
            if (r10 == 0) goto L8d
        L78:
            int r2 = r10.length     // Catch: android.database.sqlite.SQLiteException -> L74
            if (r12 >= r2) goto L8d
            r2 = r10[r12]     // Catch: android.database.sqlite.SQLiteException -> L74
            boolean r2 = r0.remove(r2)     // Catch: android.database.sqlite.SQLiteException -> L74
            if (r2 != 0) goto L8a
            int r2 = r12 + 1
            r2 = r10[r2]     // Catch: android.database.sqlite.SQLiteException -> L74
            r15.execSQL(r2)     // Catch: android.database.sqlite.SQLiteException -> L74
        L8a:
            int r12 = r12 + 2
            goto L78
        L8d:
            boolean r1 = r0.isEmpty()     // Catch: android.database.sqlite.SQLiteException -> L74
            if (r1 != 0) goto L9e
            java.lang.String r1 = "Table has extra columns. table, columns"
            java.lang.String r2 = ", "
            java.lang.String r0 = android.text.TextUtils.join(r2, r0)     // Catch: android.database.sqlite.SQLiteException -> L74
            r11.c(r1, r9, r0)     // Catch: android.database.sqlite.SQLiteException -> L74
        L9e:
            return
        L9f:
            java.lang.String r1 = "Failed to verify columns on table that was just created"
            Re.o0 r14 = r14.f17991f
            r14.a(r9, r1)
            throw r0
        La7:
            if (r13 == 0) goto Lac
            r13.close()
        Lac:
            throw r14
    }
}
