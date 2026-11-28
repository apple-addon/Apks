package Z3;

/* JADX INFO: renamed from: Z3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2807o extends p509z3.InterfaceC7050m {
    void advancePeekPosition(int r1) throws java.io.IOException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] r1, int r2, int r3) throws java.io.IOException;

    boolean peekFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException;

    void readFully(byte[] r1, int r2, int r3) throws java.io.IOException;

    boolean readFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException;

    void resetPeekPosition();

    void skipFully(int r1) throws java.io.IOException;
}
