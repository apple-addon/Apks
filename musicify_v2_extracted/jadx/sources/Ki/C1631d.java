package Ki;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: renamed from: Ki.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1631d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1631d f11238a = new C1631d();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<p445vi.d<? extends Object>> list = C1633f.f11240a;
        kotlin.jvm.internal.l.g(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }
}
