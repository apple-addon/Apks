package N5;

import android.content.Context;

/* JADX INFO: renamed from: N5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1666q extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f13111c;

    public C1666q(Context context, int i10, int i11) {
        super(i10, i11);
        this.f13111c = context;
    }

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        if (this.f59056b >= 10) {
            db2.q0(new Object[]{"reschedule_needed", 1});
        } else {
            this.f13111c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
