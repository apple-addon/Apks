package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E.a<a, u> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends androidx.work.c> workerClass) {
            super(workerClass);
            kotlin.jvm.internal.l.g(workerClass, "workerClass");
        }

        @Override // M5.E.a
        public final E b() {
            return new u(this.f12243a, this.f12244b, this.f12245c);
        }

        @Override // M5.E.a
        public final E.a c() {
            return this;
        }
    }
}
