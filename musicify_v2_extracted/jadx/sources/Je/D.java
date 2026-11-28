package Je;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f9325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9327c;

    public D(MessageDigest messageDigest, int i10) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.f9325a = messageDigest;
        this.f9326b = i10;
    }
}
