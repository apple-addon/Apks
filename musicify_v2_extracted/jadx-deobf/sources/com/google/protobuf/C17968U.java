package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.HashSet;

/* JADX INFO: renamed from: com.google.protobuf.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17968U {

    /* JADX INFO: renamed from: b */
    public static final a f57301b = new a();

    /* JADX INFO: renamed from: a */
    public final b f57302a;

    /* JADX INFO: renamed from: com.google.protobuf.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC17986f0 {
        @Override // com.google.protobuf.InterfaceC17986f0
        /* JADX INFO: renamed from: a */
        public final InterfaceC17984e0 mo23224a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.InterfaceC17986f0
        /* JADX INFO: renamed from: b */
        public final boolean mo23225b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC17986f0 {

        /* JADX INFO: renamed from: a */
        public InterfaceC17986f0[] f57303a;

        @Override // com.google.protobuf.InterfaceC17986f0
        /* JADX INFO: renamed from: a */
        public final InterfaceC17984e0 mo23224a(Class<?> cls) {
            for (InterfaceC17986f0 interfaceC17986f0 : this.f57303a) {
                if (interfaceC17986f0.mo23225b(cls)) {
                    return interfaceC17986f0.mo23224a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.protobuf.InterfaceC17986f0
        /* JADX INFO: renamed from: b */
        public final boolean mo23225b(Class<?> cls) {
            for (InterfaceC17986f0 interfaceC17986f0 : this.f57303a) {
                if (interfaceC17986f0.mo23225b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C17968U() {
        InterfaceC17986f0 interfaceC17986f0;
        try {
            HashSet hashSet = C18003o.f57414a;
            interfaceC17986f0 = (InterfaceC17986f0) C18003o.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC17986f0 = f57301b;
        }
        InterfaceC17986f0[] interfaceC17986f0Arr = {C17941G.f57162a, interfaceC17986f0};
        b bVar = new b();
        bVar.f57303a = interfaceC17986f0Arr;
        Charset charset = C17949K.f57250a;
        this.f57302a = bVar;
    }
}
