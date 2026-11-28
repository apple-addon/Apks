package p278N4;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: N4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3828i {

    /* JADX INFO: renamed from: a */
    public final Context f12952a;

    /* JADX INFO: renamed from: b */
    public final d f12953b;

    /* JADX INFO: renamed from: c */
    public final c f12954c = new c();

    /* JADX INFO: renamed from: d */
    public a f12955d;

    /* JADX INFO: renamed from: e */
    public C3827h f12956e;

    /* JADX INFO: renamed from: f */
    public boolean f12957f;

    /* JADX INFO: renamed from: g */
    public C3830k f12958g;

    /* JADX INFO: renamed from: h */
    public boolean f12959h;

    /* JADX INFO: renamed from: N4.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
    }

    /* JADX INFO: renamed from: N4.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends e {

        /* JADX INFO: renamed from: a */
        public final Object f12960a = new Object();

        /* JADX INFO: renamed from: b */
        public Executor f12961b;

        /* JADX INFO: renamed from: c */
        public C3820a.a f12962c;

        /* JADX INFO: renamed from: d */
        public C3826g f12963d;

        /* JADX INFO: renamed from: e */
        public ArrayList f12964e;

        /* JADX INFO: renamed from: N4.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final C3826g f12965a;

            /* JADX INFO: renamed from: b */
            public final int f12966b;

            /* JADX INFO: renamed from: c */
            public final boolean f12967c;

            /* JADX INFO: renamed from: d */
            public final boolean f12968d;

            /* JADX INFO: renamed from: e */
            public final boolean f12969e;

            public a(C3826g c3826g, int i10, boolean z10, boolean z11, boolean z12) {
                this.f12965a = c3826g;
                this.f12966b = i10;
                this.f12967c = z10;
                this.f12968d = z11;
                this.f12969e = z12;
            }
        }

        /* JADX INFO: renamed from: j */
        public String mo5866j() {
            return null;
        }

        /* JADX INFO: renamed from: k */
        public String mo5867k() {
            return null;
        }

        /* JADX INFO: renamed from: l */
        public final void m5868l(final C3826g c3826g, final ArrayList arrayList) {
            if (c3826g == null) {
                throw new NullPointerException("groupRoute must not be null");
            }
            synchronized (this.f12960a) {
                try {
                    Executor executor = this.f12961b;
                    if (executor != null) {
                        final C3820a.a aVar = this.f12962c;
                        executor.execute(new Runnable() { // from class: N4.j
                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC3828i.b bVar = this.f12974a;
                                bVar.getClass();
                                aVar.m5835a(bVar, c3826g, arrayList);
                            }
                        });
                    } else {
                        this.f12963d = c3826g;
                        this.f12964e = new ArrayList(arrayList);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public abstract void mo5850m(String str);

        /* JADX INFO: renamed from: n */
        public abstract void mo5851n(String str);

        /* JADX INFO: renamed from: o */
        public abstract void mo5852o(ArrayList arrayList);
    }

    /* JADX INFO: renamed from: N4.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            AbstractC3828i abstractC3828i = AbstractC3828i.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                abstractC3828i.f12957f = false;
                abstractC3828i.mo5842e(abstractC3828i.f12956e);
                return;
            }
            abstractC3828i.f12959h = false;
            a aVar = abstractC3828i.f12955d;
            if (aVar != null) {
                C3830k c3830k = abstractC3828i.f12958g;
                C3820a c3820a = C3820a.this;
                C3832m.f fVarM5820d = c3820a.m5820d(abstractC3828i);
                if (fVarM5820d != null) {
                    c3820a.m5832p(fVarM5820d, c3830k);
                }
            }
        }
    }

    /* JADX INFO: renamed from: N4.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final ComponentName f12971a;

        public d(ComponentName componentName) {
            this.f12971a = componentName;
        }

        public final String toString() {
            return "ProviderMetadata{ componentName=" + this.f12971a.flattenToShortString() + " }";
        }
    }

    /* JADX INFO: renamed from: N4.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: b */
        public static final f f12972b = new f(new Bundle());

        /* JADX INFO: renamed from: a */
        public final Bundle f12973a;

        public f(Bundle bundle) {
            this.f12973a = new Bundle(bundle);
        }
    }

    public AbstractC3828i(Context context, d dVar) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.f12952a = context;
        if (dVar == null) {
            this.f12953b = new d(new ComponentName(context, getClass()));
        } else {
            this.f12953b = dVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public b mo5839a(String str, f fVar) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    /* JADX INFO: renamed from: b */
    public e mo5840b(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    /* JADX INFO: renamed from: c */
    public e mo5863c(String str, f fVar) {
        return mo5840b(str);
    }

    /* JADX INFO: renamed from: d */
    public e mo5841d(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return mo5863c(str, f.f12972b);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    /* JADX INFO: renamed from: f */
    public final void m5864f(C3830k c3830k) {
        C3832m.m5878b();
        if (this.f12958g != c3830k) {
            this.f12958g = c3830k;
            if (this.f12959h) {
                return;
            }
            this.f12959h = true;
            this.f12954c.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5865g(C3827h c3827h) {
        C3832m.m5878b();
        if (Objects.equals(this.f12956e, c3827h)) {
            return;
        }
        this.f12956e = c3827h;
        if (this.f12957f) {
            return;
        }
        this.f12957f = true;
        this.f12954c.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: N4.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
        /* JADX INFO: renamed from: h */
        public void mo5871h(int i10) {
            mo5870g();
        }

        /* JADX INFO: renamed from: d */
        public void mo5847d() {
        }

        /* JADX INFO: renamed from: e */
        public void mo5869e() {
        }

        @Deprecated
        /* JADX INFO: renamed from: g */
        public void mo5870g() {
        }

        /* JADX INFO: renamed from: f */
        public void mo5848f(int i10) {
        }

        /* JADX INFO: renamed from: i */
        public void mo5849i(int i10) {
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo5842e(C3827h c3827h) {
    }
}
