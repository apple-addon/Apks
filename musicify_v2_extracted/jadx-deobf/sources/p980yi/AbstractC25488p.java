package p980yi;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10077p;
import com.apple.android.music.library3.C13027p0;
import com.apple.android.music.library3.librarypin.C13017o;
import dj.C18164c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p040Bi.C0419j;
import p1001zi.InterfaceC25939h;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1132b;
import p122Fd.C1417d;
import p149Gj.C1725p;
import p375Ri.C5467j;
import p375Ri.C5469l;
import p375Ri.C5470m;
import p903uj.C23582i0;
import p937wi.C24710a;
import vi.EnumC23831t;
import vi.InterfaceC23814c;
import vi.InterfaceC23822k;
import vi.InterfaceC23827p;
import vi.InterfaceC23828q;

/* JADX INFO: renamed from: yi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC25488p<R> implements InterfaceC23814c<R>, InterfaceC25471g0 {

    /* JADX INFO: renamed from: a */
    public final C25477j0.a<List<Annotation>> f87678a = C25477j0.m31609a(null, new C5467j(this, 3));

    /* JADX INFO: renamed from: b */
    public final C25477j0.a<ArrayList<InterfaceC23822k>> f87679b = C25477j0.m31609a(null, new C13027p0(this, 2));

    /* JADX INFO: renamed from: c */
    public final C25477j0.a<C25467e0> f87680c = C25477j0.m31609a(null, new C5469l(this, 3));

    /* JADX INFO: renamed from: d */
    public final C25477j0.a<List<C25469f0>> f87681d = C25477j0.m31609a(null, new C5470m(this, 2));

    /* JADX INFO: renamed from: e */
    public final C25477j0.a<Object[]> f87682e = C25477j0.m31609a(null, new C25482m(this));

    /* JADX INFO: renamed from: f */
    public final Object f87683f = C8535l.m11030a(EnumC8536m.PUBLICATION, new C0419j(this, 2));

    /* JADX INFO: renamed from: yi.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g(((InterfaceC23822k) t9).getName(), ((InterfaceC23822k) t10).getName());
        }
    }

    /* JADX INFO: renamed from: m */
    public static Object m31619m(InterfaceC23827p interfaceC23827p) {
        Class clsM27451h = C20883a.m27451h(C1725p.m2947g(interfaceC23827p));
        if (clsM27451h.isArray()) {
            Object objNewInstance = Array.newInstance(clsM27451h.getComponentType(), 0);
            C19981l.m26524f(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new C25473h0("Cannot instantiate the default empty array of type " + clsM27451h.getSimpleName() + ", because it is not an array type");
    }

    @Override // vi.InterfaceC23814c
    public final R call(Object... args) throws C24710a {
        C19981l.m26525g(args, "args");
        try {
            return (R) mo31585n().call(args);
        } catch (IllegalAccessException e10) {
            throw new C24710a(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [ai.k, java.lang.Object] */
    @Override // vi.InterfaceC23814c
    public final R callBy(Map<InterfaceC23822k, ? extends Object> args) throws C24710a {
        boolean z10;
        Object objM31619m;
        C19981l.m26525g(args, "args");
        boolean z11 = false;
        if (m31621t()) {
            List<InterfaceC23822k> parameters = getParameters();
            ArrayList arrayList = new ArrayList(C10077p.m14397A(parameters, 10));
            for (InterfaceC23822k interfaceC23822k : parameters) {
                if (args.containsKey(interfaceC23822k)) {
                    objM31619m = args.get(interfaceC23822k);
                    if (objM31619m == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + interfaceC23822k + ')');
                    }
                } else if (interfaceC23822k.mo30177l()) {
                    objM31619m = null;
                } else {
                    if (!interfaceC23822k.mo30176d()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC23822k);
                    }
                    objM31619m = m31619m(interfaceC23822k.getType());
                }
                arrayList.add(objM31619m);
            }
            InterfaceC25939h<?> interfaceC25939hMo31587p = mo31587p();
            if (interfaceC25939hMo31587p != null) {
                try {
                    return (R) interfaceC25939hMo31587p.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e10) {
                    throw new C24710a(e10);
                }
            }
            throw new C25473h0("This callable does not support a default call: " + mo31588r());
        }
        List<InterfaceC23822k> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return (R) mo31585n().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e11) {
                throw new C24710a(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) this.f87682e.invoke().clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f87683f.getValue()).booleanValue();
        int i10 = 0;
        for (InterfaceC23822k interfaceC23822k2 : parameters2) {
            int iM31620s = zBooleanValue ? m31620s(interfaceC23822k2) : 1;
            if (args.containsKey(interfaceC23822k2)) {
                objArr[interfaceC23822k2.getIndex()] = args.get(interfaceC23822k2);
            } else if (interfaceC23822k2.mo30177l()) {
                if (zBooleanValue) {
                    int i11 = i10 + iM31620s;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArr[i13];
                        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                    z10 = true;
                } else {
                    z10 = true;
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArr[i14];
                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArr[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z11 = z10;
            } else if (!interfaceC23822k2.mo30176d()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC23822k2);
            }
            if (interfaceC23822k2.getKind() == InterfaceC23822k.a.VALUE) {
                i10 += iM31620s;
            }
        }
        if (!z11) {
            try {
                InterfaceC25939h<?> interfaceC25939hMo31585n = mo31585n();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                return (R) interfaceC25939hMo31585n.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new C24710a(e12);
            }
        }
        InterfaceC25939h<?> interfaceC25939hMo31587p2 = mo31587p();
        if (interfaceC25939hMo31587p2 != null) {
            try {
                return (R) interfaceC25939hMo31587p2.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new C24710a(e13);
            }
        }
        throw new C25473h0("This callable does not support a default call: " + mo31588r());
    }

    @Override // vi.InterfaceC23813b
    public final List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.f87678a.invoke();
        C19981l.m26524f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // vi.InterfaceC23814c
    public final List<InterfaceC23822k> getParameters() {
        ArrayList<InterfaceC23822k> arrayListInvoke = this.f87679b.invoke();
        C19981l.m26524f(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // vi.InterfaceC23814c
    public final InterfaceC23827p getReturnType() {
        C25467e0 c25467e0Invoke = this.f87680c.invoke();
        C19981l.m26524f(c25467e0Invoke, "invoke(...)");
        return c25467e0Invoke;
    }

    @Override // vi.InterfaceC23814c
    public final List<InterfaceC23828q> getTypeParameters() {
        List<C25469f0> listInvoke = this.f87681d.invoke();
        C19981l.m26524f(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // vi.InterfaceC23814c
    public final EnumC23831t getVisibility() {
        AbstractC1164r visibility = mo31588r().getVisibility();
        C19981l.m26524f(visibility, "getVisibility(...)");
        C18164c c18164c = C25489p0.f87684a;
        if (visibility.equals(C1162q.f3464e)) {
            return EnumC23831t.PUBLIC;
        }
        if (visibility.equals(C1162q.f3462c)) {
            return EnumC23831t.PROTECTED;
        }
        if (visibility.equals(C1162q.f3463d)) {
            return EnumC23831t.INTERNAL;
        }
        if (visibility.equals(C1162q.f3460a) || visibility.equals(C1162q.f3461b)) {
            return EnumC23831t.PRIVATE;
        }
        return null;
    }

    @Override // vi.InterfaceC23814c
    public final boolean isAbstract() {
        return mo31588r().mo1231p() == EnumC1106B.ABSTRACT;
    }

    @Override // vi.InterfaceC23814c
    public final boolean isFinal() {
        return mo31588r().mo1231p() == EnumC1106B.FINAL;
    }

    @Override // vi.InterfaceC23814c
    public final boolean isOpen() {
        return mo31588r().mo1231p() == EnumC1106B.OPEN;
    }

    /* JADX INFO: renamed from: n */
    public abstract InterfaceC25939h<?> mo31585n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC25437E mo31586o();

    /* JADX INFO: renamed from: p */
    public abstract InterfaceC25939h<?> mo31587p();

    /* JADX INFO: renamed from: r */
    public abstract InterfaceC1132b mo31588r();

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    public final int m31620s(InterfaceC23822k interfaceC23822k) {
        if (!((Boolean) this.f87683f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!C25489p0.m31629h(interfaceC23822k.getType())) {
            return 1;
        }
        ArrayList arrayListM2444i = C1417d.m2444i(C23582i0.m29927a(interfaceC23822k.getType().f87629a));
        C19981l.m26522d(arrayListM2444i);
        return arrayListM2444i.size();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m31621t() {
        return C19981l.m26521c(getName(), "<init>") && mo31586o().mo26511g().isAnnotation();
    }

    /* JADX INFO: renamed from: u */
    public abstract boolean mo31589u();
}
