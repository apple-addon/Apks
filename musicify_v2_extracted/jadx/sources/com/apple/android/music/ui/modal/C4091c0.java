package com.apple.android.music.ui.modal;

import V0.C2558y;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4091c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.i f50867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f50869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p507z1.X f50870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50872f;

    public C4091c0(O0.i modifier, String str, long j10, p507z1.X x10, int i10, int i11) {
        modifier = (i11 & 1) != 0 ? O0.i.a.f14365a : modifier;
        j10 = (i11 & 4) != 0 ? C2558y.f23311i : j10;
        x10 = (i11 & 8) != 0 ? null : x10;
        i10 = (i11 & 32) != 0 ? Log.LOG_LEVEL_OFF : i10;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        this.f50867a = modifier;
        this.f50868b = str;
        this.f50869c = j10;
        this.f50870d = x10;
        this.f50871e = i10;
        this.f50872f = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4091c0)) {
            return false;
        }
        C4091c0 c4091c0 = (C4091c0) obj;
        return kotlin.jvm.internal.l.c(this.f50867a, c4091c0.f50867a) && kotlin.jvm.internal.l.c(this.f50868b, c4091c0.f50868b) && C2558y.c(this.f50869c, c4091c0.f50869c) && kotlin.jvm.internal.l.c(this.f50870d, c4091c0.f50870d) && this.f50871e == c4091c0.f50871e && this.f50872f == c4091c0.f50872f;
    }

    public final int hashCode() {
        int iHashCode = this.f50867a.hashCode() * 31;
        String str = this.f50868b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        int i10 = C2558y.f23312j;
        int iB = F9.h.b(iHashCode2, 31, this.f50869c);
        p507z1.X x10 = this.f50870d;
        return Integer.hashCode(this.f50872f) + I.W.a(this.f50871e, (iB + (x10 != null ? x10.hashCode() : 0)) * 961, 31);
    }

    public final String toString() {
        String strI = C2558y.i(this.f50869c);
        String strA = K1.o.a(this.f50872f);
        StringBuilder sb2 = new StringBuilder("ContextMenuTextState(modifier=");
        sb2.append(this.f50867a);
        sb2.append(", text=");
        G4.A.c(sb2, this.f50868b, ", color=", strI, ", textStyle=");
        sb2.append(this.f50870d);
        sb2.append(", textAlign=null, maxLines=");
        sb2.append(this.f50871e);
        sb2.append(", overflow=");
        sb2.append(strA);
        sb2.append(")");
        return sb2.toString();
    }
}
