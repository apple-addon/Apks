package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Locale;
import p150H.C1787a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.u6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16885u6 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public C16885u6(long j10, long j11, int i10, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbM3021g = C1787a.m3021g(j10, "Pos: ", ", limit: ");
        sbM3021g.append(j11);
        sbM3021g.append(", len: ");
        sbM3021g.append(i10);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM3021g.toString()), indexOutOfBoundsException);
    }

    public C16885u6(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
