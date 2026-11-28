package Eh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<Eh.c> implements Th.b<java.lang.Object> {
    private static final /* synthetic */ Eh.c[] $VALUES = null;
    public static final Eh.c INSTANCE = null;
    public static final Eh.c NEVER = null;

    static {
            Eh.c r0 = new Eh.c
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            Eh.c.INSTANCE = r0
            Eh.c r1 = new Eh.c
            java.lang.String r2 = "NEVER"
            r3 = 1
            r1.<init>(r2, r3)
            Eh.c.NEVER = r1
            Eh.c[] r0 = new Eh.c[]{r0, r1}
            Eh.c.$VALUES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Eh.c valueOf(java.lang.String r1) {
            java.lang.Class<Eh.c> r0 = Eh.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Eh.c r1 = (Eh.c) r1
            return r1
    }

    public static Eh.c[] values() {
            Eh.c[] r0 = Eh.c.$VALUES
            java.lang.Object r0 = r0.clone()
            Eh.c[] r0 = (Eh.c[]) r0
            return r0
    }

    @Override // Th.g
    public final void clear() {
            r0 = this;
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r1 = this;
            Eh.c r0 = Eh.c.INSTANCE
            if (r1 != r0) goto L6
            r1 = 1
            return r1
        L6:
            r1 = 0
            return r1
    }

    @Override // Th.c
    public final int g(int r1) {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // Th.g
    public final boolean isEmpty() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Th.g
    public final boolean offer(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Should not be called!"
            r0.<init>(r1)
            throw r0
    }

    @Override // Th.g
    public final java.lang.Object poll() {
            r0 = this;
            r0 = 0
            return r0
    }
}
