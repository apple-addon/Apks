package p987z3;

import java.io.IOException;
import p138G8.C1592m;

/* JADX INFO: renamed from: z3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C25701B extends IOException {

    /* JADX INFO: renamed from: a */
    public final boolean f88356a;

    /* JADX INFO: renamed from: b */
    public final int f88357b;

    public C25701B(String str, RuntimeException runtimeException, boolean z10, int i10) {
        super(str, runtimeException);
        this.f88356a = z10;
        this.f88357b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C25701B m32071a(RuntimeException runtimeException, String str) {
        return new C25701B(str, runtimeException, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C25701B m32072b(String str) {
        return new C25701B(str, null, true, 4);
    }

    /* JADX INFO: renamed from: c */
    public static C25701B m32073c(String str) {
        return new C25701B(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(message != null ? message.concat(" ") : "");
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f88356a);
        sb2.append(", dataType=");
        return C1592m.m2677b(this.f88357b, "}", sb2);
    }
}
