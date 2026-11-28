package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0017\u001a\u00020\u0016H$¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lgk/j;", "", "T", "Lbk/c;", "Lvi/d;", "baseClass", "<init>", "(Lvi/d;)V", "subClass", "", "throwSubtypeNotRegistered", "(Lvi/d;Lvi/d;)Ljava/lang/Void;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "Lvi/d;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class j<T> implements p044bk.c<T> {
    private final p445vi.d<T> baseClass;
    private final p088dk.e descriptor;

    public j(p445vi.d<T> r3) {
            r2 = this;
            java.lang.String r0 = "baseClass"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.baseClass = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JsonContentPolymorphicSerializer<"
            r0.<init>(r1)
            java.lang.String r3 = r3.i()
            r0.append(r3)
            r3 = 62
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            dk.c$b r0 = dk.c.b.f56951a
            r1 = 0
            dk.e[] r1 = new p088dk.e[r1]
            dk.f r3 = p088dk.h.d(r3, r0, r1)
            r2.descriptor = r3
            return
    }

    private final java.lang.Void throwSubtypeNotRegistered(p445vi.d<?> r4, p445vi.d<?> r5) {
            r3 = this;
            java.lang.String r3 = r4.i()
            if (r3 != 0) goto La
            java.lang.String r3 = java.lang.String.valueOf(r4)
        La:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "in the scope of '"
            r4.<init>(r0)
            java.lang.String r5 = r5.i()
            r4.append(r5)
            r5 = 39
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            bk.i r5 = new bk.i
            java.lang.String r0 = "Class '"
            java.lang.String r1 = "' is not registered for polymorphic serialization "
            java.lang.String r2 = ".\nMark the base class as 'sealed' or register the serializer explicitly."
            java.lang.String r3 = J3.C1344j.e(r0, r3, r1, r4, r2)
            r5.<init>(r3)
            throw r5
    }

    @Override // p044bk.b
    public final T deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.k r3 = O2.j.b(r3)
            gk.l r0 = r3.A()
            bk.b r2 = r2.selectDeserializer(r0)
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.json.JsonContentPolymorphicSerializer>"
            kotlin.jvm.internal.l.e(r2, r1)
            bk.c r2 = (p044bk.c) r2
            gk.c r3 = r3.g()
            java.lang.Object r2 = r3.a(r2, r0)
            return r2
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = r0.descriptor
            return r0
    }

    public abstract p044bk.b<T> selectDeserializer(gk.l r1);

    @Override // p044bk.j
    public final void serialize(ek.d r3, T r4) {
            r2 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            de.f r0 = r3.a()
            vi.d<T> r1 = r2.baseClass
            bk.j r0 = r0.S0(r1, r4)
            if (r0 != 0) goto L3a
            java.lang.Class r0 = r4.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            bk.c r0 = Eg.b.g(r0)
            if (r0 == 0) goto L27
            goto L3a
        L27:
            java.lang.Class r3 = r4.getClass()
            vi.d r3 = r1.b(r3)
            vi.d<T> r4 = r2.baseClass
            r2.throwSubtypeNotRegistered(r3, r4)
            ai.h r2 = new ai.h
            r2.<init>()
            throw r2
        L3a:
            bk.c r0 = (p044bk.c) r0
            r0.serialize(r3, r4)
            return
    }
}
