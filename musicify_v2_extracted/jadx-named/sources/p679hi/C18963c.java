package p679hi;

import com.google.android.gms.internal.measurement.C17167h0;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: hi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18963c<E extends Enum<E>> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final Class<E> f60814a;

    public C18963c(E[] entries) {
        C19981l.m26525g(entries, "entries");
        Class<E> cls = (Class<E>) entries.getClass().getComponentType();
        C19981l.m26522d(cls);
        this.f60814a = cls;
    }

    private final Object readResolve() {
        E[] enumConstants = this.f60814a.getEnumConstants();
        C19981l.m26524f(enumConstants, "getEnumConstants(...)");
        return C17167h0.m21477e(enumConstants);
    }
}
