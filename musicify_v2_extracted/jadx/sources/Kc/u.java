package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<Z> implements v<Z>, fd.a.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final fd.a.c f10933e = p124fd.a.a(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.d.a f10934a = new fd.d.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v<Z> f10935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10937d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements fd.a.b<u<?>> {
        @Override // fd.a.b
        public final u<?> a() {
            return new u<>();
        }
    }

    public final synchronized void a() {
        this.f10934a.a();
        if (!this.f10936c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f10936c = false;
        if (this.f10937d) {
            b();
        }
    }

    @Override // Kc.v
    public final synchronized void b() {
        this.f10934a.a();
        this.f10937d = true;
        if (!this.f10936c) {
            this.f10935b.b();
            this.f10935b = null;
            f10933e.b(this);
        }
    }

    @Override // Kc.v
    public final Class<Z> c() {
        return this.f10935b.c();
    }

    @Override // fd.a.d
    public final fd.d.a e() {
        return this.f10934a;
    }

    @Override // Kc.v
    public final Z get() {
        return this.f10935b.get();
    }

    @Override // Kc.v
    public final int getSize() {
        return this.f10935b.getSize();
    }
}
