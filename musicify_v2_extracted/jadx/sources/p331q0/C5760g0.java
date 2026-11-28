package p331q0;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: renamed from: q0.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5760g0<T> implements J<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f69175a;

    public C5760g0(Map<T, Float> map) {
        this.f69175a = map;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    @Override // p331q0.J
    public final T a(float f10, boolean z10) {
        T next;
        Iterator<T> it = this.f69175a.entrySet().iterator();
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
    @Override // p331q0.J
    public final T b(float f10) {
        T next;
        Iterator<T> it = this.f69175a.entrySet().iterator();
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
    @Override // p331q0.J
    public final float c(T t9) {
        Float f10 = (Float) this.f69175a.get(t9);
        if (f10 != null) {
            return f10.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p331q0.J
    public final float d() {
        Float fP0 = v.p0(this.f69175a.values());
        if (fP0 != null) {
            return fP0.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p331q0.J
    public final float e() {
        Float fO0 = v.o0(this.f69175a.values());
        if (fO0 != null) {
            return fO0.floatValue();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5760g0)) {
            return false;
        }
        return l.c(this.f69175a, ((C5760g0) obj).f69175a);
    }

    public final int hashCode() {
        return this.f69175a.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f69175a + ')';
    }
}
