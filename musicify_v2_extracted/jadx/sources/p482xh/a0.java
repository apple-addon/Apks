package p482xh;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0<T> implements Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f83994a;

    public a0(Map<T, Float> anchors) {
        l.g(anchors, "anchors");
        this.f83994a = anchors;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    @Override // p482xh.Y
    public final T a(float f10, boolean z10) {
        T next;
        Iterator<T> it = this.f83994a.entrySet().iterator();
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
    @Override // p482xh.Y
    public final T b(float f10) {
        T next;
        Iterator<T> it = this.f83994a.entrySet().iterator();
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
    @Override // p482xh.Y
    public final float c(T t9) {
        Float f10 = (Float) this.f83994a.get(t9);
        if (f10 != null) {
            return f10.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p482xh.Y
    public final float d() {
        Float fP0 = v.p0(this.f83994a.values());
        if (fP0 != null) {
            return fP0.floatValue();
        }
        return Float.NaN;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p482xh.Y
    public final float e() {
        Float fO0 = v.o0(this.f83994a.values());
        if (fO0 != null) {
            return fO0.floatValue();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        return l.c(this.f83994a, ((a0) obj).f83994a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p482xh.Y
    public final boolean f(T t9) {
        return this.f83994a.containsKey(t9);
    }

    public final int hashCode() {
        return this.f83994a.hashCode() * 31;
    }

    public final String toString() {
        return "MapDraggableAnchors(" + this.f83994a + ')';
    }
}
