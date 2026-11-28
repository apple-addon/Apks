package p503yi;

import Bi.d;
import Bi.e;
import Ei.EnumC1073f;
import Ei.InterfaceC1072e;
import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: renamed from: yi.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6949w implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6951y.a f85794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6951y f85795b;

    public C6949w(C6951y.a aVar, C6951y c6951y) {
        this.f85794a = aVar;
        this.f85795b = c6951y;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    @Override // p308oi.a
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
        Field declaredField;
        InterfaceC1072e interfaceC1072eB = this.f85794a.b();
        if (interfaceC1072eB.getKind() != EnumC1073f.OBJECT) {
            return null;
        }
        boolean Z10 = interfaceC1072eB.Z();
        C6951y c6951y = this.f85795b;
        if (Z10) {
            LinkedHashSet linkedHashSet = d.f1451a;
            if (e.i(interfaceC1072eB)) {
                declaredField = c6951y.f85799b.getDeclaredField("INSTANCE");
            } else {
                declaredField = c6951y.f85799b.getEnclosingClass().getDeclaredField(interfaceC1072eB.getName().e());
            }
        } else {
            declaredField = c6951y.f85799b.getDeclaredField("INSTANCE");
        }
        Object obj = declaredField.get(null);
        l.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
        return obj;
    }
}
