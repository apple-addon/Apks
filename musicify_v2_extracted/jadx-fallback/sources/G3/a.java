package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: G3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0053a extends java.io.IOException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(G3.h r1);

        void b(G3.r r1, G3.s r2, G3.s r3);

        void c(G3.r r1, G3.s r2);
    }

    G3.s a(long r1, java.lang.String r3, long r4) throws G3.a.C0053a;

    void b(java.lang.String r1, G3.l r2) throws G3.a.C0053a;

    void c(G3.h r1);

    void commitFile(java.io.File r1, long r2) throws G3.a.C0053a;

    G3.s d(long r1, java.lang.String r3, long r4) throws java.lang.InterruptedException, G3.a.C0053a;

    G3.m getContentMetadata(java.lang.String r1);

    java.io.File startFile(java.lang.String r1, long r2, long r4) throws G3.a.C0053a;
}
