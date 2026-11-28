package p216K3;

import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import java.nio.ByteBuffer;
import p457W.C7296K;

/* JADX INFO: renamed from: K3.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3170S {

    /* JADX INFO: renamed from: d */
    public static final byte[] f10403d = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, IMescalProvider.accountCreate, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: e */
    public static final byte[] f10404e = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a */
    public ByteBuffer f10405a;

    /* JADX INFO: renamed from: b */
    public int f10406b;

    /* JADX INFO: renamed from: c */
    public int f10407c;

    /* JADX INFO: renamed from: a */
    public static void m5009a(int i10, long j10, ByteBuffer byteBuffer, int i11, boolean z10) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z10 ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j10);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i10);
        byteBuffer.putInt(0);
        byteBuffer.put(C7296K.m9760c(i11));
    }
}
