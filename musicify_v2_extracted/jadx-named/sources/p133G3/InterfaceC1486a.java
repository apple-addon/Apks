package p133G3;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: G3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1486a {

    /* JADX INFO: renamed from: G3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {
    }

    /* JADX INFO: renamed from: G3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2548a(C1493h c1493h);

        /* JADX INFO: renamed from: b */
        void mo2549b(C1503r c1503r, C1504s c1504s, C1504s c1504s2);

        /* JADX INFO: renamed from: c */
        void mo2550c(C1503r c1503r, C1504s c1504s);
    }

    /* JADX INFO: renamed from: a */
    C1504s mo2544a(long j10, String str, long j11) throws a;

    /* JADX INFO: renamed from: b */
    void mo2545b(String str, C1497l c1497l) throws a;

    /* JADX INFO: renamed from: c */
    void mo2546c(C1493h c1493h);

    void commitFile(File file, long j10) throws a;

    /* JADX INFO: renamed from: d */
    C1504s mo2547d(long j10, String str, long j11) throws a, InterruptedException;

    C1498m getContentMetadata(String str);

    File startFile(String str, long j10, long j11) throws a;
}
