package ge;

import android.os.Looper;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import java.util.Locale;
import ne.C20856m;
import p129G.C1477b;

/* JADX INFO: renamed from: ge.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18750t {

    /* JADX INFO: renamed from: i */
    public static final Object f60374i = new Object();

    /* JADX INFO: renamed from: a */
    public final C18732b f60375a;

    /* JADX INFO: renamed from: b */
    public final long f60376b;

    /* JADX INFO: renamed from: c */
    public final String f60377c;

    /* JADX INFO: renamed from: g */
    public InterfaceC18748r f60381g;

    /* JADX INFO: renamed from: h */
    public RunnableC18749s f60382h;

    /* JADX INFO: renamed from: e */
    public long f60379e = -1;

    /* JADX INFO: renamed from: f */
    public long f60380f = 0;

    /* JADX INFO: renamed from: d */
    public final HandlerC16861s0 f60378d = new HandlerC16861s0(Looper.getMainLooper());

    public C18750t(long j10, String str) {
        this.f60376b = j10;
        this.f60377c = str;
        this.f60375a = new C18732b("RequestTracker", str);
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
    /* JADX INFO: renamed from: a */
    public final void m24872a(long j10, InterfaceC18748r interfaceC18748r) {
        InterfaceC18748r interfaceC18748r2;
        long j11;
        long j12;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = f60374i;
        synchronized (obj) {
            interfaceC18748r2 = this.f60381g;
            j11 = this.f60379e;
            j12 = this.f60380f;
            this.f60379e = j10;
            this.f60381g = interfaceC18748r;
            this.f60380f = jCurrentTimeMillis;
        }
        if (interfaceC18748r2 != null) {
            interfaceC18748r2.mo7071b(this.f60377c, j11, j12, jCurrentTimeMillis);
        }
        synchronized (obj) {
            try {
                RunnableC18749s runnableC18749s = this.f60382h;
                if (runnableC18749s != null) {
                    this.f60378d.removeCallbacks(runnableC18749s);
                }
                ?? r10 = new Runnable() { // from class: ge.s
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C18750t c18750t = this.f60373a;
                        c18750t.getClass();
                        synchronized (C18750t.f60374i) {
                            try {
                                if (c18750t.m24873b()) {
                                    c18750t.m24876e(15);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                this.f60382h = r10;
                this.f60378d.postDelayed(r10, this.f60376b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24873b() {
        boolean z10;
        synchronized (f60374i) {
            z10 = this.f60379e != -1;
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24874c(long j10) {
        boolean z10;
        synchronized (f60374i) {
            long j11 = this.f60379e;
            z10 = false;
            if (j11 != -1 && j11 == j10) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m24875d(long j10, int i10, C1477b c1477b) {
        synchronized (f60374i) {
            try {
                if (m24874c(j10)) {
                    Locale locale = Locale.ROOT;
                    m24877f(i10, c1477b, "request " + j10 + " completed");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24876e(int i10) {
        synchronized (f60374i) {
            try {
                if (!m24873b()) {
                    return false;
                }
                Locale locale = Locale.ROOT;
                m24877f(i10, null, "clearing request " + this.f60379e);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24877f(int i10, C1477b c1477b, String str) {
        this.f60375a.m24856a(str, new Object[0]);
        Object obj = f60374i;
        synchronized (obj) {
            try {
                if (this.f60381g != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InterfaceC18748r interfaceC18748r = this.f60381g;
                    C20856m.m27427h(interfaceC18748r);
                    interfaceC18748r.mo7070a(this.f60377c, this.f60379e, i10, c1477b, this.f60380f, jCurrentTimeMillis);
                }
                this.f60379e = -1L;
                this.f60381g = null;
                synchronized (obj) {
                    try {
                        RunnableC18749s runnableC18749s = this.f60382h;
                        if (runnableC18749s != null) {
                            this.f60378d.removeCallbacks(runnableC18749s);
                            this.f60382h = null;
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
