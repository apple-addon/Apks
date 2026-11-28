package Ic;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends IOException {
    private static final long serialVersionUID = 1;

    public e(int i10, IOException iOException, String str) {
        super(str + ", status code: " + i10, iOException);
    }
}
