package p327ph;

import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d implements p307oh.a {
    @Override // p327ph.d, java.util.Map
    /* JADX INFO: renamed from: a */
    public final Object put(Object obj, String str) {
        return ((obj instanceof Date) && ("exp".equals(str) || "iat".equals(str) || "nbf".equals(str))) ? b(str, (Date) obj) : super.put(obj, str);
    }
}
