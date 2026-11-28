package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract enum l extends java.lang.Enum<Tf.l> implements Tf.j<java.lang.Object> {
    private static final /* synthetic */ Tf.l[] $VALUES = null;
    public static final Tf.l ALWAYS_FALSE = null;
    public static final Tf.l ALWAYS_TRUE = null;
    public static final Tf.l IS_NULL = null;
    public static final Tf.l NOT_NULL = null;





    static {
            Tf.l$a r0 = new Tf.l$a
            r0.<init>()
            Tf.l.ALWAYS_TRUE = r0
            Tf.l$b r1 = new Tf.l$b
            r1.<init>()
            Tf.l.ALWAYS_FALSE = r1
            Tf.l$c r2 = new Tf.l$c
            r2.<init>()
            Tf.l.IS_NULL = r2
            Tf.l$d r3 = new Tf.l$d
            r3.<init>()
            Tf.l.NOT_NULL = r3
            r4 = 4
            Tf.l[] r4 = new Tf.l[r4]
            r5 = 0
            r4[r5] = r0
            r0 = 1
            r4[r0] = r1
            r0 = 2
            r4[r0] = r2
            r0 = 3
            r4[r0] = r3
            Tf.l.$VALUES = r4
            return
    }

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Tf.l valueOf(java.lang.String r1) {
            java.lang.Class<Tf.l> r0 = Tf.l.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Tf.l r1 = (Tf.l) r1
            return r1
    }

    public static Tf.l[] values() {
            Tf.l[] r0 = Tf.l.$VALUES
            java.lang.Object r0 = r0.clone()
            Tf.l[] r0 = (Tf.l[]) r0
            return r0
    }
}
