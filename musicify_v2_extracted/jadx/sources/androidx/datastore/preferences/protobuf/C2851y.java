package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2851y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f30768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f30769b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<E> extends List<E>, RandomAccess {
        void i();

        boolean j();

        c<E> k(int i10);
    }

    static {
        Charset.forName(com.google.android.exoplayer2.C.ASCII_NAME);
        f30768a = Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME);
        Charset.forName(com.google.android.exoplayer2.C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f30769b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC2836i.a(bArr, 0, 0, false).e(0);
        } catch (C2852z e10) {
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
}
