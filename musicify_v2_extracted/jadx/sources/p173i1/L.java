package p173i1;

import O0.i;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/L;", "Lo1/Y;", "Li1/T;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class L extends Y<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f59440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f59441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f59442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointerInputEventHandler f59443d;

    public L(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i10) {
        obj = (i10 & 1) != 0 ? null : obj;
        obj2 = (i10 & 2) != 0 ? null : obj2;
        objArr = (i10 & 4) != 0 ? null : objArr;
        this.f59440a = obj;
        this.f59441b = obj2;
        this.f59442c = objArr;
        this.f59443d = pointerInputEventHandler;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new T(this.f59440a, this.f59441b, this.f59442c, this.f59443d);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        T t9 = (T) cVar;
        Object obj = t9.f59456L;
        Object obj2 = this.f59440a;
        boolean z10 = !l.c(obj, obj2);
        t9.f59456L = obj2;
        Object obj3 = t9.f59457M;
        Object obj4 = this.f59441b;
        if (!l.c(obj3, obj4)) {
            z10 = true;
        }
        t9.f59457M = obj4;
        Object[] objArr = t9.f59458Q;
        Object[] objArr2 = this.f59442c;
        if (objArr != null && objArr2 == null) {
            z10 = true;
        }
        if (objArr == null && objArr2 != null) {
            z10 = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z10 = true;
        }
        t9.f59458Q = objArr2;
        Class<?> cls = t9.f59459T.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f59443d;
        if (cls == pointerInputEventHandler.getClass() ? z10 : true) {
            t9.M0();
        }
        t9.f59459T = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        if (!l.c(this.f59440a, l.f59440a) || !l.c(this.f59441b, l.f59441b)) {
            return false;
        }
        Object[] objArr = this.f59442c;
        if (objArr != null) {
            Object[] objArr2 = l.f59442c;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (l.f59442c != null) {
            return false;
        }
        return this.f59443d == l.f59443d;
    }

    public final int hashCode() {
        Object obj = this.f59440a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f59441b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f59442c;
        return this.f59443d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
