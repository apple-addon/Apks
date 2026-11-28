package p231Ki;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3359d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C3359d f11364a = new C3359d();

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        ParameterizedType it = (ParameterizedType) obj;
        List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
        C19981l.m26525g(it, "it");
        Type ownerType = it.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            return (ParameterizedType) ownerType;
        }
        return null;
    }
}
