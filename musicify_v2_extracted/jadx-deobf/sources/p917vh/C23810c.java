package p917vh;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: vh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23810c {

    /* JADX INFO: renamed from: a */
    public static final Charset f79649a = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public static boolean m30175a(String str) {
        if (str != null && str.length() > 0) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (!Character.isWhitespace(str.charAt(i10))) {
                    return true;
                }
            }
        }
        return false;
    }
}
