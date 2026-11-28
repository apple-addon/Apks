package S5;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.Unit;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V5.c f19128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f19129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f19130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet<Q5.a<T>> f19131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f19132e;

    public i(Context context, V5.c cVar) {
        this.f19128a = cVar;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        this.f19129b = applicationContext;
        this.f19130c = new Object();
        this.f19131d = new LinkedHashSet<>();
    }

    public abstract T a();

    public final void b(T t9) {
        synchronized (this.f19130c) {
            T t10 = this.f19132e;
            if (t10 == null || !t10.equals(t9)) {
                this.f19132e = t9;
                this.f19128a.f23502d.execute(new h(v.M0(this.f19131d), 0, this));
                Unit unit = Unit.f62964a;
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
