package p169hi;

import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<E extends Enum<E>> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<E> f59253a;

    public c(E[] entries) {
        l.g(entries, "entries");
        Class<E> cls = (Class<E>) entries.getClass().getComponentType();
        l.d(cls);
        this.f59253a = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.f59253a.getEnumConstants();
        l.f(enumConstants, "getEnumConstants(...)");
        return C4609h0.e(enumConstants);
    }
}
