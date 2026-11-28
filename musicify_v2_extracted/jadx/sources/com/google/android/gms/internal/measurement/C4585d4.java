package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4585d4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4585d4 f53712c = new C4585d4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f53714b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M3 f53713a = new M3();

    public final <T> InterfaceC4599f4<T> a(Class<T> cls) {
        Charset charset = C4709v3.f53901a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f53714b;
        InterfaceC4599f4<T> interfaceC4599f4L = (InterfaceC4599f4) concurrentHashMap.get(cls);
        if (interfaceC4599f4L == null) {
            M3 m10 = this.f53713a;
            m10.getClass();
            AbstractC4695t3.class.isAssignableFrom(cls);
            S3 s3C = m10.f53556a.c(cls);
            boolean zC = s3C.c();
            C4633k3 c4633k3 = C4626j3.f53788a;
            if (zC) {
                interfaceC4599f4L = new X3<>(s3C.a());
            } else {
                if (O3.f53575a[s3C.b().ordinal()] == 1) {
                    c4633k3 = null;
                }
                interfaceC4599f4L = W3.l(s3C, c4633k3);
            }
            InterfaceC4599f4<T> interfaceC4599f4 = (InterfaceC4599f4) concurrentHashMap.putIfAbsent(cls, interfaceC4599f4L);
            if (interfaceC4599f4 != null) {
                return interfaceC4599f4;
            }
        }
        return interfaceC4599f4L;
    }
}
