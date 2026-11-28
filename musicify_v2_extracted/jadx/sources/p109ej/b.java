package p109ej;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import p109ej.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<MessageType extends p> implements r<MessageType> {
    static {
        int i10 = f.f57370b;
    }

    public static void b(p pVar) throws j {
        v vVar;
        if (pVar == null || pVar.isInitialized()) {
            return;
        }
        if (pVar instanceof a) {
            vVar = new v();
        } else {
            vVar = new v();
        }
        j jVar = new j(vVar.getMessage());
        jVar.f57396a = pVar;
        throw jVar;
    }

    public final p c(ByteArrayInputStream byteArrayInputStream, f fVar) throws j {
        MessageType messagetypeA;
        try {
            int i10 = byteArrayInputStream.read();
            if (i10 == -1) {
                messagetypeA = null;
            } else {
                if ((i10 & 128) != 0) {
                    i10 &= 127;
                    int i11 = 7;
                    while (true) {
                        if (i11 < 32) {
                            int i12 = byteArrayInputStream.read();
                            if (i12 == -1) {
                                throw j.a();
                            }
                            i10 |= (i12 & 127) << i11;
                            if ((i12 & 128) == 0) {
                                break;
                            }
                            i11 += 7;
                        } else {
                            while (true) {
                                if (i11 >= 64) {
                                    throw new j("CodedInputStream encountered a malformed varint.");
                                }
                                int i13 = byteArrayInputStream.read();
                                if (i13 == -1) {
                                    throw j.a();
                                }
                                if ((i13 & 128) == 0) {
                                    break;
                                }
                                i11 += 7;
                            }
                        }
                    }
                }
                d dVar = new d(new a.AbstractC0676a.C0677a(byteArrayInputStream, i10));
                messagetypeA = a(dVar, fVar);
                try {
                    dVar.a(0);
                } catch (j e10) {
                    e10.f57396a = messagetypeA;
                    throw e10;
                }
            }
            b(messagetypeA);
            return messagetypeA;
        } catch (IOException e11) {
            throw new j(e11.getMessage());
        }
    }
}
