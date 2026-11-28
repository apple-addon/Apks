package hk;

import J3.C1344j;
import Re.C1906e;
import java.nio.charset.CharacterCodingException;
import java.util.Iterator;

/* JADX INFO: renamed from: hk.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5042y<T> implements Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk.r f59376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f59377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044bk.c f59378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59380e;

    public C5042y(gk.r json, T t9, p044bk.c deserializer) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        this.f59376a = json;
        this.f59377b = t9;
        this.f59378c = deserializer;
        this.f59379d = true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f59380e) {
            return false;
        }
        T t9 = this.f59377b;
        if (t9.w() == 9) {
            this.f59380e = true;
            t9.g((byte) 9);
            if (t9.w() == 10) {
                return false;
            }
            if (t9.w() != 8) {
                t9.p();
                return false;
            }
            AbstractC5019a.r(t9, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (t9.w() != 10 || this.f59380e) {
            return true;
        }
        String strE = C1906e.e((byte) 9);
        int i10 = t9.f59330a;
        int i11 = i10 - 1;
        C5024f c5024f = t9.f59305h;
        AbstractC5019a.r(t9, C1344j.e("Expected ", strE, ", but had '", (i10 == c5024f.f59349b || i11 < 0) ? "EOF" : String.valueOf(c5024f.f59348a[i11]), "' instead"), i11, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final T next() throws CharacterCodingException {
        boolean z10 = this.f59379d;
        T t9 = this.f59377b;
        if (z10) {
            this.f59379d = false;
        } else {
            t9.h(',');
        }
        a0 a0Var = a0.OBJ;
        p044bk.c cVar = this.f59378c;
        return (T) new U(this.f59376a, a0Var, t9, cVar.getDescriptor(), null).a0(cVar);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
