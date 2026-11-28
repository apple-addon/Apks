package R8;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f16959b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(a error, String str, Integer num, Exception exc, int i10) {
        num = (i10 & 4) != 0 ? null : num;
        exc = (i10 & 8) != 0 ? null : exc;
        l.g(error, "error");
        super(str, exc);
        this.f16958a = error;
        this.f16959b = num;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + " code=" + this.f16959b;
    }
}
