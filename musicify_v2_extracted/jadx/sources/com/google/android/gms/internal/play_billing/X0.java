package com.google.android.gms.internal.play_billing;

import H.C1151a;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X0 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public X0(long j10, long j11, int i10, IndexOutOfBoundsException indexOutOfBoundsException) {
        Locale locale = Locale.US;
        StringBuilder sbG = C1151a.g(j10, "Pos: ", ", limit: ");
        sbG.append(j11);
        sbG.append(", len: ");
        sbG.append(i10);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbG.toString()), indexOutOfBoundsException);
    }
}
