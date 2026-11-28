package p865s3;

import androidx.lifecycle.AbstractC9159b0;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: s3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23017c {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f76905a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> void m29349a(InterfaceC23815d<T> clazz, InterfaceC21233l<? super AbstractC23015a, ? extends T> interfaceC21233l) {
        C19981l.m26525g(clazz, "clazz");
        LinkedHashMap linkedHashMap = this.f76905a;
        if (!linkedHashMap.containsKey(clazz)) {
            linkedHashMap.put(clazz, new C23019e(clazz, interfaceC21233l));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + clazz.mo26514h() + '.').toString());
    }

    /* JADX INFO: renamed from: b */
    public final C23016b m29350b() {
        Collection initializers = this.f76905a.values();
        C19981l.m26525g(initializers, "initializers");
        C23019e[] c23019eArr = (C23019e[]) initializers.toArray(new C23019e[0]);
        return new C23016b((C23019e[]) Arrays.copyOf(c23019eArr, c23019eArr.length));
    }
}
