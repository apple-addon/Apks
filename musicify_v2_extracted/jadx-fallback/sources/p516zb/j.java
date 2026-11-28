package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final java.lang.String a(java.lang.String r3) {
            java.lang.String r0 = "signatureString"
            kotlin.jvm.internal.l.g(r3, r0)
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L5c
            byte[] r3 = r3.getBytes(r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = "SHA-1"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Exception -> L5c
            int r1 = r3.length     // Catch: java.lang.Exception -> L5c
            r2 = 0
            r0.update(r3, r2, r1)     // Catch: java.lang.Exception -> L5c
            byte[] r3 = r0.digest()     // Catch: java.lang.Exception -> L5c
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.Exception -> L5c
            r0 = 16
            byte[] r3 = java.util.Arrays.copyOf(r3, r0)     // Catch: java.lang.Exception -> L5c
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Exception -> L5c
            lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> L5c
            lb.b$b r0 = r0.h()     // Catch: java.lang.Exception -> L5c
            com.apple.android.music.foothill.impl.c r0 = r0.f64310a     // Catch: java.lang.Exception -> L5c
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer     // Catch: java.lang.Exception -> L5c
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch: java.lang.Exception -> L5c
            r0.<init>(r3)     // Catch: java.lang.Exception -> L5c
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r3 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion     // Catch: java.lang.Exception -> L5c
            r3.getClass()     // Catch: java.lang.Exception -> L5c
            int r1 = com.apple.android.music.foothill.javanative.FootHillPublic.access$getKFPJSKeyStorePlatformAndroid$cp()     // Catch: java.lang.Exception -> L5c
            int r3 = r3.FairPlayJSSign(r1, r0)     // Catch: java.lang.Exception -> L5c
            H1.a.n(r3)     // Catch: java.lang.Exception -> L5c
            r1 = 16
            byte[] r3 = Pb.e.f(r0, r1)     // Catch: java.lang.Exception -> L5c
            r0 = 2
            java.lang.String r3 = android.util.Base64.encodeToString(r3, r0)     // Catch: java.lang.Exception -> L5c
            return r3
        L5c:
            r3 = 0
            return r3
    }

    public static java.lang.Object b(java.util.List r6, java.lang.String r7, p150gi.i r8, int r9) throws p400tb.g {
            zb.i r0 = new zb.i
            r5 = 0
            r2 = 0
            java.lang.String r3 = "com.apple.Fuse"
            r1 = r6
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r6 = Pb.e.b(r0, r8)
            return r6
    }
}
