package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55386b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55387a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements O {
        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final N a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements O {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O[] f55388a;

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final N a(Class<?> cls) {
            for (O o10 : this.f55388a) {
                if (o10.b(cls)) {
                    return o10.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.O
        public final boolean b(Class<?> cls) {
            for (O o10 : this.f55388a) {
                if (o10.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public H() {
        O o10;
        try {
            o10 = (O) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            o10 = f55386b;
        }
        O[] oArr = {C4870v.f55532a, o10};
        b bVar = new b();
        bVar.f55388a = oArr;
        Charset charset = C4873y.f55538a;
        this.f55387a = bVar;
    }
}
