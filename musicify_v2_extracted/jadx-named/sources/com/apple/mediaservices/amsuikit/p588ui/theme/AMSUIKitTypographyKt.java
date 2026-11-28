package com.apple.mediaservices.amsuikit.p588ui.theme;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p067D1.C0761p;
import p295O1.C4302p;
import p295O1.C4303q;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m26487d2 = {"Lz1/X;", "tall", "(Lz1/X;)Lz1/X;", "short", "emphasized", "", "factor", "scale", "(Lz1/X;F)Lz1/X;", "", "SHORT_LEADING_DELTA", "I", "TALL_LEADING_DELTA", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSUIKitTypographyKt {
    private static final int SHORT_LEADING_DELTA = -2;
    private static final int TALL_LEADING_DELTA = 2;

    public static final C25665X emphasized(C25665X c25665x) {
        C19981l.m26525g(c25665x, "<this>");
        return C25665X.m31994a(c25665x, 0L, 0L, C0761p.f2518f, null, 0L, null, 0, 0L, null, null, 0, 16777211);
    }

    public static final C25665X scale(C25665X c25665x, float f10) {
        C19981l.m26525g(c25665x, "<this>");
        long j10 = c25665x.f88249a.f88199b;
        C4303q.m6508g(j10);
        long jM6517p = C4303q.m6517p(j10 & 1095216660480L, C4302p.m6500c(j10) * f10);
        long j11 = c25665x.f88250b.f88340c;
        C4303q.m6508g(j11);
        return C25665X.m31994a(c25665x, 0L, jM6517p, null, null, 0L, null, 0, C4303q.m6517p(1095216660480L & j11, C4302p.m6500c(j11) * f10), null, null, 0, 16646141);
    }

    /* JADX INFO: renamed from: short, reason: not valid java name */
    public static final C25665X m32758short(C25665X c25665x) {
        C19981l.m26525g(c25665x, "<this>");
        return C25665X.m31994a(c25665x, 0L, 0L, null, null, 0L, null, 0, C4303q.m6517p(4294967296L, C4302p.m6500c(c25665x.f88250b.f88340c) - 2), null, null, 0, 16646143);
    }

    public static final C25665X tall(C25665X c25665x) {
        C19981l.m26525g(c25665x, "<this>");
        return C25665X.m31994a(c25665x, 0L, 0L, null, null, 0L, null, 0, C4303q.m6517p(4294967296L, C4302p.m6500c(c25665x.f88250b.f88340c) + 2), null, null, 0, 16646143);
    }
}
