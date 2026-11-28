package com.apple.android.music.data.emoji.p584db.dao;

import com.apple.android.music.data.emoji.p584db.entities.EmojiRecentlyUsed;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.IWebHandlerWithResult;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt;
import kotlin.Unit;
import p295O1.EnumC4300n;
import p377S.C5559T0;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p920w0.C23900F0;
import p920w0.C24004U0;
import p920w0.C24050a4;
import p920w0.C24103h1;
import p963y0.C25258n;

/* JADX INFO: renamed from: com.apple.android.music.data.emoji.db.dao.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12325b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44199a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f44200b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f44201c;

    public /* synthetic */ C12325b(Object obj, int i10, Object obj2) {
        this.f44199a = i10;
        this.f44200b = obj;
        this.f44201c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f44200b;
        Object obj3 = this.f44201c;
        switch (this.f44199a) {
            case 0:
                return Long.valueOf(EmojiRecentlyUsedDao_Impl.insert$lambda$0((EmojiRecentlyUsedDao_Impl) obj2, (EmojiRecentlyUsed) obj3, (InterfaceC21050a) obj));
            case 1:
                return WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController$lambda$0((IWebHandlerWithResult) obj2, (InterfaceC21233l) obj3, ((Boolean) obj).booleanValue());
            default:
                InterfaceC7566c interfaceC7566c = (InterfaceC7566c) obj;
                C23900F0 c23900f0 = (C23900F0) obj3;
                C5559T0 c5559t0 = C24103h1.f80975a;
                float f10 = C24004U0.f80414a;
                float fMo6312A1 = interfaceC7566c.mo6312A1(f10);
                float fMo6312A2 = interfaceC7566c.mo6312A1(f10);
                float fMo6312A3 = interfaceC7566c.mo6312A1(C25258n.f86529i);
                float f11 = 2;
                float f12 = (fMo6312A2 - fMo6312A3) / f11;
                float f13 = 7;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - (f13 * fMo6312A1)) / f13;
                C24050a4 c24050a4 = (C24050a4) obj2;
                long j10 = c24050a4.f80689a;
                int i10 = (int) (j10 >> 32);
                int i11 = (int) (j10 & 4294967295L);
                long j11 = c24050a4.f80690b;
                int i12 = (int) (j11 >> 32);
                int i13 = (int) (j11 & 4294967295L);
                float f14 = fMo6312A1 + fIntBitsToFloat;
                float f15 = fIntBitsToFloat / f11;
                float fIntBitsToFloat2 = (i10 * f14) + (c24050a4.f80691c ? fMo6312A1 / f11 : 0.0f) + f15;
                float f16 = (i11 * fMo6312A2) + f12;
                float f17 = i12 * f14;
                if (c24050a4.f80692d) {
                    fMo6312A1 /= f11;
                }
                float fIntBitsToFloat3 = f17 + fMo6312A1 + f15;
                float f18 = (i13 * fMo6312A2) + f12;
                boolean z10 = interfaceC7566c.getLayoutDirection() == EnumC4300n.Rtl;
                if (z10) {
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fIntBitsToFloat2;
                    fIntBitsToFloat3 = Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fIntBitsToFloat3;
                }
                float fIntBitsToFloat4 = fIntBitsToFloat3;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f16)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i11 == i13 ? fIntBitsToFloat4 - fIntBitsToFloat2 : z10 ? -fIntBitsToFloat2 : Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) - fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fMo6312A3)) & 4294967295L);
                long j12 = c23900f0.f79926v;
                InterfaceC7568e.m10047u1(interfaceC7566c, j12, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, 0, 120);
                if (i11 != i13) {
                    for (int i14 = (i13 - i11) - 1; i14 > 0; i14--) {
                        InterfaceC7568e.m10047u1(interfaceC7566c, j12, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i14 * fMo6312A2) + f16)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fMo6312A3)) & 4294967295L), 0.0f, 0, 120);
                    }
                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(interfaceC7566c.getLayoutDirection() != EnumC4300n.Ltr ? Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32)) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(f18)) & 4294967295L);
                    if (z10) {
                        fIntBitsToFloat4 -= Float.intBitsToFloat((int) (interfaceC7566c.mo10050c() >> 32));
                    }
                    InterfaceC7568e.m10047u1(interfaceC7566c, j12, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fMo6312A3)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32), 0.0f, 0, 120);
                }
                interfaceC7566c.mo10035Z1();
                return Unit.f64582a;
        }
    }
}
