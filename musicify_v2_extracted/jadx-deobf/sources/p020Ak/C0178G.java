package p020Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p721jk.AbstractC19574C;
import p721jk.AbstractC19577F;
import p721jk.C19600u;
import p721jk.InterfaceC19584e;

/* JADX INFO: renamed from: Ak.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0178G {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<Method, Object> f603a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public final InterfaceC19584e.a f604b;

    /* JADX INFO: renamed from: c */
    public final C19600u f605c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC0190h.a> f606d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC0187e.a> f607e;

    /* JADX INFO: renamed from: f */
    public final Executor f608f;

    public C0178G(InterfaceC19584e.a aVar, C19600u c19600u, List list, List list2, Executor executor) {
        this.f604b = aVar;
        this.f605c = c19600u;
        this.f606d = list;
        this.f607e = list2;
        this.f608f = executor;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0187e<?, ?> m351a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<InterfaceC0187e.a> list = this.f607e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0187e<?, ?> interfaceC0187eMo382a = list.get(i10).mo382a(type, annotationArr);
            if (interfaceC0187eMo382a != null) {
                return interfaceC0187eMo382a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public final <T> InterfaceC0190h<T, AbstractC19574C> m352b(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List<InterfaceC0190h.a> list = this.f606d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0190h<T, AbstractC19574C> interfaceC0190hMo372a = list.get(i10).mo372a(type);
            if (interfaceC0190hMo372a != null) {
                return interfaceC0190hMo372a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public final <T> InterfaceC0190h<AbstractC19577F, T> m353c(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<InterfaceC0190h.a> list = this.f606d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0190h<AbstractC19577F, T> interfaceC0190h = (InterfaceC0190h<AbstractC19577F, T>) list.get(i10).mo373b(type, annotationArr, this);
            if (interfaceC0190h != null) {
                return interfaceC0190h;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(list.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public final void m354d(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List<InterfaceC0190h.a> list = this.f606d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).getClass();
        }
    }
}
