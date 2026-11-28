package p826q5;

import android.database.sqlite.SQLiteStatement;
import p812p5.InterfaceC21522f;

/* JADX INFO: renamed from: q5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21855i extends C21854h implements InterfaceC21522f {

    /* JADX INFO: renamed from: b */
    public final SQLiteStatement f71103b;

    public C21855i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f71103b = sQLiteStatement;
    }

    @Override // p812p5.InterfaceC21522f
    /* JADX INFO: renamed from: d */
    public final void mo28222d() {
        this.f71103b.execute();
    }
}
