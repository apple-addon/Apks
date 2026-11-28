package p994zb;

import android.util.Base64;
import com.apple.android.music.foothill.impl.C12381c;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import gi.AbstractC18781i;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p067D1.C0767v;
import p149Gj.C1711b;
import p152H1.C1865a;
import p326Pb.C4603e;
import p883tb.C23314g;

/* JADX INFO: renamed from: zb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25782j {
    /* JADX INFO: renamed from: a */
    public static final String m32199a(String signatureString) {
        C19981l.m26525g(signatureString, "signatureString");
        try {
            byte[] bytes = signatureString.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            C19981l.m26522d(bArrDigest);
            byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
            C19981l.m26524f(bArrCopyOf, "copyOf(...)");
            C12381c c12381c = C0767v.m1394e().m26796h().f65952a;
            BytePointer bytePointer = new BytePointer(ByteBuffer.wrap(bArrCopyOf));
            FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
            companion.getClass();
            C1865a.m3098n(companion.FairPlayJSSign(FootHillPublic.kFPJSKeyStorePlatformAndroid, bytePointer));
            return Base64.encodeToString(C4603e.m6905f(bytePointer, 16L), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m32200b(List list, String str, AbstractC18781i abstractC18781i, int i10) throws C23314g {
        return C4603e.m6901b(new C25781i(list, false, "com.apple.Fuse", str, null), abstractC18781i);
    }
}
