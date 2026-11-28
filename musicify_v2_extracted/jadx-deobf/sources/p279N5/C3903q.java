package p279N5;

import android.content.Context;
import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3903q extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public final Context f13276c;

    public C3903q(Context context, int i10, int i11) {
        super(i10, i11);
        this.f13276c = context;
    }

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        if (this.f60616b >= 10) {
            db2.mo28220q0(new Object[]{"reschedule_needed", 1});
        } else {
            this.f13276c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
