package p902ui;

import bi.AbstractC10053E;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ui.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23537h extends AbstractC10053E {

    /* JADX INFO: renamed from: a */
    public final long f78743a;

    /* JADX INFO: renamed from: b */
    public final long f78744b;

    /* JADX INFO: renamed from: c */
    public boolean f78745c;

    /* JADX INFO: renamed from: d */
    public long f78746d;

    public C23537h(long j10, long j11, long j12) {
        this.f78743a = j12;
        this.f78744b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f78745c = z10;
        this.f78746d = z10 ? j10 : j11;
    }

    @Override // bi.AbstractC10053E
    /* JADX INFO: renamed from: a */
    public final long mo14315a() {
        long j10 = this.f78746d;
        if (j10 != this.f78744b) {
            this.f78746d = this.f78743a + j10;
            return j10;
        }
        if (!this.f78745c) {
            throw new NoSuchElementException();
        }
        this.f78745c = false;
        return j10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f78745c;
    }
}
