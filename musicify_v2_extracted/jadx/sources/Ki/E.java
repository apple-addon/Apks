package Ki;

import Ui.InterfaceC2500a;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends G implements Ui.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f11216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p042bi.x f11217b = p042bi.x.f36258a;

    public E(Class<?> cls) {
        this.f11216a = cls;
    }

    @Override // Ki.G
    public final Type H() {
        return this.f11216a;
    }

    @Override // Ui.d
    public final Collection<InterfaceC2500a> getAnnotations() {
        return this.f11217b;
    }

    @Override // Ui.u
    public final Bi.p getType() {
        Class cls = Void.TYPE;
        Class<?> cls2 = this.f11216a;
        if (kotlin.jvm.internal.l.c(cls2, cls)) {
            return null;
        }
        return p249lj.c.g(cls2.getName()).p();
    }
}
