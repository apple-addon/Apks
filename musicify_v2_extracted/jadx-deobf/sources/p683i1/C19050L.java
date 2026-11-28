package p683i1;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: i1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Li1/L;", "Lo1/Y;", "Li1/T;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C19050L extends AbstractC20986Y<C19057T> {

    /* JADX INFO: renamed from: a */
    public final Object f61002a;

    /* JADX INFO: renamed from: b */
    public final Object f61003b;

    /* JADX INFO: renamed from: c */
    public final Object[] f61004c;

    /* JADX INFO: renamed from: d */
    public final PointerInputEventHandler f61005d;

    public C19050L(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i10) {
        obj = (i10 & 1) != 0 ? null : obj;
        obj2 = (i10 & 2) != 0 ? null : obj2;
        objArr = (i10 & 4) != 0 ? null : objArr;
        this.f61002a = obj;
        this.f61003b = obj2;
        this.f61004c = objArr;
        this.f61005d = pointerInputEventHandler;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C19057T(this.f61002a, this.f61003b, this.f61004c, this.f61005d);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C19057T c19057t = (C19057T) cVar;
        Object obj = c19057t.f61018L;
        Object obj2 = this.f61002a;
        boolean z10 = !C19981l.m26521c(obj, obj2);
        c19057t.f61018L = obj2;
        Object obj3 = c19057t.f61019M;
        Object obj4 = this.f61003b;
        if (!C19981l.m26521c(obj3, obj4)) {
            z10 = true;
        }
        c19057t.f61019M = obj4;
        Object[] objArr = c19057t.f61020Q;
        Object[] objArr2 = this.f61004c;
        if (objArr != null && objArr2 == null) {
            z10 = true;
        }
        if (objArr == null && objArr2 != null) {
            z10 = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z10 = true;
        }
        c19057t.f61020Q = objArr2;
        Class<?> cls = c19057t.f61021T.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f61005d;
        if (cls == pointerInputEventHandler.getClass() ? z10 : true) {
            c19057t.mo25266M0();
        }
        c19057t.f61021T = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19050L)) {
            return false;
        }
        C19050L c19050l = (C19050L) obj;
        if (!C19981l.m26521c(this.f61002a, c19050l.f61002a) || !C19981l.m26521c(this.f61003b, c19050l.f61003b)) {
            return false;
        }
        Object[] objArr = this.f61004c;
        if (objArr != null) {
            Object[] objArr2 = c19050l.f61004c;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (c19050l.f61004c != null) {
            return false;
        }
        return this.f61005d == c19050l.f61005d;
    }

    public final int hashCode() {
        Object obj = this.f61002a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f61003b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f61004c;
        return this.f61005d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
