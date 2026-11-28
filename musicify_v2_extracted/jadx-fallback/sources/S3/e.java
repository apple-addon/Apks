package S3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S3.e.a f19116a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements S3.e {
        @Override // S3.e
        public final long getChunkEndTimeUs() {
                r0 = this;
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                throw r0
        }

        @Override // S3.e
        public final long getChunkStartTimeUs() {
                r0 = this;
                java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                r0.<init>()
                throw r0
        }

        @Override // S3.e
        public final boolean next() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            S3.e$a r0 = new S3.e$a
            r0.<init>()
            S3.e.f19116a = r0
            return
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    boolean next();
}
