package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.glance.appwidget.protobuf.AbstractC2900x<p049c3.h, c3.h.a> implements androidx.glance.appwidget.protobuf.T {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final p049c3.h DEFAULT_INSTANCE = null;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_ALPHA_FIELD_NUMBER = 12;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile androidx.glance.appwidget.protobuf.a0<p049c3.h> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private androidx.glance.appwidget.protobuf.C2902z.e<p049c3.h> children_;
    private boolean hasAction_;
    private boolean hasImageAlpha_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<p049c3.h, c3.h.a> implements androidx.glance.appwidget.protobuf.T {
        public a() {
                r1 = this;
                c3.h r0 = p049c3.h.q()
                r1.<init>(r0)
                return
        }
    }

    static {
            c3.h r0 = new c3.h
            r0.<init>()
            p049c3.h.DEFAULT_INSTANCE = r0
            java.lang.Class<c3.h> r1 = p049c3.h.class
            androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
            return
    }

    public h() {
            r1 = this;
            r1.<init>()
            androidx.glance.appwidget.protobuf.e0<java.lang.Object> r0 = androidx.glance.appwidget.protobuf.e0.f31273d
            r1.children_ = r0
            return
    }

    public static void A(p049c3.h r0, boolean r1) {
            r0.hasImageDescription_ = r1
            return
    }

    public static void B(p049c3.h r0, boolean r1) {
            r0.hasImageColorFilter_ = r1
            return
    }

    public static void C(p049c3.h r0, boolean r1) {
            r0.hasImageAlpha_ = r1
            return
    }

    public static p049c3.h D() {
            c3.h r0 = p049c3.h.DEFAULT_INSTANCE
            return r0
    }

    public static c3.h.a E() {
            c3.h r0 = p049c3.h.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
            c3.h$a r0 = (c3.h.a) r0
            return r0
    }

    public static /* synthetic */ p049c3.h q() {
            c3.h r0 = p049c3.h.DEFAULT_INSTANCE
            return r0
    }

    public static void r(p049c3.h r0, p049c3.i r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.type_ = r1
            return
    }

    public static void s(p049c3.h r0, p049c3.d r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.width_ = r1
            return
    }

    public static void t(p049c3.h r0, p049c3.d r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.height_ = r1
            return
    }

    public static void u(p049c3.h r0, p049c3.e r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.horizontalAlignment_ = r1
            return
    }

    public static void v(p049c3.h r0, p049c3.k r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.verticalAlignment_ = r1
            return
    }

    public static void w(p049c3.h r0, p049c3.c r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.imageScale_ = r1
            return
    }

    public static void x(p049c3.h r0, p049c3.j r1) {
            r0.getClass()
            int r1 = r1.getNumber()
            r0.identity_ = r1
            return
    }

    public static void y(p049c3.h r0, boolean r1) {
            r0.hasAction_ = r1
            return
    }

    public static void z(p049c3.h r2, java.util.ArrayList r3) {
            androidx.glance.appwidget.protobuf.z$e<c3.h> r0 = r2.children_
            boolean r1 = r0.j()
            if (r1 != 0) goto L19
            int r1 = r0.size()
            if (r1 != 0) goto L11
            r1 = 10
            goto L13
        L11:
            int r1 = r1 * 2
        L13:
            androidx.glance.appwidget.protobuf.z$e r0 = r0.k(r1)
            r2.children_ = r0
        L19:
            androidx.glance.appwidget.protobuf.z$e<c3.h> r2 = r2.children_
            androidx.glance.appwidget.protobuf.AbstractC2878a.c(r3, r2)
            return
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r14) {
            r13 = this;
            int[] r13 = p049c3.a.f36558a
            int r14 = r14.ordinal()
            r13 = r13[r14]
            switch(r13) {
                case 1: goto L65;
                case 2: goto L5f;
                case 3: goto L37;
                case 4: goto L34;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r13 = new java.lang.UnsupportedOperationException
            r13.<init>()
            throw r13
        L11:
            r13 = 0
            return r13
        L13:
            r13 = 1
            java.lang.Byte r13 = java.lang.Byte.valueOf(r13)
            return r13
        L19:
            androidx.glance.appwidget.protobuf.a0<c3.h> r13 = p049c3.h.PARSER
            if (r13 != 0) goto L33
            java.lang.Class<c3.h> r14 = p049c3.h.class
            monitor-enter(r14)
            androidx.glance.appwidget.protobuf.a0<c3.h> r13 = p049c3.h.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r13 != 0) goto L2f
            androidx.glance.appwidget.protobuf.x$b r13 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
            r13.<init>()     // Catch: java.lang.Throwable -> L2c
            p049c3.h.PARSER = r13     // Catch: java.lang.Throwable -> L2c
            goto L2f
        L2c:
            r0 = move-exception
            r13 = r0
            goto L31
        L2f:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2c
            return r13
        L31:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2c
            throw r13
        L33:
            return r13
        L34:
            c3.h r13 = p049c3.h.DEFAULT_INSTANCE
            return r13
        L37:
            java.lang.String r0 = "type_"
            java.lang.String r1 = "width_"
            java.lang.String r2 = "height_"
            java.lang.String r3 = "horizontalAlignment_"
            java.lang.String r4 = "verticalAlignment_"
            java.lang.String r5 = "imageScale_"
            java.lang.String r6 = "children_"
            java.lang.Class<c3.h> r7 = p049c3.h.class
            java.lang.String r8 = "identity_"
            java.lang.String r9 = "hasAction_"
            java.lang.String r10 = "hasImageDescription_"
            java.lang.String r11 = "hasImageColorFilter_"
            java.lang.String r12 = "hasImageAlpha_"
            java.lang.Object[] r13 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            java.lang.String r14 = "\u0000\f\u0000\u0000\u0001\f\f\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007\f\u0007"
            c3.h r0 = p049c3.h.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
            r1.<init>(r0, r14, r13)
            return r1
        L5f:
            c3.h$a r13 = new c3.h$a
            r13.<init>()
            return r13
        L65:
            c3.h r13 = new c3.h
            r13.<init>()
            return r13
    }
}
