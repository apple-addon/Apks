package p705j3;

import java.util.concurrent.CancellationException;
import p195J3.C2533x;

/* JADX INFO: renamed from: j3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19267E extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final String f61578a;

    /* JADX INFO: renamed from: b */
    public final int f61579b;

    public C19267E(String str, int i10) {
        super(str);
        this.f61578a = str;
        this.f61579b = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f61578a;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TimeoutCancellationException(");
        sb2.append(this.f61578a);
        sb2.append(", ");
        return C2533x.m4043d(sb2, this.f61579b, ')');
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
