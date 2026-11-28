package Re;

/* JADX INFO: renamed from: Re.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1980t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f18113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f18114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.C1956o f18115c;

    public C1980t(Re.C1956o r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f18115c = r1
            p283ne.C5538m.e(r2)
            r0.f18113a = r2
            r1 = -1
            r0.f18114b = r1
            return
    }

    public C1980t(Re.C1956o r2, java.lang.String r3, long r4) {
            r1 = this;
            r1.<init>()
            r1.f18115c = r2
            p283ne.C5538m.e(r3)
            r1.f18113a = r3
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            r4 = -1
            java.lang.String r0 = "select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1"
            long r2 = r2.r(r4, r0, r3)
            r1.f18114b = r2
            return
    }

    public final java.util.List<Re.r> a() {
            r21 = this;
            r1 = r21
            Re.o r2 = r1.f18115c
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r7 = "app_id = ? and rowid > ?"
            long r4 = r1.f18114b
            java.lang.String r0 = java.lang.String.valueOf(r4)
            java.lang.String r13 = r1.f18113a
            java.lang.String[] r8 = new java.lang.String[]{r13, r0}
            r14 = 0
            android.database.sqlite.SQLiteDatabase r4 = r2.p()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            java.lang.String r5 = "raw_events"
            java.lang.String r15 = "rowid"
            java.lang.String r16 = "name"
            java.lang.String r17 = "timestamp"
            java.lang.String r18 = "metadata_fingerprint"
            java.lang.String r19 = "data"
            java.lang.String r20 = "realtime"
            java.lang.String[] r6 = new java.lang.String[]{r15, r16, r17, r18, r19, r20}     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            java.lang.String r11 = "rowid"
            java.lang.String r12 = "1000"
            r9 = 0
            r10 = 0
            android.database.Cursor r14 = r4.query(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            boolean r0 = r14.moveToFirst()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            if (r0 != 0) goto L4a
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r14.close()
            return r0
        L44:
            r0 = move-exception
            goto Ldb
        L47:
            r0 = move-exception
            goto Lc6
        L4a:
            r0 = 0
            long r5 = r14.getLong(r0)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r4 = 3
            long r7 = r14.getLong(r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r4 = 5
            long r9 = r14.getLong(r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r11 = 1
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r9 = 1
            if (r4 != 0) goto L61
            r0 = r9
        L61:
            r4 = 4
            byte[] r4 = r14.getBlob(r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            long r10 = r1.f18114b     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            int r10 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r10 <= 0) goto L6e
            r1.f18114b = r5     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
        L6e:
            com.google.android.gms.internal.measurement.J1$a r10 = com.google.android.gms.internal.measurement.J1.G()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47 java.io.IOException -> Lac
            com.google.android.gms.internal.measurement.t3$b r4 = Re.j4.y(r10, r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47 java.io.IOException -> Lac
            com.google.android.gms.internal.measurement.J1$a r4 = (com.google.android.gms.internal.measurement.J1.a) r4     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47 java.io.IOException -> Lac
            java.lang.String r9 = r14.getString(r9)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            if (r9 == 0) goto L7f
            goto L81
        L7f:
            java.lang.String r9 = ""
        L81:
            r4.k()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r10 = r4.f53885b     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            com.google.android.gms.internal.measurement.J1 r10 = (com.google.android.gms.internal.measurement.J1) r10     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            com.google.android.gms.internal.measurement.J1.B(r10, r9)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r9 = 2
            long r9 = r14.getLong(r9)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r4.k()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            MessageType extends com.google.android.gms.internal.measurement.t3<MessageType, BuilderType> r11 = r4.f53885b     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            com.google.android.gms.internal.measurement.J1 r11 = (com.google.android.gms.internal.measurement.J1) r11     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            com.google.android.gms.internal.measurement.J1.D(r9, r11)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r9 = r4
            Re.r r4 = new Re.r     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            com.google.android.gms.internal.measurement.t3 r9 = r9.i()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r10 = r9
            com.google.android.gms.internal.measurement.J1 r10 = (com.google.android.gms.internal.measurement.J1) r10     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r9 = r0
            r4.<init>(r5, r7, r9, r10)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r3.add(r4)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            goto Lbc
        Lac:
            r0 = move-exception
            Re.m0 r4 = r2.j()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            java.lang.String r5 = "Data loss. Failed to merge raw event. appId"
            Re.n0 r6 = Re.C1947m0.m(r13)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            r4.c(r5, r6, r0)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
        Lbc:
            boolean r0 = r14.moveToNext()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L47
            if (r0 != 0) goto L4a
            r14.close()
            goto Lda
        Lc6:
            Re.m0 r1 = r2.j()     // Catch: java.lang.Throwable -> L44
            Re.o0 r1 = r1.f17991f     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "Data loss. Error querying raw events batch. appId"
            Re.n0 r4 = Re.C1947m0.m(r13)     // Catch: java.lang.Throwable -> L44
            r1.c(r2, r4, r0)     // Catch: java.lang.Throwable -> L44
            if (r14 == 0) goto Lda
            r14.close()
        Lda:
            return r3
        Ldb:
            if (r14 == 0) goto Le0
            r14.close()
        Le0:
            throw r0
    }
}
