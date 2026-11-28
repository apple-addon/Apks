package D9;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.events.SnackBarEvent;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2831c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2832d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2833e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2834f = -1;

    @Override // D9.e
    public void a() {
        super.a();
        if (this.f2833e) {
            p248lh.b.b().f(new SnackBarEvent(R.string.snackbar_error));
        }
    }

    @Override // D9.e
    public void c() {
        super.c();
        if (n() == 0) {
            this.f2833e = false;
        }
        if (this.f2833e) {
            if (m() == -1) {
                p248lh.b.b().f(new SnackBarEvent(n()));
                return;
            }
            SnackBarEvent snackBarEvent = new SnackBarEvent(n(), m(), l());
            Snackbar.a aVarO = o();
            if (aVarO != null) {
                snackBarEvent.f43092g = new WeakReference<>(aVarO);
            }
            p248lh.b.b().f(snackBarEvent);
        }
    }

    public View.OnClickListener l() {
        return null;
    }

    public int m() {
        if (((this instanceof g) || (this instanceof c)) && this.f2831c) {
            return R.string.snackbar_removed_library_undo;
        }
        return -1;
    }

    public abstract int n();

    public Snackbar.a o() {
        return null;
    }
}
