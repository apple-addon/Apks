package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8959y {

    /* JADX INFO: renamed from: a */
    public static final Charset f31224a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f31225b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean m12084a();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: i */
        void mo11806i();

        /* JADX INFO: renamed from: j */
        boolean mo11807j();

        /* JADX INFO: renamed from: k */
        c<E> mo11733k(int i10);
    }

    static {
        Charset.forName(C16311C.ASCII_NAME);
        f31224a = Charset.forName(C16311C.UTF8_NAME);
        Charset.forName(C16311C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f31225b = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new AbstractC8932i.a(bArr, 0, 0, false).mo11860e(0);
        } catch (C8960z e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m12082a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12083b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
