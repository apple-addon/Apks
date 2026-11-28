package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55823b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55824a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC4887f0 {
        @Override // com.google.protobuf.InterfaceC4887f0
        public final InterfaceC4885e0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.InterfaceC4887f0
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC4887f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC4887f0[] f55825a;

        @Override // com.google.protobuf.InterfaceC4887f0
        public final InterfaceC4885e0 a(Class<?> cls) {
            for (InterfaceC4887f0 interfaceC4887f0 : this.f55825a) {
                if (interfaceC4887f0.b(cls)) {
                    return interfaceC4887f0.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.protobuf.InterfaceC4887f0
        public final boolean b(Class<?> cls) {
            for (InterfaceC4887f0 interfaceC4887f0 : this.f55825a) {
                if (interfaceC4887f0.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public U() {
        InterfaceC4887f0 interfaceC4887f0;
        try {
            HashSet hashSet = C4904o.f55933a;
            interfaceC4887f0 = (InterfaceC4887f0) C4904o.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC4887f0 = f55823b;
        }
        InterfaceC4887f0[] interfaceC4887f0Arr = {G.f55685a, interfaceC4887f0};
        b bVar = new b();
        bVar.f55825a = interfaceC4887f0Arr;
        Charset charset = K.f55772a;
        this.f55824a = bVar;
    }
}
