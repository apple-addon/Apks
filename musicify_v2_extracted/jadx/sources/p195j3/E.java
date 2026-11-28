package p195j3;

import J3.C1366x;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60009b;

    public E(String str, int i10) {
        super(str);
        this.f60008a = str;
        this.f60009b = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f60008a;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TimeoutCancellationException(");
        sb2.append(this.f60008a);
        sb2.append(", ");
        return C1366x.d(sb2, this.f60009b, ')');
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
