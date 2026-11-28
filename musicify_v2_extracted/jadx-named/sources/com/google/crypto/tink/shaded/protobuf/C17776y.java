package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17776y {

    /* JADX INFO: renamed from: a */
    public static final Charset f57012a = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: b */
    public static final byte[] f57013b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends a> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean m23015a();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: i */
        void mo22689i();

        /* JADX INFO: renamed from: j */
        boolean mo22690j();

        /* JADX INFO: renamed from: k */
        d<E> mo22604k(int i10);
    }

    static {
        Charset.forName(C16311C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f57013b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC17748i.a(bArr, 0, 0, false).mo22814g(0);
        } catch (C17777z e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m23012a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m23013b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC17774w m23014c(Object obj, Object obj2) {
        AbstractC17774w.a aVarMo22628c = ((InterfaceC17722P) obj).mo22628c();
        InterfaceC17722P interfaceC17722P = (InterfaceC17722P) obj2;
        if (!aVarMo22628c.f57007a.getClass().isInstance(interfaceC17722P)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        aVarMo22628c.m23008h();
        AbstractC17774w.a.m23005j(aVarMo22628c.f57008b, (AbstractC17774w) ((AbstractC17732a) interfaceC17722P));
        return aVarMo22628c.m23007g();
    }
}
