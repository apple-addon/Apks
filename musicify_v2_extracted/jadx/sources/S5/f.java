package S5;

import M5.r;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T> extends i<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f19123f;

    public f(Context context, V5.c cVar) {
        super(context, cVar);
        this.f19123f = new e(this);
    }

    @Override // S5.i
    public final void c() {
        r rVarA = r.a();
        int i10 = g.f19124a;
        rVarA.getClass();
        this.f19129b.registerReceiver(this.f19123f, e());
    }

    @Override // S5.i
    public final void d() {
        r rVarA = r.a();
        int i10 = g.f19124a;
        rVarA.getClass();
        this.f19129b.unregisterReceiver(this.f19123f);
    }

    public abstract IntentFilter e();

    public abstract void f(Intent intent);
}
