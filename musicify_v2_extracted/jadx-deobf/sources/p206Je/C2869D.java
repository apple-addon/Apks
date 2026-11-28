package p206Je;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: renamed from: Je.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2869D {

    /* JADX INFO: renamed from: a */
    public final MessageDigest f9437a;

    /* JADX INFO: renamed from: b */
    public final int f9438b;

    /* JADX INFO: renamed from: c */
    public boolean f9439c;

    public C2869D(MessageDigest messageDigest, int i10) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.f9437a = messageDigest;
        this.f9438b = i10;
    }
}
