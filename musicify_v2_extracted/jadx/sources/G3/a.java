package G3;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: G3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0053a extends IOException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(h hVar);

        void b(r rVar, s sVar, s sVar2);

        void c(r rVar, s sVar);
    }

    s a(long j10, String str, long j11) throws C0053a;

    void b(String str, l lVar) throws C0053a;

    void c(h hVar);

    void commitFile(File file, long j10) throws C0053a;

    s d(long j10, String str, long j11) throws C0053a, InterruptedException;

    m getContentMetadata(String str);

    File startFile(String str, long j10, long j11) throws C0053a;
}
