package p064ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements java.io.Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f37343a;

    public h() {
            r1 = this;
            bi.y r0 = p042bi.y.f36259a
            r1.<init>()
            r1.f37343a = r0
            return
    }

    private final java.lang.Object readResolve() {
            r0 = this;
            java.lang.Object r0 = r0.f37343a
            return r0
    }

    @Override // java.io.Externalizable
    public final void readExternal(java.io.ObjectInput r6) {
            r5 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r6, r0)
            byte r0 = r6.readByte()
            if (r0 != 0) goto L47
            int r0 = r6.readInt()
            if (r0 < 0) goto L2e
            ci.c r1 = new ci.c
            r1.<init>(r0)
            r2 = 0
        L17:
            if (r2 >= r0) goto L27
            java.lang.Object r3 = r6.readObject()
            java.lang.Object r4 = r6.readObject()
            r1.put(r3, r4)
            int r2 = r2 + 1
            goto L17
        L27:
            ci.c r6 = r1.b()
            r5.f37343a = r6
            return
        L2e:
            java.io.InvalidObjectException r5 = new java.io.InvalidObjectException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal size value: "
            r6.<init>(r1)
            r6.append(r0)
            r0 = 46
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L47:
            java.io.InvalidObjectException r5 = new java.io.InvalidObjectException
            java.lang.String r6 = "Unsupported flags value: "
            java.lang.String r6 = F9.c.a(r0, r6)
            r5.<init>(r6)
            throw r5
    }

    @Override // java.io.Externalizable
    public final void writeExternal(java.io.ObjectOutput r3) {
            r2 = this;
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r3.writeByte(r0)
            java.lang.Object r0 = r2.f37343a
            int r0 = r0.size()
            r3.writeInt(r0)
            java.lang.Object r2 = r2.f37343a
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            r3.writeObject(r1)
            java.lang.Object r0 = r0.getValue()
            r3.writeObject(r0)
            goto L1c
        L37:
            return
    }
}
