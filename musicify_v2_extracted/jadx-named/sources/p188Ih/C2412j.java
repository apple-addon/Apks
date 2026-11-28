package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p039Bh.C0404b;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p353Qh.AbstractC4805b;
import p353Qh.EnumC4807d;
import p353Qh.EnumC4810g;
import p415Th.InterfaceC6485a;

/* JADX INFO: renamed from: Ih.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2412j<T> extends AbstractC25917c<T> {

    /* JADX INFO: renamed from: b */
    public final List f7826b;

    /* JADX INFO: renamed from: Ih.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends AbstractC4805b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a */
        public Iterator<? extends T> f7827a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f7828b;

        /* JADX INFO: renamed from: c */
        public boolean f7829c;

        public a(Iterator<? extends T> it) {
            this.f7827a = it;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo3810a();

        /* JADX INFO: renamed from: b */
        public abstract void mo3811b(long j10);

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f7828b = true;
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f7827a = null;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            return 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f7827a;
            if (it == null) {
                return true;
            }
            if (!this.f7829c || it.hasNext()) {
                return false;
            }
            this.f7827a = null;
            return true;
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() {
            Iterator<? extends T> it = this.f7827a;
            if (it == null) {
                return null;
            }
            if (!this.f7829c) {
                this.f7829c = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f7827a.next();
            Objects.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10) && C13019q.m16756d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    mo3810a();
                } else {
                    mo3811b(j10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ih.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC6485a<? super T> f7830d;

        public b(InterfaceC6485a<? super T> interfaceC6485a, Iterator<? extends T> it) {
            super(it);
            this.f7830d = interfaceC6485a;
        }

        @Override // p188Ih.C2412j.a
        /* JADX INFO: renamed from: a */
        public final void mo3810a() {
            Iterator<? extends T> it = this.f7827a;
            InterfaceC6485a<? super T> interfaceC6485a = this.f7830d;
            while (!this.f7828b) {
                try {
                    T next = it.next();
                    if (this.f7828b) {
                        return;
                    }
                    if (next == null) {
                        interfaceC6485a.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    interfaceC6485a.mo3801f(next);
                    if (this.f7828b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f7828b) {
                                return;
                            }
                            interfaceC6485a.mo3780b();
                            return;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        interfaceC6485a.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C0404b.m729j(th3);
                    interfaceC6485a.onError(th3);
                    return;
                }
            }
        }

        @Override // p188Ih.C2412j.a
        /* JADX INFO: renamed from: b */
        public final void mo3811b(long j10) {
            Iterator<? extends T> it = this.f7827a;
            InterfaceC6485a<? super T> interfaceC6485a = this.f7830d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f7828b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f7828b) {
                                return;
                            }
                            if (next == null) {
                                interfaceC6485a.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zMo3801f = interfaceC6485a.mo3801f(next);
                            if (this.f7828b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f7828b) {
                                        return;
                                    }
                                    interfaceC6485a.mo3780b();
                                    return;
                                } else if (zMo3801f) {
                                    j11++;
                                }
                            } catch (Throwable th2) {
                                C0404b.m729j(th2);
                                interfaceC6485a.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            C0404b.m729j(th3);
                            interfaceC6485a.onError(th3);
                            return;
                        }
                    }
                }
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC25920f f7831d;

        public c(InterfaceC25920f interfaceC25920f, Iterator it) {
            super(it);
            this.f7831d = interfaceC25920f;
        }

        @Override // p188Ih.C2412j.a
        /* JADX INFO: renamed from: a */
        public final void mo3810a() {
            Iterator<? extends T> it = this.f7827a;
            InterfaceC25920f interfaceC25920f = this.f7831d;
            while (!this.f7828b) {
                try {
                    T next = it.next();
                    if (this.f7828b) {
                        return;
                    }
                    if (next == null) {
                        interfaceC25920f.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    interfaceC25920f.mo3785c(next);
                    if (this.f7828b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f7828b) {
                                return;
                            }
                            interfaceC25920f.mo3780b();
                            return;
                        }
                    } catch (Throwable th2) {
                        C0404b.m729j(th2);
                        interfaceC25920f.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    C0404b.m729j(th3);
                    interfaceC25920f.onError(th3);
                    return;
                }
            }
        }

        @Override // p188Ih.C2412j.a
        /* JADX INFO: renamed from: b */
        public final void mo3811b(long j10) {
            Iterator<? extends T> it = this.f7827a;
            InterfaceC25920f interfaceC25920f = this.f7831d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f7828b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f7828b) {
                                return;
                            }
                            if (next == null) {
                                interfaceC25920f.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            interfaceC25920f.mo3785c(next);
                            if (this.f7828b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f7828b) {
                                        return;
                                    }
                                    interfaceC25920f.mo3780b();
                                    return;
                                }
                                j11++;
                            } catch (Throwable th2) {
                                C0404b.m729j(th2);
                                interfaceC25920f.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            C0404b.m729j(th3);
                            interfaceC25920f.onError(th3);
                            return;
                        }
                    }
                }
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    public C2412j(List list) {
        this.f7826b = list;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        try {
            Iterator<T> it = this.f7826b.iterator();
            try {
                if (!it.hasNext()) {
                    interfaceC25920f.mo3781d(EnumC4807d.INSTANCE);
                    interfaceC25920f.mo3780b();
                } else if (interfaceC25920f instanceof InterfaceC6485a) {
                    interfaceC25920f.mo3781d(new b((InterfaceC6485a) interfaceC25920f, it));
                } else {
                    interfaceC25920f.mo3781d(new c(interfaceC25920f, it));
                }
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                EnumC4807d.m7085a(th2, interfaceC25920f);
            }
        } catch (Throwable th3) {
            C0404b.m729j(th3);
            EnumC4807d.m7085a(th3, interfaceC25920f);
        }
    }
}
