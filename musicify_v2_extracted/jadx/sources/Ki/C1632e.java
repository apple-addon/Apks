package Ki;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: renamed from: Ki.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1632e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1632e f11239a = new C1632e();

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<p445vi.d<? extends Object>> list = C1633f.f11240a;
        kotlin.jvm.internal.l.g(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
        return p042bi.n.L(actualTypeArguments);
    }
}
