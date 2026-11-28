package p812p5;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: renamed from: p5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC21518b extends Closeable {
    /* JADX INFO: renamed from: B0 */
    Cursor mo28208B0(InterfaceC21521e interfaceC21521e);

    /* JADX INFO: renamed from: C0 */
    boolean mo28209C0();

    /* JADX INFO: renamed from: D */
    void mo28210D();

    /* JADX INFO: renamed from: E0 */
    boolean mo28211E0();

    /* JADX INFO: renamed from: F */
    void mo28212F(String str) throws SQLException;

    /* JADX INFO: renamed from: I0 */
    int mo28213I0(ContentValues contentValues, Object[] objArr);

    /* JADX INFO: renamed from: K */
    void mo28214K();

    /* JADX INFO: renamed from: M */
    void mo28215M();

    /* JADX INFO: renamed from: O */
    Cursor mo28216O(InterfaceC21521e interfaceC21521e, CancellationSignal cancellationSignal);

    /* JADX INFO: renamed from: Q */
    void mo28217Q();

    /* JADX INFO: renamed from: g0 */
    InterfaceC21522f mo28218g0(String str);

    boolean isOpen();

    /* JADX INFO: renamed from: j0 */
    default void mo28219j0() {
        mo28210D();
    }

    /* JADX INFO: renamed from: q0 */
    void mo28220q0(Object[] objArr) throws SQLException;
}
