package p231Ki;

import bi.C10075n;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3360e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C3360e f11365a = new C3360e();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
        C19981l.m26525g(it, "it");
        Type[] actualTypeArguments = it.getActualTypeArguments();
        C19981l.m26524f(actualTypeArguments, "getActualTypeArguments(...)");
        return C10075n.m14352L(actualTypeArguments);
    }
}
