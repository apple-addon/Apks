package p250Lh;

import de.AbstractC18125f;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p126Fh.C1434a;
import p301O7.C4405f;
import p353Qh.EnumC4807d;
import p353Qh.EnumC4810g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Lh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3543b<T> extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C3544c f11916b;

    /* JADX INFO: renamed from: c */
    public final C1434a.e f11917c;

    /* JADX INFO: renamed from: d */
    public final C1434a.e f11918d;

    /* JADX INFO: renamed from: e */
    public final C1434a.e f11919e;

    /* JADX INFO: renamed from: f */
    public final C4405f f11920f;

    /* JADX INFO: renamed from: g */
    public final C1434a.d f11921g;

    /* JADX INFO: renamed from: h */
    public final C1434a.e f11922h;

    /* JADX INFO: renamed from: j */
    public final C1434a.f f11923j;

    /* JADX INFO: renamed from: k */
    public final C1434a.d f11924k;

    /* JADX INFO: renamed from: Lh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25920f<T>, InterfaceC25951c {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25950b<? super T> f11925a;

        /* JADX INFO: renamed from: b */
        public final C3543b<T> f11926b;

        /* JADX INFO: renamed from: c */
        public InterfaceC25951c f11927c;

        /* JADX INFO: renamed from: d */
        public boolean f11928d;

        public a(InterfaceC25950b<? super T> interfaceC25950b, C3543b<T> c3543b) {
            this.f11925a = interfaceC25950b;
            this.f11926b = c3543b;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            InterfaceC25950b<? super T> interfaceC25950b = this.f11925a;
            C3543b<T> c3543b = this.f11926b;
            if (this.f11928d) {
                return;
            }
            this.f11928d = true;
            try {
                c3543b.f11920f.run();
                interfaceC25950b.mo3780b();
                try {
                    c3543b.f11921g.getClass();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    C7220a.m9702a(th2);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                interfaceC25950b.onError(th3);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            C3543b<T> c3543b = this.f11926b;
            if (this.f11928d) {
                return;
            }
            try {
                c3543b.f11917c.getClass();
                this.f11925a.mo3785c(t9);
                try {
                    c3543b.f11918d.getClass();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    onError(th2);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                onError(th3);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            try {
                this.f11926b.f11924k.getClass();
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                C7220a.m9702a(th2);
            }
            this.f11927c.cancel();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            InterfaceC25950b<? super T> interfaceC25950b = this.f11925a;
            if (EnumC4810g.m7091n(this.f11927c, interfaceC25951c)) {
                this.f11927c = interfaceC25951c;
                try {
                    this.f11926b.f11922h.getClass();
                    interfaceC25950b.mo3781d(this);
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    interfaceC25951c.cancel();
                    interfaceC25950b.mo3781d(EnumC4807d.INSTANCE);
                    onError(th2);
                }
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            C3543b<T> c3543b = this.f11926b;
            if (this.f11928d) {
                C7220a.m9702a(th2);
                return;
            }
            this.f11928d = true;
            try {
                c3543b.f11919e.getClass();
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                th2 = new C0403a(th2, th3);
            }
            this.f11925a.onError(th2);
            try {
                c3543b.f11921g.getClass();
            } catch (Throwable th4) {
                C0404b.m729j(th4);
                C7220a.m9702a(th4);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            try {
                this.f11926b.f11923j.getClass();
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                C7220a.m9702a(th2);
            }
            this.f11927c.mo3783s(j10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3543b(C3544c c3544c, C4405f c4405f) {
        super(6);
        C1434a.e eVar = C1434a.f4451d;
        C1434a.d dVar = C1434a.f4450c;
        C1434a.f fVar = C1434a.f4453f;
        this.f11916b = c3544c;
        this.f11917c = eVar;
        this.f11918d = eVar;
        this.f11919e = eVar;
        this.f11920f = c4405f;
        this.f11921g = dVar;
        this.f11922h = eVar;
        this.f11923j = fVar;
        this.f11924k = dVar;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: a1 */
    public final int mo5472a1() {
        return this.f11916b.f11929b.f11897c;
    }
}
