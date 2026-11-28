package N5;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f12977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M5.j f12979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<? extends M5.E> f12980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12983h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M5.w f12984j;

    static {
        M5.r.b("WorkContinuationImpl");
    }

    public C() {
        throw null;
    }

    public C(Z z10, String str, M5.j jVar, List list) {
        super(4);
        this.f12977b = z10;
        this.f12978c = str;
        this.f12979d = jVar;
        this.f12980e = list;
        this.f12981f = new ArrayList(list.size());
        this.f12982g = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (jVar == M5.j.REPLACE && ((M5.E) list.get(i10)).f12241b.f22188u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((M5.E) list.get(i10)).f12240a.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            this.f12981f.add(string);
            this.f12982g.add(string);
        }
    }

    public static HashSet i1(C c10) {
        HashSet hashSet = new HashSet();
        c10.getClass();
        return hashSet;
    }

    public final M5.v h1() {
        if (this.f12983h) {
            M5.r rVarA = M5.r.a();
            TextUtils.join(", ", this.f12981f);
            rVarA.getClass();
        } else {
            Z z10 = this.f12977b;
            this.f12984j = M5.z.a(z10.f13010b.f34061m, "EnqueueRunnable_" + this.f12979d.name(), z10.f13012d.b(), new B(this, 0));
        }
        return this.f12984j;
    }
}
