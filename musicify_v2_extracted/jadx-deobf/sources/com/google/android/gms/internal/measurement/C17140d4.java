package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17140d4 {

    /* JADX INFO: renamed from: c */
    public static final C17140d4 f55156c = new C17140d4();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f55158b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C17018M3 f55157a = new C17018M3();

    /* JADX INFO: renamed from: a */
    public final <T> InterfaceC17156f4<T> m21408a(Class<T> cls) {
        Charset charset = C17268v3.f55346a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f55158b;
        InterfaceC17156f4<T> interfaceC17156f4M21343l = (InterfaceC17156f4) concurrentHashMap.get(cls);
        if (interfaceC17156f4M21343l == null) {
            C17018M3 c17018m3 = this.f55157a;
            c17018m3.getClass();
            AbstractC17254t3.class.isAssignableFrom(cls);
            InterfaceC17059S3 interfaceC17059S3Mo5186c = c17018m3.f54999a.mo5186c(cls);
            boolean zMo21288c = interfaceC17059S3Mo5186c.mo21288c();
            C17191k3 c17191k3 = C17184j3.f55232a;
            if (zMo21288c) {
                interfaceC17156f4M21343l = new C17094X3<>(interfaceC17059S3Mo5186c.mo21286a());
            } else {
                if (C17032O3.f55018a[interfaceC17059S3Mo5186c.mo21287b().ordinal()] == 1) {
                    c17191k3 = null;
                }
                interfaceC17156f4M21343l = C17087W3.m21343l(interfaceC17059S3Mo5186c, c17191k3);
            }
            InterfaceC17156f4<T> interfaceC17156f4 = (InterfaceC17156f4) concurrentHashMap.putIfAbsent(cls, interfaceC17156f4M21343l);
            if (interfaceC17156f4 != null) {
                return interfaceC17156f4;
            }
        }
        return interfaceC17156f4M21343l;
    }
}
