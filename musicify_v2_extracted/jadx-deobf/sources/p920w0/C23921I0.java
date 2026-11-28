package p920w0;

import java.util.LinkedHashMap;
import java.util.Locale;
import p941x0.C24788O;

/* JADX INFO: renamed from: w0.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23921I0 implements InterfaceC23914H0 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f80054a = new LinkedHashMap();

    @Override // p920w0.InterfaceC23914H0
    /* JADX INFO: renamed from: a */
    public final String mo30284a(Long l, Locale locale) {
        return C24788O.m30875a(l.longValue(), "yMMMM", locale, this.f80054a);
    }

    @Override // p920w0.InterfaceC23914H0
    /* JADX INFO: renamed from: b */
    public final String mo30285b(Long l, Locale locale, boolean z10) {
        if (l == null) {
            return null;
        }
        return C24788O.m30875a(l.longValue(), z10 ? "yMMMMEEEEd" : "yMMMd", locale, this.f80054a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C23921I0)) {
            return false;
        }
        ((C23921I0) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return 436998964;
    }
}
