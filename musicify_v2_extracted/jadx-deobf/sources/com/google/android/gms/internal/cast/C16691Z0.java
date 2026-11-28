package com.google.android.gms.internal.cast;

import p118F9.C1365k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16691Z0 implements InterfaceC16683Y0 {

    /* JADX INFO: renamed from: a */
    public final C16700a1 f54481a;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC16683Y0 f54482b;

    /* JADX INFO: renamed from: c */
    public Object f54483c;

    public C16691Z0() {
        C16719c2 c16719c2 = C16719c2.f54532b;
        this.f54481a = new C16700a1();
        this.f54482b = c16719c2;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC16683Y0
    /* JADX INFO: renamed from: a */
    public final Object mo20369a() {
        InterfaceC16683Y0 interfaceC16683Y0 = this.f54482b;
        C16502B2 c16502b2 = C16502B2.f54307b;
        if (interfaceC16683Y0 != c16502b2) {
            synchronized (this.f54481a) {
                try {
                    if (this.f54482b != c16502b2) {
                        Object objMo20369a = this.f54482b.mo20369a();
                        this.f54483c = objMo20369a;
                        this.f54482b = c16502b2;
                        return objMo20369a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f54483c;
    }

    public final String toString() {
        Object objM2299c = this.f54482b;
        if (objM2299c == C16502B2.f54307b) {
            String strValueOf = String.valueOf(this.f54483c);
            objM2299c = C1365k.m2299c(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String strValueOf2 = String.valueOf(objM2299c);
        return C1365k.m2299c(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
    }
}
