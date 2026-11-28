package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 implements p044bk.c<Ij.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f58264a = new C0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58265b = new g0("kotlin.uuid.Uuid", dk.d.i.f56960a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        String strConcat;
        kotlin.jvm.internal.l.g(decoder, "decoder");
        String uuidString = decoder.p0();
        kotlin.jvm.internal.l.g(uuidString, "uuidString");
        int length = uuidString.length();
        Ij.a aVar = Ij.a.f7829c;
        if (length == 32) {
            long jD = Gj.d.d(0, 16, uuidString);
            long jD2 = Gj.d.d(16, 32, uuidString);
            if (jD != 0 || jD2 != 0) {
                return new Ij.a(jD, jD2);
            }
        } else {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (uuidString.length() <= 64) {
                    strConcat = uuidString;
                } else {
                    String strSubstring = uuidString.substring(0, 64);
                    kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                    strConcat = strSubstring.concat("...");
                }
                sb2.append(strConcat);
                sb2.append("\" of length ");
                sb2.append(uuidString.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            long jD3 = Gj.d.d(0, 8, uuidString);
            Ij.b.d(8, uuidString);
            long jD4 = Gj.d.d(9, 13, uuidString);
            Ij.b.d(13, uuidString);
            long jD5 = Gj.d.d(14, 18, uuidString);
            Ij.b.d(18, uuidString);
            long jD6 = Gj.d.d(19, 23, uuidString);
            Ij.b.d(23, uuidString);
            long j10 = (jD4 << 16) | (jD3 << 32) | jD5;
            long jD7 = Gj.d.d(24, 36, uuidString) | (jD6 << 48);
            if (j10 != 0 || jD7 != 0) {
                return new Ij.a(j10, jD7);
            }
        }
        return aVar;
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58265b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        Ij.a value = (Ij.a) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        encoder.D0(value.toString());
    }
}
