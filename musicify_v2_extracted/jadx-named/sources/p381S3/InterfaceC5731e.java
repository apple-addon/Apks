package p381S3;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: S3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5731e {

    /* JADX INFO: renamed from: a */
    public static final a f19361a = new a();

    /* JADX INFO: renamed from: S3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC5731e {
        @Override // p381S3.InterfaceC5731e
        public final long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // p381S3.InterfaceC5731e
        public final long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // p381S3.InterfaceC5731e
        public final boolean next() {
            return false;
        }
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    boolean next();
}
