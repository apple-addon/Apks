package p174I3;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import p000A.C0002c;
import p047C3.C0519d0;
import p112F3.C1255m;
import p360R3.InterfaceC4999v;
import p987z3.C25703D;
import p987z3.C25739r;

/* JADX INFO: renamed from: I3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2226k extends C25703D {

    /* JADX INFO: renamed from: H */
    public final int f7163H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC4999v.b f7164L;

    /* JADX INFO: renamed from: M */
    public final boolean f7165M;

    /* JADX INFO: renamed from: k */
    public final int f7166k;

    /* JADX INFO: renamed from: l */
    public final String f7167l;

    /* JADX INFO: renamed from: x */
    public final int f7168x;

    /* JADX INFO: renamed from: y */
    public final C25739r f7169y;

    public C2226k(int i10, Exception exc, int i11) {
        this(i10, exc, i11, null, -1, null, 4, null, false);
    }

    @Override // p987z3.C25703D
    /* JADX INFO: renamed from: a */
    public final boolean mo3600a(C25703D c25703d) {
        if (!super.mo3600a(c25703d)) {
            return false;
        }
        int i10 = C0519d0.f1713a;
        C2226k c2226k = (C2226k) c25703d;
        return this.f7166k == c2226k.f7166k && Objects.equals(this.f7167l, c2226k.f7167l) && this.f7168x == c2226k.f7168x && Objects.equals(this.f7169y, c2226k.f7169y) && this.f7163H == c2226k.f7163H && Objects.equals(this.f7164L, c2226k.f7164L) && this.f7165M == c2226k.f7165M;
    }

    /* JADX INFO: renamed from: b */
    public final C2226k m3601b(InterfaceC4999v.b bVar) {
        String message = getMessage();
        int i10 = C0519d0.f1713a;
        return new C2226k(message, getCause(), this.f88366a, this.f7166k, this.f7167l, this.f7168x, this.f7169y, this.f7163H, bVar, this.f88367b, this.f7165M);
    }

    public C2226k(String str, Throwable th2, int i10, int i11, String str2, int i12, C25739r c25739r, int i13, InterfaceC4999v.b bVar, long j10, boolean z10) {
        super(str, th2, i10, Bundle.EMPTY, j10);
        C1255m.m2200n(!z10 || i11 == 1);
        C1255m.m2200n(th2 != null || i11 == 3);
        this.f7166k = i11;
        this.f7167l = str2;
        this.f7168x = i12;
        this.f7169y = c25739r;
        this.f7163H = i13;
        this.f7164L = bVar;
        this.f7165M = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2226k(int i10, Exception exc, int i11, String str, int i12, C25739r c25739r, int i13, InterfaceC4999v.b bVar, boolean z10) {
        String str2;
        int i14;
        C25739r c25739r2;
        String string;
        String str3;
        if (i10 == 0) {
            str2 = str;
            i14 = i12;
            c25739r2 = c25739r;
            string = "Source error";
        } else if (i10 != 1) {
            if (i10 != 3) {
                string = "Unexpected runtime error";
            } else {
                string = "Remote error";
            }
            str2 = str;
            i14 = i12;
            c25739r2 = c25739r;
        } else {
            StringBuilder sb2 = new StringBuilder();
            str2 = str;
            sb2.append(str2);
            sb2.append(" error, index=");
            i14 = i12;
            sb2.append(i14);
            sb2.append(", format=");
            c25739r2 = c25739r;
            sb2.append(c25739r2);
            sb2.append(", format_supported=");
            int i15 = C0519d0.f1713a;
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
        this(TextUtils.isEmpty(null) ? string : C0002c.m10d(string, ": null"), exc, i11, i10, str2, i14, c25739r2, i13, bVar, SystemClock.elapsedRealtime(), z10);
    }
}
