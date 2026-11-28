package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9123z {

    /* JADX INFO: renamed from: a */
    public static final Charset f31854a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f31855b;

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
        /* JADX INFO: renamed from: a */
        boolean m12766a();
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d extends e<Integer> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.z$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: i */
        void mo12473i();

        /* JADX INFO: renamed from: j */
        boolean mo12474j();

        /* JADX INFO: renamed from: k */
        e<E> mo12394k(int i10);
    }

    static {
        Charset.forName(C16311C.ASCII_NAME);
        f31854a = Charset.forName(C16311C.UTF8_NAME);
        Charset.forName(C16311C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f31855b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC9096j.a(bArr, 0, 0, false).mo12542g(0);
        } catch (C9053A e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12764a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12765b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
