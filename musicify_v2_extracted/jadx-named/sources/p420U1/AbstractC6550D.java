package p420U1;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: U1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6550D {

    /* JADX INFO: renamed from: a */
    public final Object f22034a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f22035b = new LinkedHashMap();

    public AbstractC6550D(Object obj) {
        this.f22034a = obj;
    }

    /* JADX INFO: renamed from: a */
    public Object mo8840a() {
        return this.f22034a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC6550D) && C19981l.m26521c(mo8840a(), ((AbstractC6550D) obj).mo8840a());
    }

    public final int hashCode() {
        return mo8840a().hashCode();
    }
}
