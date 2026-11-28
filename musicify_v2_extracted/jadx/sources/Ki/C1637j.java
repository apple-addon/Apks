package Ki;

import Ui.InterfaceC2501b;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ki.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1637j extends AbstractC1635h implements Ui.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f11247b;

    public C1637j(p087dj.f fVar, Object[] objArr) {
        super(fVar);
        this.f11247b = objArr;
    }

    @Override // Ui.e
    public final ArrayList b() {
        InterfaceC2501b uVar;
        Object[] objArr = this.f11247b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            kotlin.jvm.internal.l.d(obj);
            Class<?> cls = obj.getClass();
            List<p445vi.d<? extends Object>> list = C1633f.f11240a;
            if (Enum.class.isAssignableFrom(cls)) {
                uVar = new y(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                uVar = new C1636i(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                uVar = new C1637j(null, (Object[]) obj);
            } else {
                uVar = obj instanceof Class ? new u(null, (Class) obj) : new A(null, obj);
            }
            arrayList.add(uVar);
        }
        return arrayList;
    }
}
