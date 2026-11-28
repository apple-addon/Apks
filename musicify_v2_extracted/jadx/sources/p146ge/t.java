package p146ge;

import G.b;
import android.os.Looper;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.Locale;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f58814i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4993b f58815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f58816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58817c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f58821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f58822h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f58819e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f58820f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HandlerC4496s0 f58818d = new HandlerC4496s0(Looper.getMainLooper());

    public t(long j10, String str) {
        this.f58816b = j10;
        this.f58817c = str;
        this.f58815a = new C4993b("RequestTracker", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [ge.s, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(long j10, r rVar) {
        r rVar2;
        long j11;
        long j12;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = f58814i;
        synchronized (obj) {
            rVar2 = this.f58821g;
            j11 = this.f58819e;
            j12 = this.f58820f;
            this.f58819e = j10;
            this.f58821g = rVar;
            this.f58820f = jCurrentTimeMillis;
        }
        if (rVar2 != null) {
            rVar2.b(this.f58817c, j11, j12, jCurrentTimeMillis);
        }
        synchronized (obj) {
            try {
                s sVar = this.f58822h;
                if (sVar != null) {
                    this.f58818d.removeCallbacks(sVar);
                }
                ?? r10 = new Runnable() { // from class: ge.s
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        t tVar = this.f58813a;
                        tVar.getClass();
                        synchronized (t.f58814i) {
                            try {
                                if (tVar.b()) {
                                    tVar.e(15);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                this.f58822h = r10;
                this.f58818d.postDelayed(r10, this.f58816b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (f58814i) {
            z10 = this.f58819e != -1;
        }
        return z10;
    }

    public final boolean c(long j10) {
        boolean z10;
        synchronized (f58814i) {
            long j11 = this.f58819e;
            z10 = false;
            if (j11 != -1 && j11 == j10) {
                z10 = true;
            }
        }
        return z10;
    }

    public final void d(long j10, int i10, b bVar) {
        synchronized (f58814i) {
            try {
                if (c(j10)) {
                    Locale locale = Locale.ROOT;
                    f(i10, bVar, "request " + j10 + " completed");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean e(int i10) {
        synchronized (f58814i) {
            try {
                if (!b()) {
                    return false;
                }
                Locale locale = Locale.ROOT;
                f(i10, null, "clearing request " + this.f58819e);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void f(int i10, b bVar, String str) {
        this.f58815a.a(str, new Object[0]);
        Object obj = f58814i;
        synchronized (obj) {
            try {
                if (this.f58821g != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    r rVar = this.f58821g;
                    C5538m.h(rVar);
                    rVar.a(this.f58817c, this.f58819e, i10, bVar, this.f58820f, jCurrentTimeMillis);
                }
                this.f58819e = -1L;
                this.f58821g = null;
                synchronized (obj) {
                    try {
                        s sVar = this.f58822h;
                        if (sVar != null) {
                            this.f58818d.removeCallbacks(sVar);
                            this.f58822h = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
