package p075D9;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.events.SnackBarEvent;
import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;
import p753lh.C20390b;

/* JADX INFO: renamed from: D9.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0840q extends AbstractC0828e {

    /* JADX INFO: renamed from: c */
    public boolean f2833c = false;

    /* JADX INFO: renamed from: d */
    public boolean f2834d = false;

    /* JADX INFO: renamed from: e */
    public boolean f2835e = true;

    /* JADX INFO: renamed from: f */
    public int f2836f = -1;

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: a */
    public void mo1477a() {
        super.mo1477a();
        if (this.f2835e) {
            C20390b.m26863b().m26867f(new SnackBarEvent(R.string.snackbar_error));
        }
    }

    @Override // p075D9.AbstractC0828e
    /* JADX INFO: renamed from: c */
    public void mo1479c() {
        super.mo1479c();
        if (mo1487n() == 0) {
            this.f2835e = false;
        }
        if (this.f2835e) {
            if (m1491m() == -1) {
                C20390b.m26863b().m26867f(new SnackBarEvent(mo1487n()));
                return;
            }
            SnackBarEvent snackBarEvent = new SnackBarEvent(mo1487n(), m1491m(), mo1471l());
            Snackbar.C17660a c17660aMo1472o = mo1472o();
            if (c17660aMo1472o != null) {
                snackBarEvent.f44304g = new WeakReference<>(c17660aMo1472o);
            }
            C20390b.m26863b().m26867f(snackBarEvent);
        }
    }

    /* JADX INFO: renamed from: l */
    public View.OnClickListener mo1471l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m1491m() {
        if (((this instanceof C0830g) || (this instanceof C0826c)) && this.f2833c) {
            return R.string.snackbar_removed_library_undo;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo1487n();

    /* JADX INFO: renamed from: o */
    public Snackbar.C17660a mo1472o() {
        return null;
    }
}
