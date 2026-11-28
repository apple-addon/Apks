package Ak;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import jk.InterfaceC5166e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<Method, Object> f626a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC5166e.a f627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jk.u f628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<InterfaceC0954h.a> f629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<InterfaceC0951e.a> f630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f631f;

    public G(InterfaceC5166e.a aVar, jk.u uVar, List list, List list2, Executor executor) {
        this.f627b = aVar;
        this.f628c = uVar;
        this.f629d = list;
        this.f630e = list2;
        this.f631f = executor;
    }

    public final InterfaceC0951e<?, ?> a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<InterfaceC0951e.a> list = this.f630e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0951e<?, ?> interfaceC0951eA = list.get(i10).a(type, annotationArr);
            if (interfaceC0951eA != null) {
                return interfaceC0951eA;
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

    public final <T> InterfaceC0954h<T, jk.C> b(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List<InterfaceC0954h.a> list = this.f629d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0954h<T, jk.C> interfaceC0954hA = list.get(i10).a(type);
            if (interfaceC0954hA != null) {
                return interfaceC0954hA;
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

    public final <T> InterfaceC0954h<jk.F, T> c(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List<InterfaceC0954h.a> list = this.f629d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i10 = iIndexOf; i10 < size; i10++) {
            InterfaceC0954h<jk.F, T> interfaceC0954h = (InterfaceC0954h<jk.F, T>) list.get(i10).b(type, annotationArr, this);
            if (interfaceC0954h != null) {
                return interfaceC0954h;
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

    public final void d(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List<InterfaceC0954h.a> list = this.f629d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            list.get(i10).getClass();
        }
    }
}
