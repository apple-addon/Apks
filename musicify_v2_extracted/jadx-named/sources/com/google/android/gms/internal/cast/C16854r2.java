package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.logging.Logger;
import p101Ed.InterfaceC1065g;
import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16854r2 implements InterfaceC1065g {

    /* JADX INFO: renamed from: a */
    public static final C16854r2 f54713a = new C16854r2();

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C16854r2 f54714b = new C16854r2();

    @Override // p101Ed.InterfaceC1065g
    public Object apply(Object obj) {
        AbstractC16786j6 abstractC16786j6 = (AbstractC16786j6) obj;
        abstractC16786j6.getClass();
        try {
            AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) abstractC16786j6;
            int iMo20417a = abstractC16578K6.mo20417a();
            byte[] bArr = new byte[iMo20417a];
            Logger logger = AbstractC16894v6.f54788d;
            C16876t6 c16876t6 = new C16876t6(bArr, iMo20417a);
            abstractC16578K6.m20422h(c16876t6);
            if (iMo20417a - c16876t6.f54763h == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            String name = abstractC16786j6.getClass().getName();
            throw new RuntimeException(C1365k.m2299c(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
