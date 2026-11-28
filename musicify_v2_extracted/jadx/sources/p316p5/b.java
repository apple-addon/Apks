package p316p5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b extends Closeable {
    Cursor B0(e eVar);

    boolean C0();

    void D();

    boolean E0();

    void F(String str) throws SQLException;

    int I0(ContentValues contentValues, Object[] objArr);

    void K();

    void M();

    Cursor O(e eVar, CancellationSignal cancellationSignal);

    void Q();

    f g0(String str);

    boolean isOpen();

    default void j0() {
        D();
    }

    void q0(Object[] objArr) throws SQLException;
}
