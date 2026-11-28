package p200j8;

import android.content.Context;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/* JADX INFO: renamed from: j8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5100i {
    public static final String a(Context context, Date date, ZoneId zoneId, LocalDateTime localDateTime, J.a aVar, boolean z10) {
        String strS = J.s(context, date, aVar, zoneId);
        String strO = C4153i.o(context, localDateTime, z10);
        StringBuilder sb2 = new StringBuilder();
        if (strS.length() > 0) {
            sb2.append(strS);
        }
        if (strO.length() > 0) {
            sb2.append(" • ".concat(strO));
        }
        return sb2.toString();
    }
}
