package androidx.glance.appwidget.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2902z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f31389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f31390b;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T extends a> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a();
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d extends e<Integer> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e<E> extends List<E>, RandomAccess {
        void i();

        boolean j();

        e<E> k(int i10);
    }

    static {
        Charset.forName(com.google.android.exoplayer2.C.ASCII_NAME);
        f31389a = Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME);
        Charset.forName(com.google.android.exoplayer2.C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f31390b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC2887j.a(bArr, 0, 0, false).g(0);
        } catch (A e10) {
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
