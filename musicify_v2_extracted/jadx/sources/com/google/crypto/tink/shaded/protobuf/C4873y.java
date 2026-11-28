package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4873y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f55538a = Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f55539b;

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
        boolean a();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<E> extends List<E>, RandomAccess {
        void i();

        boolean j();

        d<E> k(int i10);
    }

    static {
        Charset.forName(com.google.android.exoplayer2.C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f55539b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC4858i.a(bArr, 0, 0, false).g(0);
        } catch (C4874z e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static AbstractC4871w c(Object obj, Object obj2) {
        AbstractC4871w.a aVarC = ((P) obj).c();
        P p8 = (P) obj2;
        if (!aVarC.f55533a.getClass().isInstance(p8)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        aVarC.h();
        AbstractC4871w.a.j(aVarC.f55534b, (AbstractC4871w) ((AbstractC4850a) p8));
        return aVarC.g();
    }
}
