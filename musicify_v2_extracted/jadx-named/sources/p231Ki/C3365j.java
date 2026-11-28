package p231Ki;

import dj.C18167f;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p435Ui.InterfaceC6841b;
import p435Ui.InterfaceC6844e;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ki.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3365j extends AbstractC3363h implements InterfaceC6844e {

    /* JADX INFO: renamed from: b */
    public final Object[] f11373b;

    public C3365j(C18167f c18167f, Object[] objArr) {
        super(c18167f);
        this.f11373b = objArr;
    }

    @Override // p435Ui.InterfaceC6844e
    /* JADX INFO: renamed from: b */
    public final ArrayList mo5241b() {
        InterfaceC6841b c3376u;
        Object[] objArr = this.f11373b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            C19981l.m26522d(obj);
            Class<?> cls = obj.getClass();
            List<InterfaceC23815d<? extends Object>> list = C3361f.f11366a;
            if (Enum.class.isAssignableFrom(cls)) {
                c3376u = new C3380y(null, (Enum) obj);
            } else if (obj instanceof Annotation) {
                c3376u = new C3364i(null, (Annotation) obj);
            } else if (obj instanceof Object[]) {
                c3376u = new C3365j(null, (Object[]) obj);
            } else {
                c3376u = obj instanceof Class ? new C3376u(null, (Class) obj) : new C3346A(null, obj);
            }
            arrayList.add(c3376u);
        }
        return arrayList;
    }
}
