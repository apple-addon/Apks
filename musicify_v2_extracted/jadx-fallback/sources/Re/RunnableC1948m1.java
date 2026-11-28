package Re;

/* JADX INFO: renamed from: Re.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1948m1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.V0 f17999b;

    public RunnableC1948m1(Re.V0 r1, Re.k4 r2) {
            r0 = this;
            r0.<init>()
            r0.f17998a = r2
            r0.f17999b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.V0 r0 = r8.f17999b
            Re.c4 r1 = r0.f17654f
            r1.i0()
            java.lang.String r1 = "app_id=?"
            Re.c4 r0 = r0.f17654f
            java.util.ArrayList r2 = r0.f17757a0
            if (r2 == 0) goto L1b
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f17759b0 = r2
            java.util.ArrayList r3 = r0.f17757a0
            r2.addAll(r3)
        L1b:
            Re.o r2 = r0.f17760c
            Re.c4.t(r2)
            Re.k4 r8 = r8.f17998a
            java.lang.String r3 = r8.f17942a
            p283ne.C5538m.h(r3)
            p283ne.C5538m.e(r3)
            r2.g()
            r2.m()
            android.database.sqlite.SQLiteDatabase r4 = r2.p()     // Catch: android.database.sqlite.SQLiteException -> La4
            java.lang.String[] r5 = new java.lang.String[]{r3}     // Catch: android.database.sqlite.SQLiteException -> La4
            java.lang.String r6 = "apps"
            int r6 = r4.delete(r6, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            java.lang.String r7 = "events"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "events_snapshot"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "user_attributes"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "conditional_properties"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "raw_events"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "raw_events_metadata"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "queue"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "audience_filter_values"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "main_event_params"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "default_event_params"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "trigger_uris"
            int r7 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r7
            java.lang.String r7 = "upload_queue"
            int r1 = r4.delete(r7, r1, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            int r6 = r6 + r1
            if (r6 <= 0) goto Lb4
            Re.m0 r1 = r2.j()     // Catch: android.database.sqlite.SQLiteException -> La4
            Re.o0 r1 = r1.f17987H     // Catch: android.database.sqlite.SQLiteException -> La4
            java.lang.String r4 = "Reset analytics data. app, records"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)     // Catch: android.database.sqlite.SQLiteException -> La4
            r1.c(r4, r3, r5)     // Catch: android.database.sqlite.SQLiteException -> La4
            goto Lb4
        La4:
            r1 = move-exception
            Re.m0 r2 = r2.j()
            Re.n0 r3 = Re.C1947m0.m(r3)
            Re.o0 r2 = r2.f17991f
            java.lang.String r4 = "Error resetting analytics data. appId, error"
            r2.c(r4, r3, r1)
        Lb4:
            boolean r1 = r8.f17956h
            if (r1 == 0) goto Lbb
            r0.X(r8)
        Lbb:
            return
    }
}
