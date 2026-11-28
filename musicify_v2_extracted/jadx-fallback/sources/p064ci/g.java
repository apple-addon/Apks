package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements java.io.Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f37341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37342b;

    public g() {
            r2 = this;
            bi.x r0 = p042bi.x.f36258a
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public g(int r1, java.util.Collection r2) {
            r0 = this;
            r0.<init>()
            r0.f37341a = r2
            r0.f37342b = r1
            return
    }

    private final java.lang.Object readResolve() {
            r0 = this;
            java.lang.Object r0 = r0.f37341a
            return r0
    }

    @Override // java.io.Externalizable
    public final void readExternal(java.io.ObjectInput r6) {
            r5 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r6, r0)
            byte r0 = r6.readByte()
            r1 = r0 & 1
            r2 = r0 & (-2)
            r3 = 46
            if (r2 != 0) goto L7e
            int r0 = r6.readInt()
            if (r0 < 0) goto L67
            r2 = 0
            if (r1 == 0) goto L4f
            r4 = 1
            if (r1 != r4) goto L38
            ci.i r1 = new ci.i
            ci.c r3 = new ci.c
            r3.<init>(r0)
            r1.<init>(r3)
        L27:
            if (r2 >= r0) goto L33
            java.lang.Object r3 = r6.readObject()
            r1.add(r3)
            int r2 = r2 + 1
            goto L27
        L33:
            ci.i r6 = G.b.e(r1)
            goto L64
        L38:
            java.io.InvalidObjectException r5 = new java.io.InvalidObjectException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported collection type tag: "
            r6.<init>(r0)
            r6.append(r1)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L4f:
            ci.b r1 = new ci.b
            r1.<init>(r0)
        L54:
            if (r2 >= r0) goto L60
            java.lang.Object r3 = r6.readObject()
            r1.add(r3)
            int r2 = r2 + 1
            goto L54
        L60:
            ci.b r6 = Bd.c.d(r1)
        L64:
            r5.f37341a = r6
            return
        L67:
            java.io.InvalidObjectException r5 = new java.io.InvalidObjectException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal size value: "
            r6.<init>(r1)
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7e:
            java.io.InvalidObjectException r5 = new java.io.InvalidObjectException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Unsupported flags value: "
            r6.<init>(r1)
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    @Override // java.io.Externalizable
    public final void writeExternal(java.io.ObjectOutput r2) {
            r1 = this;
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r1.f37342b
            r2.writeByte(r0)
            java.lang.Object r0 = r1.f37341a
            int r0 = r0.size()
            r2.writeInt(r0)
            java.lang.Object r1 = r1.f37341a
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r1.next()
            r2.writeObject(r0)
            goto L19
        L27:
            return
    }
}
