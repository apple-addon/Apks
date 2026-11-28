package p335q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p316p5.e f69369a;

    public /* synthetic */ b(p316p5.e r1) {
            r0 = this;
            r0.<init>()
            r0.f69369a = r1
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            android.database.sqlite.SQLiteDatabase r1 = (android.database.sqlite.SQLiteDatabase) r1
            android.database.sqlite.SQLiteCursorDriver r2 = (android.database.sqlite.SQLiteCursorDriver) r2
            java.lang.String r3 = (java.lang.String) r3
            android.database.sqlite.SQLiteQuery r4 = (android.database.sqlite.SQLiteQuery) r4
            q5.h r1 = new q5.h
            kotlin.jvm.internal.l.d(r4)
            r1.<init>(r4)
            p5.e r0 = r0.f69369a
            r0.a(r1)
            android.database.sqlite.SQLiteCursor r0 = new android.database.sqlite.SQLiteCursor
            r0.<init>(r2, r3, r4)
            return r0
    }
}
