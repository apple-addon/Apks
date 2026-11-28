package p516zb;

import D1.v;
import Gj.C1150b;
import H1.a;
import Pb.e;
import android.util.Base64;
import com.apple.android.music.foothill.impl.c;
import com.apple.android.music.foothill.javanative.FootHillPublic;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.BytePointer;
import p150gi.i;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final String a(String signatureString) {
        l.g(signatureString, "signatureString");
        try {
            byte[] bytes = signatureString.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bytes, 0, bytes.length);
            byte[] bArrDigest = messageDigest.digest();
            l.d(bArrDigest);
            byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
            l.f(bArrCopyOf, "copyOf(...)");
            c cVar = v.e().h().f64310a;
            BytePointer bytePointer = new BytePointer(ByteBuffer.wrap(bArrCopyOf));
            FootHillPublic.Companion companion = FootHillPublic.INSTANCE;
            companion.getClass();
            a.n(companion.FairPlayJSSign(FootHillPublic.kFPJSKeyStorePlatformAndroid, bytePointer));
            return Base64.encodeToString(e.f(bytePointer, 16L), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object b(List list, String str, i iVar, int i10) throws g {
        return e.b(new i(list, false, "com.apple.Fuse", str, null), iVar);
    }
}
