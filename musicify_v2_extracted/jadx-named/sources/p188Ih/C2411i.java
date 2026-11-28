package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.Objects;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p195J3.C2519q;
import p353Qh.AbstractC4805b;
import p353Qh.EnumC4810g;
import p415Th.InterfaceC6485a;

/* JADX INFO: renamed from: Ih.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2411i<T> extends AbstractC25917c<T> {

    /* JADX INFO: renamed from: b */
    public final T[] f7820b;

    /* JADX INFO: renamed from: Ih.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC6485a<? super T> f7821d;

        public a(InterfaceC6485a<? super T> interfaceC6485a, T[] tArr) {
            super(tArr);
            this.f7821d = interfaceC6485a;
        }

        @Override // p188Ih.C2411i.c
        /* JADX INFO: renamed from: a */
        public final void mo3808a() {
            T[] tArr = this.f7823a;
            int length = tArr.length;
            InterfaceC6485a<? super T> interfaceC6485a = this.f7821d;
            for (int i10 = this.f7824b; i10 != length; i10++) {
                if (this.f7825c) {
                    return;
                }
                T t9 = tArr[i10];
                if (t9 == null) {
                    interfaceC6485a.onError(new NullPointerException(C2519q.m4021d(i10, "The element at index ", " is null")));
                    return;
                }
                interfaceC6485a.mo3801f(t9);
            }
            if (this.f7825c) {
                return;
            }
            interfaceC6485a.mo3780b();
        }

        @Override // p188Ih.C2411i.c
        /* JADX INFO: renamed from: b */
        public final void mo3809b(long j10) {
            T[] tArr = this.f7823a;
            int length = tArr.length;
            int i10 = this.f7824b;
            InterfaceC6485a<? super T> interfaceC6485a = this.f7821d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f7825c) {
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
                        if (this.f7825c) {
                            return;
                        }
                        T t9 = tArr[i10];
                        if (t9 == null) {
                            interfaceC6485a.onError(new NullPointerException(C2519q.m4021d(i10, "The element at index ", " is null")));
                            return;
                        } else {
                            if (interfaceC6485a.mo3801f(t9)) {
                                j11++;
                            }
                            i10++;
                        }
                    }
                }
                this.f7824b = i10;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d */
        public final InterfaceC25920f f7822d;

        public b(InterfaceC25920f interfaceC25920f, Object[] objArr) {
            super(objArr);
            this.f7822d = interfaceC25920f;
        }

        @Override // p188Ih.C2411i.c
        /* JADX INFO: renamed from: a */
        public final void mo3808a() {
            T[] tArr = this.f7823a;
            int length = tArr.length;
            InterfaceC25920f interfaceC25920f = this.f7822d;
            for (int i10 = this.f7824b; i10 != length; i10++) {
                if (this.f7825c) {
                    return;
                }
                T t9 = tArr[i10];
                if (t9 == null) {
                    interfaceC25920f.onError(new NullPointerException(C2519q.m4021d(i10, "The element at index ", " is null")));
                    return;
                }
                interfaceC25920f.mo3785c(t9);
            }
            if (this.f7825c) {
                return;
            }
            interfaceC25920f.mo3780b();
        }

        @Override // p188Ih.C2411i.c
        /* JADX INFO: renamed from: b */
        public final void mo3809b(long j10) {
            T[] tArr = this.f7823a;
            int length = tArr.length;
            int i10 = this.f7824b;
            InterfaceC25920f interfaceC25920f = this.f7822d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f7825c) {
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
                        if (this.f7825c) {
                            return;
                        }
                        T t9 = tArr[i10];
                        if (t9 == null) {
                            interfaceC25920f.onError(new NullPointerException(C2519q.m4021d(i10, "The element at index ", " is null")));
                            return;
                        } else {
                            interfaceC25920f.mo3785c(t9);
                            j11++;
                            i10++;
                        }
                    }
                }
                this.f7824b = i10;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: renamed from: Ih.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> extends AbstractC4805b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a */
        public final T[] f7823a;

        /* JADX INFO: renamed from: b */
        public int f7824b;

        /* JADX INFO: renamed from: c */
        public volatile boolean f7825c;

        public c(T[] tArr) {
            this.f7823a = tArr;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo3808a();

        /* JADX INFO: renamed from: b */
        public abstract void mo3809b(long j10);

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            this.f7825c = true;
        }

        @Override // p415Th.InterfaceC6491g
        public final void clear() {
            this.f7824b = this.f7823a.length;
        }

        @Override // p415Th.InterfaceC6487c
        /* JADX INFO: renamed from: g */
        public final int mo1814g(int i10) {
            return 1;
        }

        @Override // p415Th.InterfaceC6491g
        public final boolean isEmpty() {
            return this.f7824b == this.f7823a.length;
        }

        @Override // p415Th.InterfaceC6491g
        public final T poll() {
            int i10 = this.f7824b;
            T[] tArr = this.f7823a;
            if (i10 == tArr.length) {
                return null;
            }
            this.f7824b = i10 + 1;
            T t9 = tArr[i10];
            Objects.requireNonNull(t9, "array element is null");
            return t9;
        }

        @Override // p1003zk.InterfaceC25951c
        /* JADX INFO: renamed from: s */
        public final void mo3783s(long j10) {
            if (EnumC4810g.m7090g(j10) && C13019q.m16756d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    mo3808a();
                } else {
                    mo3809b(j10);
                }
            }
        }
    }

    public C2411i(T[] tArr) {
        this.f7820b = tArr;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        boolean z10 = interfaceC25920f instanceof InterfaceC6485a;
        T[] tArr = this.f7820b;
        if (z10) {
            interfaceC25920f.mo3781d(new a((InterfaceC6485a) interfaceC25920f, tArr));
        } else {
            interfaceC25920f.mo3781d(new b(interfaceC25920f, tArr));
        }
    }
}
