package N4;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f12796c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f12797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f12798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f12800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12801h;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f12802a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Executor f12803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public N4.a.C0122a f12804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g f12805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ArrayList f12806e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final g f12807a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f12808b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f12809c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f12810d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f12811e;

            public a(g gVar, int i10, boolean z10, boolean z11, boolean z12) {
                this.f12807a = gVar;
                this.f12808b = i10;
                this.f12809c = z10;
                this.f12810d = z11;
                this.f12811e = z12;
            }
        }

        public String j() {
            return null;
        }

        public String k() {
            return null;
        }

        public final void l(final g gVar, final ArrayList arrayList) {
            if (gVar == null) {
                throw new NullPointerException("groupRoute must not be null");
            }
            synchronized (this.f12802a) {
                try {
                    Executor executor = this.f12803b;
                    if (executor != null) {
                        final N4.a.C0122a c0122a = this.f12804c;
                        executor.execute(new Runnable() { // from class: N4.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                i.b bVar = this.f12816a;
                                bVar.getClass();
                                c0122a.a(bVar, gVar, arrayList);
                            }
                        });
                    } else {
                        this.f12805d = gVar;
                        this.f12806e = new ArrayList(arrayList);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public abstract void m(String str);

        public abstract void n(String str);

        public abstract void o(ArrayList arrayList);
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            i iVar = i.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                iVar.f12799f = false;
                iVar.e(iVar.f12798e);
                return;
            }
            iVar.f12801h = false;
            a aVar = iVar.f12797d;
            if (aVar != null) {
                k kVar = iVar.f12800g;
                N4.a aVar2 = N4.a.this;
                m.f fVarD = aVar2.d(iVar);
                if (fVarD != null) {
                    aVar2.p(fVarD, kVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f12813a;

        public d(ComponentName componentName) {
            this.f12813a = componentName;
        }

        public final String toString() {
            return "ProviderMetadata{ componentName=" + this.f12813a.flattenToShortString() + " }";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f12814b = new f(new Bundle());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f12815a;

        public f(Bundle bundle) {
            this.f12815a = new Bundle(bundle);
        }
    }

    public i(Context context, d dVar) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.f12794a = context;
        if (dVar == null) {
            this.f12795b = new d(new ComponentName(context, getClass()));
        } else {
            this.f12795b = dVar;
        }
    }

    public b a(String str, f fVar) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    public e b(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    public e c(String str, f fVar) {
        return b(str);
    }

    public e d(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return c(str, f.f12814b);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public final void f(k kVar) {
        m.b();
        if (this.f12800g != kVar) {
            this.f12800g = kVar;
            if (this.f12801h) {
                return;
            }
            this.f12801h = true;
            this.f12796c.sendEmptyMessage(1);
        }
    }

    public final void g(h hVar) {
        m.b();
        if (Objects.equals(this.f12798e, hVar)) {
            return;
        }
        this.f12798e = hVar;
        if (this.f12799f) {
            return;
        }
        this.f12799f = true;
        this.f12796c.sendEmptyMessage(2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        public void h(int i10) {
            g();
        }

        public void d() {
        }

        public void e() {
        }

        @Deprecated
        public void g() {
        }

        public void f(int i10) {
        }

        public void i(int i10) {
        }
    }

    public void e(h hVar) {
    }
}
