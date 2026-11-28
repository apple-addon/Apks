package hk;

import java.nio.charset.CharacterCodingException;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p195J3.C2505j;
import p371Re.C5266e;
import p569bk.InterfaceC10091c;
import p660gk.C18823r;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: hk.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19019y<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C18823r f60938a;

    /* JADX INFO: renamed from: b */
    public final C18986T f60939b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10091c f60940c;

    /* JADX INFO: renamed from: d */
    public boolean f60941d;

    /* JADX INFO: renamed from: e */
    public boolean f60942e;

    public C19019y(C18823r json, C18986T c18986t, InterfaceC10091c deserializer) {
        C19981l.m26525g(json, "json");
        C19981l.m26525g(deserializer, "deserializer");
        this.f60938a = json;
        this.f60939b = c18986t;
        this.f60940c = deserializer;
        this.f60941d = true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f60942e) {
            return false;
        }
        C18986T c18986t = this.f60939b;
        if (c18986t.m25222w() == 9) {
            this.f60942e = true;
            c18986t.m25212g((byte) 9);
            if (c18986t.m25222w() == 10) {
                return false;
            }
            if (c18986t.m25222w() != 8) {
                c18986t.m25219p();
                return false;
            }
            AbstractC18993a.m25205r(c18986t, "There is a start of the new array after the one parsed to sequence. ARRAY_WRAPPED mode doesn't merge consecutive arrays.\nIf you need to parse a stream of arrays, please use WHITESPACE_SEPARATED mode instead.", 0, null, 6);
            throw null;
        }
        if (c18986t.m25222w() != 10 || this.f60942e) {
            return true;
        }
        String strM7720e = C5266e.m7720e((byte) 9);
        int i10 = c18986t.f60892a;
        int i11 = i10 - 1;
        C19000f c19000f = c18986t.f60867h;
        AbstractC18993a.m25205r(c18986t, C2505j.m3999e("Expected ", strM7720e, ", but had '", (i10 == c19000f.f60911b || i11 < 0) ? "EOF" : String.valueOf(c19000f.f60910a[i11]), "' instead"), i11, null, 4);
        throw null;
    }

    @Override // java.util.Iterator
    public final T next() throws CharacterCodingException {
        boolean z10 = this.f60941d;
        C18986T c18986t = this.f60939b;
        if (z10) {
            this.f60941d = false;
        } else {
            c18986t.mo25195h(',');
        }
        EnumC18994a0 enumC18994a0 = EnumC18994a0.OBJ;
        InterfaceC10091c interfaceC10091c = this.f60940c;
        return (T) new C18987U(this.f60938a, enumC18994a0, c18986t, interfaceC10091c.getDescriptor(), null).mo24453a0(interfaceC10091c);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
