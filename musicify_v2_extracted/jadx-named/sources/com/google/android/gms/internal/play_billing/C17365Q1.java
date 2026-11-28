package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import p149Gj.C1727r;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17365Q1 {

    /* JADX INFO: renamed from: b */
    public static final C17365Q1 f55463b = new C17365Q1();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f55464a = new ConcurrentHashMap();

    public C17365Q1() {
        int i10 = C17454k1.f55564a;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17376T1 m21921a(Class cls) {
        InterfaceC17376T1 interfaceC17376T1M21891w;
        ConcurrentHashMap concurrentHashMap = this.f55464a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (InterfaceC17376T1) obj;
        }
        C1727r c1727r = C17380U1.f55486a;
        if (!AbstractC17479p1.class.isAssignableFrom(cls)) {
            int i10 = C17348M0.f55421a;
        }
        int i11 = C17348M0.f55421a;
        if (!AbstractC17479p1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            InterfaceC17341K1 interfaceC17341K1 = (InterfaceC17341K1) AbstractC17479p1.m22129n(cls.asSubclass(AbstractC17479p1.class)).mo21773i(3);
            boolean zMo21836b = interfaceC17341K1.mo21836b();
            C17424e1 c17424e1 = C17429f1.f55545a;
            if (zMo21836b) {
                interfaceC17376T1M21891w = new C17361P1(C17380U1.f55486a, interfaceC17341K1.mo21835a());
            } else {
                C1727r c1727r2 = C17380U1.f55486a;
                if (interfaceC17341K1.mo21837c() - 1 == 1) {
                    c17424e1 = null;
                }
                interfaceC17376T1M21891w = C17357O1.m21891w(interfaceC17341K1, c1727r2, c17424e1);
            }
            InterfaceC17376T1 interfaceC17376T1 = (InterfaceC17376T1) concurrentHashMap.putIfAbsent(cls, interfaceC17376T1M21891w);
            return interfaceC17376T1 != null ? interfaceC17376T1 : interfaceC17376T1M21891w;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
