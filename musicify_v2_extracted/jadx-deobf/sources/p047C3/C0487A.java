package p047C3;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import p118F9.C1357c;

/* JADX INFO: renamed from: C3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0487A {
    /* JADX INFO: renamed from: a */
    public static void m835a(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m836b(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer(C1357c.m2282a(i10, "csd-"), ByteBuffer.wrap(list.get(i10)));
        }
    }
}
