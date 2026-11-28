package p822q0;

import bi.C10083v;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q0.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21799g0<T> implements InterfaceC21747J<T> {

    /* JADX INFO: renamed from: a */
    public final Object f70874a;

    public C21799g0(Map<T, Float> map) {
        this.f70874a = map;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    @Override // p822q0.InterfaceC21747J
    /* JADX INFO: renamed from: a */
    public final T mo28464a(float f10, boolean z10) {
        T next;
        Iterator<T> it = this.f70874a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((Number) ((Map.Entry) next).getValue()).floatValue();
                float f11 = z10 ? fFloatValue - f10 : f10 - fFloatValue;
                if (f11 < 0.0f) {
                    f11 = Float.POSITIVE_INFINITY;
                }
                do {
                    T next2 = it.next();
                    float fFloatValue2 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    float f12 = z10 ? fFloatValue2 - f10 : f10 - fFloatValue2;
                    if (f12 < 0.0f) {
                        f12 = Float.POSITIVE_INFINITY;
                    }
                    if (Float.compare(f11, f12) > 0) {
                        next = next2;
                        f11 = f12;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (T) entry.getKey();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.Map] */
    @Override // p822q0.InterfaceC21747J
    /* JADX INFO: renamed from: b */
    public final T mo28465b(float f10) {
        T next;
        Iterator<T> it = this.f70874a.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(f10 - ((Number) ((Map.Entry) next).getValue()).floatValue());
                do {
                    T next2 = it.next();
                    float fAbs2 = Math.abs(f10 - ((Number) ((Map.Entry) next2).getValue()).floatValue());
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (T) entry.getKey();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p822q0.InterfaceC21747J
    /* JADX INFO: renamed from: c */
    public final float mo28466c(T t9) {
        Float f10 = (Float) this.f70874a.get(t9);
        if (f10 != null) {
            return f10.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p822q0.InterfaceC21747J
    /* JADX INFO: renamed from: d */
    public final float mo28467d() {
        Float fM14460p0 = C10083v.m14460p0(this.f70874a.values());
        if (fM14460p0 != null) {
            return fM14460p0.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p822q0.InterfaceC21747J
    /* JADX INFO: renamed from: e */
    public final float mo28468e() {
        Float fM14459o0 = C10083v.m14459o0(this.f70874a.values());
        if (fM14459o0 != null) {
            return fM14459o0.floatValue();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21799g0)) {
            return false;
        }
        return C19981l.m26521c(this.f70874a, ((C21799g0) obj).f70874a);
    }

    public final int hashCode() {
        return this.f70874a.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f70874a + ')';
    }
}
