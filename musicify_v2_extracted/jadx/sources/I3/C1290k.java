package I3;

import R3.InterfaceC1871v;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: I3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1290k extends p509z3.D {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f7092H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final InterfaceC1871v.b f7093L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f7094M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7095k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f7096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p509z3.r f7097y;

    public C1290k(int i10, Exception exc, int i11) {
        this(i10, exc, i11, null, -1, null, 4, null, false);
    }

    @Override // p509z3.D
    public final boolean a(p509z3.D d10) {
        if (!super.a(d10)) {
            return false;
        }
        int i10 = C3.d0.f1720a;
        C1290k c1290k = (C1290k) d10;
        return this.f7095k == c1290k.f7095k && Objects.equals(this.l, c1290k.l) && this.f7096x == c1290k.f7096x && Objects.equals(this.f7097y, c1290k.f7097y) && this.f7092H == c1290k.f7092H && Objects.equals(this.f7093L, c1290k.f7093L) && this.f7094M == c1290k.f7094M;
    }

    public final C1290k b(InterfaceC1871v.b bVar) {
        String message = getMessage();
        int i10 = C3.d0.f1720a;
        return new C1290k(message, getCause(), this.f86448a, this.f7095k, this.l, this.f7096x, this.f7097y, this.f7092H, bVar, this.f86449b, this.f7094M);
    }

    public C1290k(String str, Throwable th2, int i10, int i11, String str2, int i12, p509z3.r rVar, int i13, InterfaceC1871v.b bVar, long j10, boolean z10) {
        super(str, th2, i10, Bundle.EMPTY, j10);
        F3.m.n(!z10 || i11 == 1);
        F3.m.n(th2 != null || i11 == 3);
        this.f7095k = i11;
        this.l = str2;
        this.f7096x = i12;
        this.f7097y = rVar;
        this.f7092H = i13;
        this.f7093L = bVar;
        this.f7094M = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1290k(int i10, Exception exc, int i11, String str, int i12, p509z3.r rVar, int i13, InterfaceC1871v.b bVar, boolean z10) {
        String str2;
        int i14;
        p509z3.r rVar2;
        String string;
        String str3;
        if (i10 == 0) {
            str2 = str;
            i14 = i12;
            rVar2 = rVar;
            string = "Source error";
        } else if (i10 != 1) {
            if (i10 != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i14 = i12;
            rVar2 = rVar;
        } else {
            StringBuilder sb2 = new StringBuilder();
            str2 = str;
            sb2.append(str2);
            sb2.append(" error, index=");
            i14 = i12;
            sb2.append(i14);
            sb2.append(", format=");
            rVar2 = rVar;
            sb2.append(rVar2);
            sb2.append(", format_supported=");
            int i15 = C3.d0.f1720a;
            if (i13 == 0) {
                str3 = "NO";
            } else if (i13 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i13 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i13 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i13 == 4) {
                str3 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb2.append(str3);
            string = sb2.toString();
        }
        this(TextUtils.isEmpty(null) ? string : A.c.d(string, ": null"), exc, i11, i10, str2, i14, rVar2, i13, bVar, SystemClock.elapsedRealtime(), z10);
    }
}
