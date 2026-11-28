package com.apple.android.music.data.emoji.db.dao;

import O1.n;
import S.T0;
import X0.e;
import com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt;
import kotlin.Unit;
import p308oi.l;
import p446w0.C6370a4;
import p446w0.C6416h1;
import p446w0.F0;
import p446w0.U0;
import p486y0.C6894n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42991c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f42989a = i10;
        this.f42990b = obj;
        this.f42991c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f42990b;
        Object obj3 = this.f42991c;
        switch (this.f42989a) {
            case 0:
                return Long.valueOf(EmojiRecentlyUsedDao_Impl.insert$lambda$0((EmojiRecentlyUsedDao_Impl) obj2, (EmojiRecentlyUsed) obj3, (p295o5.a) obj));
            case 1:
                return WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController$lambda$0((IWebHandlerWithResult) obj2, (l) obj3, ((Boolean) obj).booleanValue());
            default:
                X0.c cVar = (X0.c) obj;
                F0 f10 = (F0) obj3;
                T0 t9 = C6416h1.f79178a;
                float f11 = U0.f78631a;
                float fA1 = cVar.A1(f11);
                float fA2 = cVar.A1(f11);
                float fA3 = cVar.A1(C6894n.f84651i);
                float f12 = 2;
                float f13 = (fA2 - fA3) / f12;
                float f14 = 7;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (cVar.c() >> 32)) - (f14 * fA1)) / f14;
                C6370a4 c6370a4 = (C6370a4) obj2;
                long j10 = c6370a4.f78900a;
                int i10 = (int) (j10 >> 32);
                int i11 = (int) (j10 & 4294967295L);
                long j11 = c6370a4.f78901b;
                int i12 = (int) (j11 >> 32);
                int i13 = (int) (j11 & 4294967295L);
                float f15 = fA1 + fIntBitsToFloat;
                float f16 = fIntBitsToFloat / f12;
                float fIntBitsToFloat2 = (i10 * f15) + (c6370a4.f78902c ? fA1 / f12 : 0.0f) + f16;
                float f17 = (i11 * fA2) + f13;
                float f18 = i12 * f15;
                if (c6370a4.f78903d) {
                    fA1 /= f12;
                }
                float fIntBitsToFloat3 = f18 + fA1 + f16;
                float f19 = (i13 * fA2) + f13;
                boolean z10 = cVar.getLayoutDirection() == n.Rtl;
                if (z10) {
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.c() >> 32)) - fIntBitsToFloat2;
                    fIntBitsToFloat3 = Float.intBitsToFloat((int) (cVar.c() >> 32)) - fIntBitsToFloat3;
                }
                float fIntBitsToFloat4 = fIntBitsToFloat3;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i11 == i13 ? fIntBitsToFloat4 - fIntBitsToFloat2 : z10 ? -fIntBitsToFloat2 : Float.intBitsToFloat((int) (cVar.c() >> 32)) - fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fA3)) & 4294967295L);
                long j12 = f10.f78154v;
                e.u1(cVar, j12, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, 0, 120);
                if (i11 != i13) {
                    for (int i14 = (i13 - i11) - 1; i14 > 0; i14--) {
                        e.u1(cVar, j12, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i14 * fA2) + f17)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fA3)) & 4294967295L), 0.0f, 0, 120);
                    }
                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(cVar.getLayoutDirection() != n.Ltr ? Float.intBitsToFloat((int) (cVar.c() >> 32)) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L);
                    if (z10) {
                        fIntBitsToFloat4 -= Float.intBitsToFloat((int) (cVar.c() >> 32));
                    }
                    e.u1(cVar, j12, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA3)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32), 0.0f, 0, 120);
                }
                cVar.Z1();
                return Unit.f62964a;
        }
    }
}
