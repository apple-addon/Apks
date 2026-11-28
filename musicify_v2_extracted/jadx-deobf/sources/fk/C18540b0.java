package fk;

import ai.C8535l;
import ai.EnumC8536m;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import dk.AbstractC18181i;
import dk.AbstractC18182j;
import dk.InterfaceC18177e;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p012Ac.C0114a;
import p064Ck.C0655C;
import p064Ck.C0656D;
import p212K.C2995b;
import p569bk.InterfaceC10091c;
import p902ui.C23539j;

/* JADX INFO: renamed from: fk.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18540b0 implements InterfaceC18177e, InterfaceC18559l {

    /* JADX INFO: renamed from: a */
    public final String f59847a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18513C<?> f59848b;

    /* JADX INFO: renamed from: c */
    public final int f59849c;

    /* JADX INFO: renamed from: d */
    public int f59850d = -1;

    /* JADX INFO: renamed from: e */
    public final String[] f59851e;

    /* JADX INFO: renamed from: f */
    public final List<Annotation>[] f59852f;

    /* JADX INFO: renamed from: g */
    public ArrayList f59853g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f59854h;

    /* JADX INFO: renamed from: i */
    public Object f59855i;

    /* JADX INFO: renamed from: j */
    public final Object f59856j;

    /* JADX INFO: renamed from: k */
    public final Object f59857k;

    /* JADX INFO: renamed from: l */
    public final Object f59858l;

    public C18540b0(String str, InterfaceC18513C<?> interfaceC18513C, int i10) {
        this.f59847a = str;
        this.f59848b = interfaceC18513C;
        this.f59849c = i10;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f59851e = strArr;
        int i12 = this.f59849c;
        this.f59852f = new List[i12];
        this.f59854h = new boolean[i12];
        this.f59855i = C10086y.f36820a;
        EnumC8536m enumC8536m = EnumC8536m.PUBLICATION;
        this.f59856j = C8535l.m11030a(enumC8536m, new C0655C(this, 7));
        this.f59857k = C8535l.m11030a(enumC8536m, new C0656D(this, 4));
        this.f59858l = C8535l.m11030a(enumC8536m, new C2995b(this, 3));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // fk.InterfaceC18559l
    /* JADX INFO: renamed from: a */
    public final Set<String> mo24203a() {
        return this.f59855i.keySet();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: c */
    public final int mo24196c(String name) {
        C19981l.m26525g(name, "name");
        Integer num = (Integer) this.f59855i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: d */
    public final int mo24197d() {
        return this.f59849c;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: e */
    public final String mo24198e(int i10) {
        return this.f59851e[i10];
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [ai.k, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18540b0) {
            InterfaceC18177e interfaceC18177e = (InterfaceC18177e) obj;
            if (this.f59847a.equals(interfaceC18177e.mo24201h()) && Arrays.equals((InterfaceC18177e[]) this.f59857k.getValue(), (InterfaceC18177e[]) ((C18540b0) obj).f59857k.getValue())) {
                int iMo24197d = interfaceC18177e.mo24197d();
                int i10 = this.f59849c;
                if (i10 == iMo24197d) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (C19981l.m26521c(mo24200g(i11).mo24201h(), interfaceC18177e.mo24200g(i11).mo24201h()) && C19981l.m26521c(mo24200g(i11).getKind(), interfaceC18177e.mo24200g(i11).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: f */
    public final List<Annotation> mo24199f(int i10) {
        List<Annotation> list = this.f59852f[i10];
        return list == null ? C10085x.f36819a : list;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: g */
    public InterfaceC18177e mo24200g(int i10) {
        return ((InterfaceC10091c[]) this.f59856j.getValue())[i10].getDescriptor();
    }

    @Override // dk.InterfaceC18177e
    public final List<Annotation> getAnnotations() {
        ArrayList arrayList = this.f59853g;
        return arrayList == null ? C10085x.f36819a : arrayList;
    }

    @Override // dk.InterfaceC18177e
    public AbstractC18181i getKind() {
        return AbstractC18182j.a.f58488a;
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: h */
    public final String mo24201h() {
        return this.f59847a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f59858l.getValue()).intValue();
    }

    @Override // dk.InterfaceC18177e
    /* JADX INFO: renamed from: i */
    public final boolean mo24202i(int i10) {
        return this.f59854h[i10];
    }

    /* JADX INFO: renamed from: j */
    public final void m24721j(String name, boolean z10) {
        C19981l.m26525g(name, "name");
        int i10 = this.f59850d + 1;
        this.f59850d = i10;
        String[] strArr = this.f59851e;
        strArr[i10] = name;
        this.f59854h[i10] = z10;
        this.f59852f[i10] = null;
        if (i10 == this.f59849c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                map.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f59855i = map;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m24722k(Annotation annotation) {
        C19981l.m26525g(annotation, "annotation");
        int i10 = this.f59850d;
        List<Annotation>[] listArr = this.f59852f;
        List<Annotation> arrayList = listArr[i10];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            listArr[this.f59850d] = arrayList;
        }
        arrayList.add(annotation);
    }

    /* JADX INFO: renamed from: l */
    public final void m24723l(Annotation a10) {
        C19981l.m26525g(a10, "a");
        if (this.f59853g == null) {
            this.f59853g = new ArrayList(1);
        }
        ArrayList arrayList = this.f59853g;
        C19981l.m26522d(arrayList);
        arrayList.add(a10);
    }

    public String toString() {
        return C10083v.m14454j0(C23539j.m29866n(0, this.f59849c), ", ", this.f59847a.concat("("), ")", new C0114a(this, 7), 24);
    }
}
