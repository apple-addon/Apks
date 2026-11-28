package p902ui;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ui.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23536g implements Iterable<Long>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final long f78740a;

    /* JADX INFO: renamed from: b */
    public final long f78741b;

    /* JADX INFO: renamed from: c */
    public final long f78742c;

    public C23536g(long j10, long j11) {
        this.f78740a = j10;
        if (j10 < j11) {
            long j12 = j11 % 1;
            long j13 = j10 % 1;
            long j14 = ((j12 < 0 ? j12 + 1 : j12) - (j13 < 0 ? j13 + 1 : j13)) % 1;
            j11 -= j14 < 0 ? j14 + 1 : j14;
        }
        this.f78741b = j11;
        this.f78742c = 1L;
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return new C23537h(this.f78740a, this.f78741b, this.f78742c);
    }
}
