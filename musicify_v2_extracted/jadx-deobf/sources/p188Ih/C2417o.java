package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.atomic.AtomicLong;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p195J3.C2513n;
import p353Qh.EnumC4810g;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Ih.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2417o<T> extends AbstractC2404b<T, T> implements InterfaceC0873e<T> {

    /* JADX INFO: renamed from: c */
    public final InterfaceC0873e<? super T> f7860c;

    /* JADX INFO: renamed from: Ih.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicLong implements InterfaceC25920f<T>, InterfaceC25951c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7861a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0873e<? super T> f7862b;

        /* JADX INFO: renamed from: c */
        public InterfaceC25951c f7863c;

        /* JADX INFO: renamed from: d */
        public boolean f7864d;

        public a(InterfaceC25920f interfaceC25920f, InterfaceC0873e interfaceC0873e) {
            this.f7861a = interfaceC25920f;
            this.f7862b = interfaceC0873e;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
            if (this.f7864d) {
                return;
            }
            this.f7864d = true;
            this.f7861a.mo3780b();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(T t9) {
            if (this.f7864d) {
                return;
            }
            if (get() != 0) {
                this.f7861a.mo3785c(t9);
                C13019q.m16765m(this, 1L);
                return;
            }
            try {
                this.f7862b.accept(t9);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f7863c.cancel();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: d */
        public final void mo3781d(InterfaceC25951c interfaceC25951c) {
            if (EnumC4810g.m7091n(this.f7863c, interfaceC25951c)) {
                this.f7863c = interfaceC25951c;
                this.f7861a.mo3781d(this);
                interfaceC25951c.mo3783s(Long.MAX_VALUE);
            }
        }

        @Override // p1003zk.InterfaceC25950b
        public final void onError(Throwable th2) {
            if (this.f7864d) {
                C7220a.m9702a(th2);
            } else {
                this.f7864d = true;
                this.f7861a.onError(th2);
            }
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10)) {
                C13019q.m16756d(this, j10);
            }
        }
    }

    public C2417o(C2413k c2413k) {
        super(c2413k);
        this.f7860c = this;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        this.f7721b.m32270g(new a(interfaceC25920f, this.f7860c));
    }

    public C2417o(C2418p c2418p, C2513n c2513n) {
        super(c2418p);
        this.f7860c = c2513n;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(T t9) {
    }
}
