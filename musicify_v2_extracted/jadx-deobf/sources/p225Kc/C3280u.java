package p225Kc;

import p642fd.AbstractC18458d;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3280u<Z> implements InterfaceC3281v<Z>, C18455a.d {

    /* JADX INFO: renamed from: e */
    public static final C18455a.c f11058e = C18455a.m24592a(20, new a());

    /* JADX INFO: renamed from: a */
    public final AbstractC18458d.a f11059a = new AbstractC18458d.a();

    /* JADX INFO: renamed from: b */
    public InterfaceC3281v<Z> f11060b;

    /* JADX INFO: renamed from: c */
    public boolean f11061c;

    /* JADX INFO: renamed from: d */
    public boolean f11062d;

    /* JADX INFO: renamed from: Kc.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C18455a.b<C3280u<?>> {
        @Override // p642fd.C18455a.b
        /* JADX INFO: renamed from: a */
        public final C3280u<?> mo5152a() {
            return new C3280u<>();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5171a() {
        this.f11059a.m24596a();
        if (!this.f11061c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f11061c = false;
        if (this.f11062d) {
            mo5162b();
        }
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final synchronized void mo5162b() {
        this.f11059a.m24596a();
        this.f11062d = true;
        if (!this.f11061c) {
            this.f11060b.mo5162b();
            this.f11060b = null;
            f11058e.m24595b(this);
        }
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<Z> mo5163c() {
        return this.f11060b.mo5163c();
    }

    @Override // p642fd.C18455a.d
    /* JADX INFO: renamed from: e */
    public final AbstractC18458d.a mo5127e() {
        return this.f11059a;
    }

    @Override // p225Kc.InterfaceC3281v
    public final Z get() {
        return this.f11060b.get();
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return this.f11060b.getSize();
    }
}
