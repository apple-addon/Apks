package p188Ih;

import com.apple.android.music.library3.librarypin.C13019q;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0405c;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25920f;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1101b;
import p118F9.C1365k;
import p311Oh.C4505b;
import p353Qh.EnumC4810g;

/* JADX INFO: renamed from: Ih.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2413k extends AbstractC25917c<Long> {

    /* JADX INFO: renamed from: b */
    public final C4505b f7832b;

    /* JADX INFO: renamed from: c */
    public final long f7833c;

    /* JADX INFO: renamed from: d */
    public final long f7834d;

    /* JADX INFO: renamed from: e */
    public final TimeUnit f7835e;

    /* JADX INFO: renamed from: Ih.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AtomicLong implements InterfaceC25951c, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25920f f7836a;

        /* JADX INFO: renamed from: b */
        public long f7837b;

        /* JADX INFO: renamed from: c */
        public final AtomicReference<InterfaceC0136b> f7838c = new AtomicReference<>();

        public a(InterfaceC25920f interfaceC25920f) {
            this.f7836a = interfaceC25920f;
        }

        @Override // p1003zk.InterfaceC25951c
        public final void cancel() {
            EnumC1101b.m1809a(this.f7838c);
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicReference<InterfaceC0136b> atomicReference = this.f7838c;
            if (atomicReference.get() != EnumC1101b.DISPOSED) {
                long j10 = get();
                InterfaceC25920f interfaceC25920f = this.f7836a;
                if (j10 == 0) {
                    interfaceC25920f.onError(new C0405c(C1365k.m2298b(this.f7837b, " due to lack of requests", new StringBuilder("Could not emit value "))));
                    EnumC1101b.m1809a(atomicReference);
                } else {
                    long j11 = this.f7837b;
                    this.f7837b = j11 + 1;
                    interfaceC25920f.mo3785c(Long.valueOf(j11));
                    C13019q.m16765m(this, 1L);
                }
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

    public C2413k(long j10, long j11, C4505b c4505b) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f7833c = j10;
        this.f7834d = j11;
        this.f7835e = timeUnit;
        this.f7832b = c4505b;
    }

    @Override // p1000zh.AbstractC25917c
    /* JADX INFO: renamed from: h */
    public final void mo3784h(InterfaceC25920f interfaceC25920f) {
        a aVar = new a(interfaceC25920f);
        interfaceC25920f.mo3781d(aVar);
        C4505b c4505b = this.f7832b;
        EnumC1101b.m1812o(aVar.f7838c, c4505b.m6836e(aVar, this.f7833c, this.f7834d, this.f7835e));
    }
}
