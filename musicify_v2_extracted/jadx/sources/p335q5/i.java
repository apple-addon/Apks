package p335q5;

import android.database.sqlite.SQLiteStatement;
import p316p5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f69398b;

    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f69398b = sQLiteStatement;
    }

    @Override // p316p5.f
    public final void d() {
        this.f69398b.execute();
    }
}
