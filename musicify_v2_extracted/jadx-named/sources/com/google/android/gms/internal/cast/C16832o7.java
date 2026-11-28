package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16832o7 {

    /* JADX INFO: renamed from: c */
    public static final C16832o7 f54673c = new C16832o7();

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f54675b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final C16715b7 f54674a = new C16715b7();

    /* JADX INFO: renamed from: a */
    public final InterfaceC16859r7 m20632a(Class cls) {
        InterfaceC16859r7 c16814m7;
        Charset charset = C16626Q6.f54409a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f54675b;
        InterfaceC16859r7 interfaceC16859r7 = (InterfaceC16859r7) concurrentHashMap.get(cls);
        if (interfaceC16859r7 != null) {
            return interfaceC16859r7;
        }
        C16715b7 c16715b7 = this.f54674a;
        c16715b7.getClass();
        C16501B1 c16501b1 = C16868s7.f54728a;
        if (!AbstractC16578K6.class.isAssignableFrom(cls)) {
            int i10 = C16813m6.f54648a;
        }
        InterfaceC16760g7 interfaceC16760g7Mo20386c = ((C16706a7) c16715b7.f54528a).mo20386c(cls);
        if (interfaceC16760g7Mo20386c.mo20491a()) {
            int i11 = C16813m6.f54648a;
            C16501B1 c16501b2 = C16868s7.f54728a;
            C16929z6 c16929z6 = C16498A6.f54303a;
            c16814m7 = new C16814m7(c16501b2, interfaceC16760g7Mo20386c.mo20492b());
        } else {
            int i12 = C16813m6.f54648a;
            int i13 = C16823n7.f54658a;
            int i14 = C16689Y6.f54472a;
            C16501B1 c16501b3 = C16868s7.f54728a;
            C16929z6 c16929z7 = interfaceC16760g7Mo20386c.mo20493c() + (-1) != 1 ? C16498A6.f54303a : null;
            int i15 = C16751f7.f54574a;
            c16814m7 = C16805l7.m20597l(interfaceC16760g7Mo20386c, c16501b3, c16929z7);
        }
        InterfaceC16859r7 interfaceC16859r8 = (InterfaceC16859r7) concurrentHashMap.putIfAbsent(cls, c16814m7);
        return interfaceC16859r8 != null ? interfaceC16859r8 : c16814m7;
    }
}
