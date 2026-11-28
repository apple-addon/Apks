package S3;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19116a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e {
        @Override // S3.e
        public final long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // S3.e
        public final long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // S3.e
        public final boolean next() {
            return false;
        }
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    boolean next();
}
