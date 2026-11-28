package G1;

import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f4536a;

    public b(Locale locale) {
        this.f4536a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return l.c(this.f4536a.toLanguageTag(), ((b) obj).f4536a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f4536a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f4536a.toLanguageTag();
    }
}
