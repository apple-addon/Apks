package p626ej;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: ej.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18314b<MessageType extends InterfaceC18328p> implements InterfaceC18330r<MessageType> {
    static {
        int i10 = C18318f.f58891b;
    }

    /* JADX INFO: renamed from: b */
    public static void m24336b(InterfaceC18328p interfaceC18328p) throws C18322j {
        C18334v c18334v;
        if (interfaceC18328p == null || interfaceC18328p.isInitialized()) {
            return;
        }
        if (interfaceC18328p instanceof AbstractC18313a) {
            c18334v = new C18334v();
        } else {
            c18334v = new C18334v();
        }
        C18322j c18322j = new C18322j(c18334v.getMessage());
        c18322j.f58917a = interfaceC18328p;
        throw c18322j;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC18328p m24337c(ByteArrayInputStream byteArrayInputStream, C18318f c18318f) throws C18322j {
        MessageType messagetypeMo10460a;
        try {
            int i10 = byteArrayInputStream.read();
            if (i10 == -1) {
                messagetypeMo10460a = null;
            } else {
                if ((i10 & 128) != 0) {
                    i10 &= 127;
                    int i11 = 7;
                    while (true) {
                        if (i11 < 32) {
                            int i12 = byteArrayInputStream.read();
                            if (i12 == -1) {
                                throw C18322j.m24430a();
                            }
                            i10 |= (i12 & 127) << i11;
                            if ((i12 & 128) == 0) {
                                break;
                            }
                            i11 += 7;
                        } else {
                            while (true) {
                                if (i11 >= 64) {
                                    throw new C18322j("CodedInputStream encountered a malformed varint.");
                                }
                                int i13 = byteArrayInputStream.read();
                                if (i13 == -1) {
                                    throw C18322j.m24430a();
                                }
                                if ((i13 & 128) == 0) {
                                    break;
                                }
                                i11 += 7;
                            }
                        }
                    }
                }
                C18316d c18316d = new C18316d(new AbstractC18313a.a.C26214a(byteArrayInputStream, i10));
                messagetypeMo10460a = mo10460a(c18316d, c18318f);
                try {
                    c18316d.m24356a(0);
                } catch (C18322j e10) {
                    e10.f58917a = messagetypeMo10460a;
                    throw e10;
                }
            }
            m24336b(messagetypeMo10460a);
            return messagetypeMo10460a;
        } catch (IOException e11) {
            throw new C18322j(e11.getMessage());
        }
    }
}
