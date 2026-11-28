package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5259c implements p445vi.c, java.io.Serializable {
    public static final java.lang.Object NO_RECEIVER = null;
    private final boolean isTopLevel;
    private final java.lang.String name;
    private final java.lang.Class owner;
    protected final java.lang.Object receiver;
    private transient p445vi.c reflected;
    private final java.lang.String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.io.Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final kotlin.jvm.internal.AbstractC5259c.a f62982a = null;

        static {
                kotlin.jvm.internal.c$a r0 = new kotlin.jvm.internal.c$a
                r0.<init>()
                kotlin.jvm.internal.AbstractC5259c.a.f62982a = r0
                return
        }

        private java.lang.Object readResolve() throws java.io.ObjectStreamException {
                r0 = this;
                kotlin.jvm.internal.c$a r0 = kotlin.jvm.internal.AbstractC5259c.a.f62982a
                return r0
        }
    }

    static {
            kotlin.jvm.internal.c$a r0 = kotlin.jvm.internal.AbstractC5259c.a.f62982a
            kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER = r0
            return
    }

    public AbstractC5259c() {
            r1 = this;
            java.lang.Object r0 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r1.<init>(r0)
            return
    }

    public AbstractC5259c(java.lang.Object r7) {
            r6 = this;
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public AbstractC5259c(java.lang.Object r1, java.lang.Class r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.receiver = r1
            r0.owner = r2
            r0.name = r3
            r0.signature = r4
            r0.isTopLevel = r5
            return
    }

    @Override // p445vi.c
    public java.lang.Object call(java.lang.Object... r1) {
            r0 = this;
            vi.c r0 = r0.getReflected()
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p445vi.c
    public java.lang.Object callBy(java.util.Map r1) {
            r0 = this;
            vi.c r0 = r0.getReflected()
            java.lang.Object r0 = r0.callBy(r1)
            return r0
    }

    public p445vi.c compute() {
            r1 = this;
            vi.c r0 = r1.reflected
            if (r0 != 0) goto La
            vi.c r0 = r1.computeReflected()
            r1.reflected = r0
        La:
            return r0
    }

    public abstract p445vi.c computeReflected();

    @Override // p445vi.b
    public java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            java.util.List r0 = r0.getAnnotations()
            return r0
    }

    public java.lang.Object getBoundReceiver() {
            r0 = this;
            java.lang.Object r0 = r0.receiver
            return r0
    }

    @Override // p445vi.c
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public p445vi.f getOwner() {
            r1 = this;
            java.lang.Class r0 = r1.owner
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            boolean r1 = r1.isTopLevel
            if (r1 == 0) goto L11
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.f r1 = r1.c(r0)
            return r1
        L11:
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r1.b(r0)
            return r1
    }

    @Override // p445vi.c
    public java.util.List<p445vi.k> getParameters() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            java.util.List r0 = r0.getParameters()
            return r0
    }

    public p445vi.c getReflected() {
            r1 = this;
            vi.c r0 = r1.compute()
            if (r0 == r1) goto L7
            return r0
        L7:
            ni.c r1 = new ni.c
            r1.<init>()
            throw r1
    }

    @Override // p445vi.c
    public p445vi.p getReturnType() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            vi.p r0 = r0.getReturnType()
            return r0
    }

    public java.lang.String getSignature() {
            r0 = this;
            java.lang.String r0 = r0.signature
            return r0
    }

    @Override // p445vi.c
    public java.util.List<p445vi.q> getTypeParameters() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            java.util.List r0 = r0.getTypeParameters()
            return r0
    }

    @Override // p445vi.c
    public p445vi.t getVisibility() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            vi.t r0 = r0.getVisibility()
            return r0
    }

    @Override // p445vi.c
    public boolean isAbstract() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            boolean r0 = r0.isAbstract()
            return r0
    }

    @Override // p445vi.c
    public boolean isFinal() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            boolean r0 = r0.isFinal()
            return r0
    }

    @Override // p445vi.c
    public boolean isOpen() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            boolean r0 = r0.isOpen()
            return r0
    }

    @Override // p445vi.c
    public boolean isSuspend() {
            r0 = this;
            vi.c r0 = r0.getReflected()
            boolean r0 = r0.isSuspend()
            return r0
    }
}
