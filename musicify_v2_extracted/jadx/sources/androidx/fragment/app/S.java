package androidx.fragment.app;

import androidx.lifecycle.AbstractC2922u;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30985g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f30987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f30989k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f30990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f30991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<String> f30992o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<Runnable> f30994q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f30979a = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30986h = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30993p = false;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ComponentCallbacksC2867o f30996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31001g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public AbstractC2922u.b f31002h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public AbstractC2922u.b f31003i;

        public a() {
        }

        public a(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
            this.f30995a = i10;
            this.f30996b = componentCallbacksC2867o;
            this.f30997c = false;
            AbstractC2922u.b bVar = AbstractC2922u.b.RESUMED;
            this.f31002h = bVar;
            this.f31003i = bVar;
        }

        public a(int i10, ComponentCallbacksC2867o componentCallbacksC2867o, int i11) {
            this.f30995a = i10;
            this.f30996b = componentCallbacksC2867o;
            this.f30997c = true;
            AbstractC2922u.b bVar = AbstractC2922u.b.RESUMED;
            this.f31002h = bVar;
            this.f31003i = bVar;
        }
    }

    public final void b(a aVar) {
        this.f30979a.add(aVar);
        aVar.f30998d = this.f30980b;
        aVar.f30999e = this.f30981c;
        aVar.f31000f = this.f30982d;
        aVar.f31001g = this.f30983e;
    }

    public final void c(String str) {
        if (!this.f30986h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f30985g = true;
        this.f30987i = str;
    }

    public abstract void d(int i10, ComponentCallbacksC2867o componentCallbacksC2867o, String str, int i11);

    public final void e(int i10, ComponentCallbacksC2867o componentCallbacksC2867o, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        d(i10, componentCallbacksC2867o, str, 2);
    }

    public final void f(Runnable runnable) {
        if (this.f30985g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f30986h = false;
        if (this.f30994q == null) {
            this.f30994q = new ArrayList<>();
        }
        this.f30994q.add(runnable);
    }
}
