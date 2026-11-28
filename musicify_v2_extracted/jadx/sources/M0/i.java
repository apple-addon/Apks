package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1640b f11884a;

        public a(C1640b c1640b) {
            this.f11884a = c1640b;
        }

        @Override // M0.i
        public final void a() throws h {
            this.f11884a.c();
            throw new h();
        }
    }

    public abstract void a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11885a = new b();

        @Override // M0.i
        public final void a() {
        }
    }
}
