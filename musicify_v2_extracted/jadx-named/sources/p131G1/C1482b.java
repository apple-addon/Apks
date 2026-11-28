package p131G1;

import java.util.Locale;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: G1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1482b {

    /* JADX INFO: renamed from: a */
    public final Locale f4556a;

    public C1482b(Locale locale) {
        this.f4556a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1482b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return C19981l.m26521c(this.f4556a.toLanguageTag(), ((C1482b) obj).f4556a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f4556a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f4556a.toLanguageTag();
    }
}
