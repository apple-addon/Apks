package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17714H {

    /* JADX INFO: renamed from: b */
    public static final a f56859b = new a();

    /* JADX INFO: renamed from: a */
    public final b f56860a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC17721O {
        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
        /* JADX INFO: renamed from: a */
        public final InterfaceC17720N mo22612a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
        /* JADX INFO: renamed from: b */
        public final boolean mo22613b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC17721O {

        /* JADX INFO: renamed from: a */
        public InterfaceC17721O[] f56861a;

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
        /* JADX INFO: renamed from: a */
        public final InterfaceC17720N mo22612a(Class<?> cls) {
            for (InterfaceC17721O interfaceC17721O : this.f56861a) {
                if (interfaceC17721O.mo22613b(cls)) {
                    return interfaceC17721O.mo22612a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17721O
        /* JADX INFO: renamed from: b */
        public final boolean mo22613b(Class<?> cls) {
            for (InterfaceC17721O interfaceC17721O : this.f56861a) {
                if (interfaceC17721O.mo22613b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C17714H() {
        InterfaceC17721O interfaceC17721O;
        try {
            interfaceC17721O = (InterfaceC17721O) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC17721O = f56859b;
        }
        InterfaceC17721O[] interfaceC17721OArr = {C17773v.f57006a, interfaceC17721O};
        b bVar = new b();
        bVar.f56861a = interfaceC17721OArr;
        Charset charset = C17776y.f57012a;
        this.f56860a = bVar;
    }
}
