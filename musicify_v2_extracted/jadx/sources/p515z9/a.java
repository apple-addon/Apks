package p515z9;

import java.time.Instant;
import java.util.Date;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final Date a(String str) {
        Date dateFrom = Date.from(Instant.parse(str));
        l.d(dateFrom);
        return dateFrom;
    }
}
