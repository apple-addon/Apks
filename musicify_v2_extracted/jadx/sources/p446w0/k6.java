package p446w0;

import V0.C2558y;
import p486y0.C6881a;
import p486y0.C6882b;
import p486y0.C6883c;
import p486y0.C6884d;
import p486y0.C6885e;
import p486y0.C6886f;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79333a = C6885e.f84535a;

    static {
        int i10 = C6884d.f84534a;
        int i11 = C6883c.f84533a;
        int i12 = C6882b.f84532a;
        int i13 = C6881a.f84531a;
    }

    public static j6 a(long j10, InterfaceC6988n interfaceC6988n) {
        long j11 = C2558y.f23311i;
        C6464o0 c6464o0 = (C6464o0) interfaceC6988n.y(C6478q0.f79637a);
        j6 j6Var = c6464o0.f79516c0;
        if (j6Var == null) {
            j6 j6Var2 = new j6(C6478q0.d(c6464o0, C6886f.f84537a), C6478q0.d(c6464o0, C6886f.f84539c), C6478q0.d(c6464o0, C6886f.f84538b), C6478q0.d(c6464o0, C6886f.f84541e), C6478q0.d(c6464o0, C6886f.f84542f), C6478q0.d(c6464o0, C6886f.f84540d));
            c6464o0.f79516c0 = j6Var2;
            j6Var = j6Var2;
        }
        long j12 = j10 != 16 ? j10 : j6Var.f79288a;
        long j13 = j11 != 16 ? j11 : j6Var.f79289b;
        long j14 = j11 != 16 ? j11 : j6Var.f79290c;
        long j15 = j11 != 16 ? j11 : j6Var.f79291d;
        long j16 = j11 != 16 ? j11 : j6Var.f79292e;
        if (j11 == 16) {
            j11 = j6Var.f79293f;
        }
        return new j6(j12, j13, j14, j15, j16, j11);
    }
}
