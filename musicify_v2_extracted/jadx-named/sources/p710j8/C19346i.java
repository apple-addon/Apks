package p710j8;

import android.content.Context;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15564i;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/* JADX INFO: renamed from: j8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19346i {
    /* JADX INFO: renamed from: a */
    public static final String m25660a(Context context, Date date, ZoneId zoneId, LocalDateTime localDateTime, C15501J.a aVar, boolean z10) {
        String strM19355s = C15501J.m19355s(context, date, aVar, zoneId);
        String strM19432o = C15564i.m19432o(context, localDateTime, z10);
        StringBuilder sb2 = new StringBuilder();
        if (strM19355s.length() > 0) {
            sb2.append(strM19355s);
        }
        if (strM19432o.length() > 0) {
            sb2.append(" • ".concat(strM19432o));
        }
        return sb2.toString();
    }
}
