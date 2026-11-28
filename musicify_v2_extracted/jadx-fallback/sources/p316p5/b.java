package p316p5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b extends java.io.Closeable {
    android.database.Cursor B0(p316p5.e r1);

    boolean C0();

    void D();

    boolean E0();

    void F(java.lang.String r1) throws android.database.SQLException;

    int I0(android.content.ContentValues r1, java.lang.Object[] r2);

    void K();

    void M();

    android.database.Cursor O(p316p5.e r1, android.os.CancellationSignal r2);

    void Q();

    p316p5.f g0(java.lang.String r1);

    boolean isOpen();

    default void j0() {
            r0 = this;
            r0.D()
            return
    }

    void q0(java.lang.Object[] r1) throws android.database.SQLException;
}
