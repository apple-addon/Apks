package p124fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f58116a;

        public final void a() {
            if (this.f58116a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
