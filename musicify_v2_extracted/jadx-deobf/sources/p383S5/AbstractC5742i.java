package p383S5;

import android.content.Context;
import bi.C10083v;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p341Q5.InterfaceC4728a;
import p443V5.C7046c;

/* JADX INFO: renamed from: S5.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5742i<T> {

    /* JADX INFO: renamed from: a */
    public final C7046c f19373a;

    /* JADX INFO: renamed from: b */
    public final Context f19374b;

    /* JADX INFO: renamed from: c */
    public final Object f19375c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet<InterfaceC4728a<T>> f19376d;

    /* JADX INFO: renamed from: e */
    public T f19377e;

    public AbstractC5742i(Context context, C7046c c7046c) {
        this.f19373a = c7046c;
        Context applicationContext = context.getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        this.f19374b = applicationContext;
        this.f19375c = new Object();
        this.f19376d = new LinkedHashSet<>();
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo8294a();

    /* JADX INFO: renamed from: b */
    public final void m8299b(T t9) {
        synchronized (this.f19375c) {
            T t10 = this.f19377e;
            if (t10 == null || !t10.equals(t9)) {
                this.f19377e = t9;
                this.f19373a.f23806d.execute(new RunnableC5741h(C10083v.m14426M0(this.f19376d), 0, this));
                Unit unit = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo8297c();

    /* JADX INFO: renamed from: d */
    public abstract void mo8298d();
}
