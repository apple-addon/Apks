package com.apple.mediaservices.amsuikit.ui.theme;

import D1.p;
import O1.q;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lz1/X;", "tall", "(Lz1/X;)Lz1/X;", "short", "emphasized", "", "factor", "scale", "(Lz1/X;F)Lz1/X;", "", "SHORT_LEADING_DELTA", "I", "TALL_LEADING_DELTA", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSUIKitTypographyKt {
    private static final int SHORT_LEADING_DELTA = -2;
    private static final int TALL_LEADING_DELTA = 2;

    public static final X emphasized(X x10) {
        l.g(x10, "<this>");
        return X.a(x10, 0L, 0L, p.f2519f, null, 0L, null, 0, 0L, null, null, 0, 16777211);
    }

    public static final X scale(X x10, float f10) {
        l.g(x10, "<this>");
        long j10 = x10.f86331a.f86282b;
        q.g(j10);
        long jP = q.p(j10 & 1095216660480L, O1.p.c(j10) * f10);
        long j11 = x10.f86332b.f86422c;
        q.g(j11);
        return X.a(x10, 0L, jP, null, null, 0L, null, 0, q.p(1095216660480L & j11, O1.p.c(j11) * f10), null, null, 0, 16646141);
    }

    /* JADX INFO: renamed from: short, reason: not valid java name */
    public static final X m453short(X x10) {
        l.g(x10, "<this>");
        return X.a(x10, 0L, 0L, null, null, 0L, null, 0, q.p(4294967296L, O1.p.c(x10.f86332b.f86422c) - 2), null, null, 0, 16646143);
    }

    public static final X tall(X x10) {
        l.g(x10, "<this>");
        return X.a(x10, 0L, 0L, null, null, 0L, null, 0, q.p(4294967296L, O1.p.c(x10.f86332b.f86422c) + 2), null, null, 0, 16646143);
    }
}
