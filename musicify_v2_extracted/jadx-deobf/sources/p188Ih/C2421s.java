package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p353Qh.AbstractC4805b;
import p353Qh.EnumC4810g;
import p415Th.InterfaceC6485a;

/* JADX INFO: renamed from: Ih.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2421s extends AbstractC25917c<Integer> {

    /* JADX INFO: renamed from: b */
    public final int f7889b;

    /* JADX INFO: renamed from: Ih.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends AbstractC4805b<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a */
        public final int f7890a;

        /* JADX INFO: renamed from: b */
        public int f7891b = 0;

        /* JADX INFO: renamed from: c */
        public volatile boolean f7892c;

        public a(int i10) {
            this.f7890a = i10;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo3824a();

        /* JADX INFO: renamed from: b */
        public abstract void mo3825b(long j10);

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f7892c = true;
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f7891b = this.f7890a;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            return 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return this.f7891b == this.f7890a;
        }

        @Override // p415Th.InterfaceC6491g
        public final Object poll() throws Throwable {
            int i10 = this.f7891b;
            if (i10 == this.f7890a) {
                return null;
            }
            this.f7891b = i10 + 1;
            return Integer.valueOf(i10);
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10) && C13019q.m16756d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    mo3824a();
                } else {
                    mo3825b(j10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ih.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC6485a<? super Integer> f7893d;

        public b(InterfaceC6485a interfaceC6485a, int i10) {
            super(i10);
            this.f7893d = interfaceC6485a;
        }

        @Override // p188Ih.C2421s.a
        /* JADX INFO: renamed from: a */
        public final void mo3824a() {
            int i10 = this.f7890a;
            InterfaceC6485a<? super Integer> interfaceC6485a = this.f7893d;
            for (int i11 = this.f7891b; i11 != i10; i11++) {
                if (this.f7892c) {
                    return;
                }
                interfaceC6485a.mo3801f(Integer.valueOf(i11));
            }
            if (this.f7892c) {
                return;
            }
            interfaceC6485a.mo3780b();
        }

        @Override // p188Ih.C2421s.a
        /* JADX INFO: renamed from: b */
        public final void mo3825b(long j10) {
            int i10 = this.f7890a;
            int i11 = this.f7891b;
            InterfaceC6485a<? super Integer> interfaceC6485a = this.f7893d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f7892c) {
                                return;
                            }
                            interfaceC6485a.mo3780b();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f7892c) {
                            return;
                        }
                        if (interfaceC6485a.mo3801f(Integer.valueOf(i11))) {
                            j11++;
                        }
                        i11++;
                    }
                }
                this.f7891b = i11;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC25920f f7894d;

        public c(InterfaceC25920f interfaceC25920f, int i10) {
            super(i10);
            this.f7894d = interfaceC25920f;
        }

        @Override // p188Ih.C2421s.a
        /* JADX INFO: renamed from: a */
        public final void mo3824a() {
            int i10 = this.f7890a;
            InterfaceC25920f interfaceC25920f = this.f7894d;
            for (int i11 = this.f7891b; i11 != i10; i11++) {
                if (this.f7892c) {
                    return;
                }
                interfaceC25920f.mo3785c(Integer.valueOf(i11));
            }
            if (this.f7892c) {
                return;
            }
            interfaceC25920f.mo3780b();
        }

        @Override // p188Ih.C2421s.a
        /* JADX INFO: renamed from: b */
        public final void mo3825b(long j10) {
            int i10 = this.f7890a;
            int i11 = this.f7891b;
            InterfaceC25920f interfaceC25920f = this.f7894d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f7892c) {
                                return;
                            }
                            interfaceC25920f.mo3780b();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f7892c) {
                            return;
                        }
                        interfaceC25920f.mo3785c(Integer.valueOf(i11));
                        j11++;
                        i11++;
                    }
                }
                this.f7891b = i11;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    public C2421s(int i10) {
        this.f7889b = i10;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        boolean z10 = interfaceC25920f instanceof InterfaceC6485a;
        int i10 = this.f7889b;
        if (z10) {
            interfaceC25920f.mo3781d(new b((InterfaceC6485a) interfaceC25920f, i10));
        } else {
            interfaceC25920f.mo3781d(new c(interfaceC25920f, i10));
        }
    }
}
