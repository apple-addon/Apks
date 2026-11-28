package p993z9;

import java.time.Instant;
import java.util.Date;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25763a {
    /* JADX INFO: renamed from: a */
    public static final Date m32186a(String str) {
        Date dateFrom = Date.from(Instant.parse(str));
        C19981l.m26522d(dateFrom);
        return dateFrom;
    }
}
