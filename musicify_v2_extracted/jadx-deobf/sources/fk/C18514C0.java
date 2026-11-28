package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1713d;
import p190Ij.C2429a;
import p190Ij.C2430b;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18514C0 implements InterfaceC10091c<C2429a> {

    /* JADX INFO: renamed from: a */
    public static final C18514C0 f59814a = new C18514C0();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59815b = new C18550g0("kotlin.uuid.Uuid", AbstractC18176d.i.f58471a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        String strConcat;
        C19981l.m26525g(decoder, "decoder");
        String uuidString = decoder.mo1954p0();
        C19981l.m26525g(uuidString, "uuidString");
        int length = uuidString.length();
        C2429a c2429a = C2429a.f7918c;
        if (length == 32) {
            long jM2913d = C1713d.m2913d(0, 16, uuidString);
            long jM2913d2 = C1713d.m2913d(16, 32, uuidString);
            if (jM2913d != 0 || jM2913d2 != 0) {
                return new C2429a(jM2913d, jM2913d2);
            }
        } else {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (uuidString.length() <= 64) {
                    strConcat = uuidString;
                } else {
                    String strSubstring = uuidString.substring(0, 64);
                    C19981l.m26524f(strSubstring, "substring(...)");
                    strConcat = strSubstring.concat("...");
                }
                sb2.append(strConcat);
                sb2.append("\" of length ");
                sb2.append(uuidString.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            long jM2913d3 = C1713d.m2913d(0, 8, uuidString);
            C2430b.m3830d(8, uuidString);
            long jM2913d4 = C1713d.m2913d(9, 13, uuidString);
            C2430b.m3830d(13, uuidString);
            long jM2913d5 = C1713d.m2913d(14, 18, uuidString);
            C2430b.m3830d(18, uuidString);
            long jM2913d6 = C1713d.m2913d(19, 23, uuidString);
            C2430b.m3830d(23, uuidString);
            long j10 = (jM2913d4 << 16) | (jM2913d3 << 32) | jM2913d5;
            long jM2913d7 = C1713d.m2913d(24, 36, uuidString) | (jM2913d6 << 48);
            if (j10 != 0 || jM2913d7 != 0) {
                return new C2429a(j10, jM2913d7);
            }
        }
        return c2429a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59815b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        C2429a value = (C2429a) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        encoder.mo3426D0(value.toString());
    }
}
