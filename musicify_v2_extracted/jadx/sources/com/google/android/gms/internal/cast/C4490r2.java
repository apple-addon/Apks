package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4490r2 implements Ed.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4490r2 f53273a = new C4490r2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4490r2 f53274b = new C4490r2();

    @Override // Ed.g
    public Object apply(Object obj) {
        AbstractC4431j6 abstractC4431j6 = (AbstractC4431j6) obj;
        abstractC4431j6.getClass();
        try {
            K6 k10 = (K6) abstractC4431j6;
            int iA = k10.a();
            byte[] bArr = new byte[iA];
            Logger logger = AbstractC4526v6.f53347d;
            C4510t6 c4510t6 = new C4510t6(bArr, iA);
            k10.h(c4510t6);
            if (iA - c4510t6.f53322h == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            String name = abstractC4431j6.getClass().getName();
            throw new RuntimeException(F9.k.c(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
