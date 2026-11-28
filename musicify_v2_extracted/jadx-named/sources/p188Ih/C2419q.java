package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p039Bh.C0407e;
import p047C3.C0496J;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25949a;
import p1003zk.InterfaceC25951c;
import p353Qh.C4809f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2419q<T> extends AbstractC2404b<T, T> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0875g<? super Throwable, ? extends InterfaceC25949a<? extends T>> f7865c;

    /* JADX INFO: renamed from: Ih.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C4809f implements InterfaceC25920f<T> {
        private static final long serialVersionUID = 4063763155303814625L;

        /* JADX INFO: renamed from: h */
        public final InterfaceC25920f f7866h;

        /* JADX INFO: renamed from: j */
        public final InterfaceC0875g<? super Throwable, ? extends InterfaceC25949a<? extends T>> f7867j;

        /* JADX INFO: renamed from: k */
        public boolean f7868k;

        /* JADX INFO: renamed from: l */
        public boolean f7869l;

        /* JADX INFO: renamed from: x */
        public long f7870x;

        public a(InterfaceC25920f interfaceC25920f, InterfaceC0875g interfaceC0875g) {
            this.f7866h = interfaceC25920f;
            this.f7867j = interfaceC0875g;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            if (this.f7869l) {
                return;
            }
            this.f7869l = true;
            this.f7868k = true;
            this.f7866h.mo3780b();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f7869l) {
                return;
            }
            if (!this.f7868k) {
                this.f7870x++;
            }
            this.f7866h.mo3785c(t9);
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (this.f16064f) {
                interfaceC25951c.cancel();
                return;
            }
            Objects.requireNonNull(interfaceC25951c, "s is null");
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.f16061c.getAndSet(interfaceC25951c);
                m7086a();
                return;
            }
            this.f16059a = interfaceC25951c;
            long j10 = this.f16060b;
            if (decrementAndGet() != 0) {
                m7087e();
            }
            if (j10 != 0) {
                interfaceC25951c.mo3783s(j10);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            boolean z10 = this.f7868k;
            InterfaceC25920f interfaceC25920f = this.f7866h;
            if (z10) {
                if (this.f7869l) {
                    C7220a.m9702a(th2);
                    return;
                } else {
                    interfaceC25920f.onError(th2);
                    return;
                }
            }
            this.f7868k = true;
            try {
                InterfaceC25949a<? extends T> interfaceC25949aMo32311apply = this.f7867j.mo32311apply(th2);
                Objects.requireNonNull(interfaceC25949aMo32311apply, "The nextSupplier returned a null Publisher");
                InterfaceC25949a<? extends T> interfaceC25949a = interfaceC25949aMo32311apply;
                long j10 = this.f7870x;
                long j11 = 0;
                if (j10 != 0 && !this.f16065g) {
                    if (get() == 0 && compareAndSet(0, 1)) {
                        long j12 = this.f16060b;
                        if (j12 != Long.MAX_VALUE) {
                            long j13 = j12 - j10;
                            if (j13 < 0) {
                                C7220a.m9702a(new C0407e(C0496J.m865b(j13, "More produced than requested: ")));
                            } else {
                                j11 = j13;
                            }
                            this.f16060b = j11;
                        }
                        if (decrementAndGet() != 0) {
                            m7087e();
                        }
                    } else {
                        C13019q.m16756d(this.f16063e, j10);
                        m7086a();
                    }
                }
                interfaceC25949a.mo32265a(this);
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                interfaceC25920f.onError(new C0403a(th2, th3));
            }
        }
    }

    public C2419q(AbstractC25917c<T> abstractC25917c, InterfaceC0875g<? super Throwable, ? extends InterfaceC25949a<? extends T>> interfaceC0875g) {
        super(abstractC25917c);
        this.f7865c = interfaceC0875g;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        a aVar = new a(interfaceC25920f, this.f7865c);
        interfaceC25920f.mo3781d(aVar);
        this.f7721b.m32270g(aVar);
    }
}
