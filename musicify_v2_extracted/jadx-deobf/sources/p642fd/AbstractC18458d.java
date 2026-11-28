package p642fd;

/* JADX INFO: renamed from: fd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18458d {

    /* JADX INFO: renamed from: fd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18458d {

        /* JADX INFO: renamed from: a */
        public volatile boolean f59662a;

        /* JADX INFO: renamed from: a */
        public final void m24596a() {
            if (this.f59662a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
