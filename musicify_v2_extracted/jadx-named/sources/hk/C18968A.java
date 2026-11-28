package hk;

import dk.InterfaceC18177e;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p660gk.C18823r;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: hk.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18968A<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C18823r f60822a;

    /* JADX INFO: renamed from: b */
    public final C18986T f60823b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10091c f60824c;

    public C18968A(C18823r json, C18986T c18986t, InterfaceC10091c deserializer) {
        C19981l.m26525g(json, "json");
        C19981l.m26525g(deserializer, "deserializer");
        this.f60822a = json;
        this.f60823b = c18986t;
        this.f60824c = deserializer;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f60823b.m25222w() != 10;
    }

    @Override // java.util.Iterator
    public final T next() {
        EnumC18994a0 enumC18994a0 = EnumC18994a0.OBJ;
        InterfaceC10091c interfaceC10091c = this.f60824c;
        InterfaceC18177e descriptor = interfaceC10091c.getDescriptor();
        return (T) new C18987U(this.f60822a, enumC18994a0, this.f60823b, descriptor, null).mo24453a0(interfaceC10091c);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
