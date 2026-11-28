package p446w0;

import java.util.LinkedHashMap;
import java.util.Locale;
import p466x0.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 implements H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f78277a = new LinkedHashMap();

    @Override // p446w0.H0
    public final String a(Long l, Locale locale) {
        return O.a(l.longValue(), "yMMMM", locale, this.f78277a);
    }

    @Override // p446w0.H0
    public final String b(Long l, Locale locale, boolean z10) {
        if (l == null) {
            return null;
        }
        return O.a(l.longValue(), z10 ? "yMMMMEEEEd" : "yMMMd", locale, this.f78277a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof I0)) {
            return false;
        }
        ((I0) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return 436998964;
    }
}
