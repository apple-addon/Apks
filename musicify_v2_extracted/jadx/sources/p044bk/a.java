package p044bk;

import F7.C1126e;
import ek.c;
import fk.C4956a0;
import java.util.List;
import kotlin.jvm.internal.l;
import p082de.AbstractC4927f;
import p088dk.b;
import p088dk.e;
import p088dk.h;
import p088dk.i;
import p242la.C5335f0;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<T> f36343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c<?>> f36344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f36345c;

    public a(d serializableClass, c[] cVarArr) {
        l.g(serializableClass, "serializableClass");
        this.f36343a = serializableClass;
        this.f36344b = C5335f0.d(cVarArr);
        this.f36345c = new b(h.c("kotlinx.serialization.ContextualSerializer", i.a.f56974a, new e[0], new C1126e(this, 2)), serializableClass);
    }

    @Override // p044bk.b
    public final T deserialize(c decoder) {
        l.g(decoder, "decoder");
        AbstractC4927f abstractC4927fA = decoder.a();
        List<c<?>> list = this.f36344b;
        d<T> dVar = this.f36343a;
        c cVarQ0 = abstractC4927fA.Q0(dVar, list);
        if (cVarQ0 != null) {
            return (T) decoder.a0(cVarQ0);
        }
        C4956a0.c(dVar);
        throw null;
    }

    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return this.f36345c;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T value) {
        l.g(encoder, "encoder");
        l.g(value, "value");
        AbstractC4927f abstractC4927fA = encoder.a();
        List<c<?>> list = this.f36344b;
        d<T> dVar = this.f36343a;
        c cVarQ0 = abstractC4927fA.Q0(dVar, list);
        if (cVarQ0 != null) {
            encoder.P(cVarQ0, value);
        } else {
            C4956a0.c(dVar);
            throw null;
        }
    }
}
