package p980yi;

import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0413d;
import p040Bi.C0414e;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1138e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25497w implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25499y.a f87697a;

    /* JADX INFO: renamed from: b */
    public final C25499y f87698b;

    public C25497w(C25499y.a aVar, C25499y c25499y) {
        this.f87697a = aVar;
        this.f87698b = c25499y;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws IllegalAccessException, NoSuchFieldException {
        Field declaredField;
        InterfaceC1138e interfaceC1138eM31638b = this.f87697a.m31638b();
        if (interfaceC1138eM31638b.getKind() != EnumC1140f.OBJECT) {
            return null;
        }
        boolean zMo1221Z = interfaceC1138eM31638b.mo1221Z();
        C25499y c25499y = this.f87698b;
        if (zMo1221Z) {
            LinkedHashSet linkedHashSet = C0413d.f1439a;
            if (C0414e.m740i(interfaceC1138eM31638b)) {
                declaredField = c25499y.f87702b.getDeclaredField("INSTANCE");
            } else {
                declaredField = c25499y.f87702b.getEnclosingClass().getDeclaredField(interfaceC1138eM31638b.getName().m24185e());
            }
        } else {
            declaredField = c25499y.f87702b.getDeclaredField("INSTANCE");
        }
        Object obj = declaredField.get(null);
        C19981l.m26523e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
        return obj;
    }
}
