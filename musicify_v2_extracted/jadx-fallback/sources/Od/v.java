package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends android.database.sqlite.SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f15047c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15048d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.List<Od.v.a> f15049e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f15051b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(android.database.sqlite.SQLiteDatabase r1);
    }

    static {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "INSERT INTO global_log_event_state VALUES ("
            r0.<init>(r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Od.v.f15047c = r0
            r0 = 7
            Od.v.f15048d = r0
            Od.o r1 = new Od.o
            r1.<init>()
            Od.p r2 = new Od.p
            r2.<init>()
            Od.q r3 = new Od.q
            r3.<init>()
            Od.r r4 = new Od.r
            r4.<init>()
            Od.s r5 = new Od.s
            r5.<init>()
            Od.t r6 = new Od.t
            r6.<init>()
            Od.u r7 = new Od.u
            r7.<init>()
            Od.v$a[] r0 = new Od.v.a[r0]
            r8 = 0
            r0[r8] = r1
            r1 = 1
            r0[r1] = r2
            r1 = 2
            r0[r1] = r3
            r1 = 3
            r0[r1] = r4
            r1 = 4
            r0[r1] = r5
            r1 = 5
            r0[r1] = r6
            r1 = 6
            r0[r1] = r7
            java.util.List r0 = java.util.Arrays.asList(r0)
            Od.v.f15049e = r0
            return
    }

    @javax.inject.Inject
    public v(@javax.inject.Named int r2, android.content.Context r3, @javax.inject.Named java.lang.String r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r3, r4, r0, r2)
            r3 = 0
            r1.f15051b = r3
            r1.f15050a = r2
            return
    }

    public static void a(android.database.sqlite.SQLiteDatabase r4, int r5, int r6) {
            java.util.List<Od.v$a> r0 = Od.v.f15049e
            int r1 = r0.size()
            if (r6 > r1) goto L17
        L8:
            if (r5 >= r6) goto L16
            java.lang.Object r1 = r0.get(r5)
            Od.v$a r1 = (Od.v.a) r1
            r1.a(r4)
            int r5 = r5 + 1
            goto L8
        L16:
            return
        L17:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Migration from "
            java.lang.String r2 = " to "
            java.lang.String r3 = " was requested, but cannot be performed. Only "
            java.lang.StringBuilder r5 = A.e.d(r1, r5, r2, r6, r3)
            int r6 = r0.size()
            r5.append(r6)
            java.lang.String r6 = " migrations are provided"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(android.database.sqlite.SQLiteDatabase r3) {
            r2 = this;
            r0 = 1
            r2.f15051b = r0
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.String r1 = "PRAGMA busy_timeout=0;"
            android.database.Cursor r2 = r3.rawQuery(r1, r2)
            r2.close()
            r3.setForeignKeyConstraintsEnabled(r0)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r2) {
            r1 = this;
            boolean r0 = r1.f15051b
            if (r0 != 0) goto L7
            r1.onConfigure(r2)
        L7:
            r0 = 0
            int r1 = r1.f15050a
            a(r2, r0, r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            java.lang.String r2 = "DROP TABLE events"
            r1.execSQL(r2)
            java.lang.String r2 = "DROP TABLE event_metadata"
            r1.execSQL(r2)
            java.lang.String r2 = "DROP TABLE transport_contexts"
            r1.execSQL(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS event_payloads"
            r1.execSQL(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS log_event_dropped"
            r1.execSQL(r2)
            java.lang.String r2 = "DROP TABLE IF EXISTS global_log_event_state"
            r1.execSQL(r2)
            boolean r2 = r0.f15051b
            if (r2 != 0) goto L25
            r0.onConfigure(r1)
        L25:
            r0 = 0
            a(r1, r0, r3)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(android.database.sqlite.SQLiteDatabase r2) {
            r1 = this;
            boolean r0 = r1.f15051b
            if (r0 != 0) goto L7
            r1.onConfigure(r2)
        L7:
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r2, int r3, int r4) {
            r1 = this;
            boolean r0 = r1.f15051b
            if (r0 != 0) goto L7
            r1.onConfigure(r2)
        L7:
            a(r2, r3, r4)
            return
    }
}
