package p509z3;

import G8.m;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class B extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f86438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86439b;

    public B(String str, RuntimeException runtimeException, boolean z10, int i10) {
        super(str, runtimeException);
        this.f86438a = z10;
        this.f86439b = i10;
    }

    public static B a(RuntimeException runtimeException, String str) {
        return new B(str, runtimeException, true, 1);
    }

    public static B b(String str) {
        return new B(str, null, true, 4);
    }

    public static B c(String str) {
        return new B(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(message != null ? message.concat(" ") : "");
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f86438a);
        sb2.append(", dataType=");
        return m.b(this.f86439b, "}", sb2);
    }
}
