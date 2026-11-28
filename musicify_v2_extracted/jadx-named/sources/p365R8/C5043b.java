package p365R8;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: R8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5043b extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final EnumC5042a f17174a;

    /* JADX INFO: renamed from: b */
    public final Integer f17175b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5043b(EnumC5042a error, String str, Integer num, Exception exc, int i10) {
        num = (i10 & 4) != 0 ? null : num;
        exc = (i10 & 8) != 0 ? null : exc;
        C19981l.m26525g(error, "error");
        super(str, exc);
        this.f17174a = error;
        this.f17175b = num;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + " code=" + this.f17175b;
    }
}
