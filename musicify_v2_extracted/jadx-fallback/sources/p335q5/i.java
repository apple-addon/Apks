package p335q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends p335q5.h implements p316p5.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.database.sqlite.SQLiteStatement f69398b;

    public i(android.database.sqlite.SQLiteStatement r1) {
            r0 = this;
            r0.<init>(r1)
            r0.f69398b = r1
            return
    }

    @Override // p316p5.f
    public final void d() {
            r0 = this;
            android.database.sqlite.SQLiteStatement r0 = r0.f69398b
            r0.execute()
            return
    }
}
