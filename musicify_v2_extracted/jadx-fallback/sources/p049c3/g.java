package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.glance.appwidget.protobuf.AbstractC2900x<p049c3.g, c3.g.a> implements androidx.glance.appwidget.protobuf.T {
    private static final p049c3.g DEFAULT_INSTANCE = null;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile androidx.glance.appwidget.protobuf.a0<p049c3.g> PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private p049c3.h layout_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<p049c3.g, c3.g.a> implements androidx.glance.appwidget.protobuf.T {
        public a() {
                r1 = this;
                c3.g r0 = p049c3.g.q()
                r1.<init>(r0)
                return
        }
    }

    static {
            c3.g r0 = new c3.g
            r0.<init>()
            p049c3.g.DEFAULT_INSTANCE = r0
            java.lang.Class<c3.g> r1 = p049c3.g.class
            androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
            return
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ p049c3.g q() {
            c3.g r0 = p049c3.g.DEFAULT_INSTANCE
            return r0
    }

    public static void r(p049c3.g r0, p049c3.h r1) {
            r0.getClass()
            r1.getClass()
            r0.layout_ = r1
            int r1 = r0.bitField0_
            r1 = r1 | 1
            r0.bitField0_ = r1
            return
    }

    public static void s(p049c3.g r0, int r1) {
            r0.layoutIndex_ = r1
            return
    }

    public static c3.g.a v() {
            c3.g r0 = p049c3.g.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
            c3.g$a r0 = (c3.g.a) r0
            return r0
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r3) {
            r2 = this;
            int[] r2 = p049c3.a.f36558a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L50;
                case 2: goto L4a;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        L11:
            r2 = 0
            return r2
        L13:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L19:
            androidx.glance.appwidget.protobuf.a0<c3.g> r2 = p049c3.g.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<c3.g> r3 = p049c3.g.class
            monitor-enter(r3)
            androidx.glance.appwidget.protobuf.a0<c3.g> r2 = p049c3.g.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p049c3.g.PARSER = r2     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r2
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L32:
            return r2
        L33:
            c3.g r2 = p049c3.g.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "bitField0_"
            java.lang.String r3 = "layout_"
            java.lang.String r0 = "layoutIndex_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004"
            c3.g r0 = p049c3.g.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            c3.g$a r2 = new c3.g$a
            r2.<init>()
            return r2
        L50:
            c3.g r2 = new c3.g
            r2.<init>()
            return r2
    }

    public final p049c3.h t() {
            r0 = this;
            c3.h r0 = r0.layout_
            if (r0 != 0) goto L8
            c3.h r0 = p049c3.h.D()
        L8:
            return r0
    }

    public final int u() {
            r0 = this;
            int r0 = r0.layoutIndex_
            return r0
    }
}
