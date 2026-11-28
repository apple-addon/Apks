package androidx.fragment.app;

import androidx.lifecycle.AbstractC9187u;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9000S {

    /* JADX INFO: renamed from: b */
    public int f31440b;

    /* JADX INFO: renamed from: c */
    public int f31441c;

    /* JADX INFO: renamed from: d */
    public int f31442d;

    /* JADX INFO: renamed from: e */
    public int f31443e;

    /* JADX INFO: renamed from: f */
    public int f31444f;

    /* JADX INFO: renamed from: g */
    public boolean f31445g;

    /* JADX INFO: renamed from: i */
    public String f31447i;

    /* JADX INFO: renamed from: j */
    public int f31448j;

    /* JADX INFO: renamed from: k */
    public CharSequence f31449k;

    /* JADX INFO: renamed from: l */
    public int f31450l;

    /* JADX INFO: renamed from: m */
    public CharSequence f31451m;

    /* JADX INFO: renamed from: n */
    public ArrayList<String> f31452n;

    /* JADX INFO: renamed from: o */
    public ArrayList<String> f31453o;

    /* JADX INFO: renamed from: q */
    public ArrayList<Runnable> f31455q;

    /* JADX INFO: renamed from: a */
    public final ArrayList<a> f31439a = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public boolean f31446h = true;

    /* JADX INFO: renamed from: p */
    public boolean f31454p = false;

    /* JADX INFO: renamed from: androidx.fragment.app.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f31456a;

        /* JADX INFO: renamed from: b */
        public ComponentCallbacksC9028o f31457b;

        /* JADX INFO: renamed from: c */
        public boolean f31458c;

        /* JADX INFO: renamed from: d */
        public int f31459d;

        /* JADX INFO: renamed from: e */
        public int f31460e;

        /* JADX INFO: renamed from: f */
        public int f31461f;

        /* JADX INFO: renamed from: g */
        public int f31462g;

        /* JADX INFO: renamed from: h */
        public AbstractC9187u.b f31463h;

        /* JADX INFO: renamed from: i */
        public AbstractC9187u.b f31464i;

        public a() {
        }

        public a(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
            this.f31456a = i10;
            this.f31457b = componentCallbacksC9028o;
            this.f31458c = false;
            AbstractC9187u.b bVar = AbstractC9187u.b.RESUMED;
            this.f31463h = bVar;
            this.f31464i = bVar;
        }

        public a(int i10, ComponentCallbacksC9028o componentCallbacksC9028o, int i11) {
            this.f31456a = i10;
            this.f31457b = componentCallbacksC9028o;
            this.f31458c = true;
            AbstractC9187u.b bVar = AbstractC9187u.b.RESUMED;
            this.f31463h = bVar;
            this.f31464i = bVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12266b(a aVar) {
        this.f31439a.add(aVar);
        aVar.f31459d = this.f31440b;
        aVar.f31460e = this.f31441c;
        aVar.f31461f = this.f31442d;
        aVar.f31462g = this.f31443e;
    }

    /* JADX INFO: renamed from: c */
    public final void m12267c(String str) {
        if (!this.f31446h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f31445g = true;
        this.f31447i = str;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo12268d(int i10, ComponentCallbacksC9028o componentCallbacksC9028o, String str, int i11);

    /* JADX INFO: renamed from: e */
    public final void m12269e(int i10, ComponentCallbacksC9028o componentCallbacksC9028o, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo12268d(i10, componentCallbacksC9028o, str, 2);
    }

    /* JADX INFO: renamed from: f */
    public final void m12270f(Runnable runnable) {
        if (this.f31445g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f31446h = false;
        if (this.f31455q == null) {
            this.f31455q = new ArrayList<>();
        }
        this.f31455q.add(runnable);
    }
}
