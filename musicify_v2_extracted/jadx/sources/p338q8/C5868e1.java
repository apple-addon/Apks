package p338q8;

import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.player.e1;

/* JADX INFO: renamed from: q8.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5868e1 extends AbstractC5851d1 implements b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f72211b0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final LinearLayout f72212Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final b f72213Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72214a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72211b0 = sparseIntArray;
        sparseIntArray.put(R.id.button_container, 1);
        sparseIntArray.put(R.id.title, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5868e1(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, f72211b0);
        this.f72214a0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f72212Y = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72213Z = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        e1 e1Var = this.f72106X;
        if (e1Var != null) {
            Toast.makeText(e1Var.K(), "Media Picker is WIP", 0).show();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            o0((e1) obj);
            return true;
        }
        if (213 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72214a0;
            this.f72214a0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f72212Y.setOnClickListener(this.f72213Z);
        }
    }

    @Override // p338q8.AbstractC5851d1
    public final void o0(e1 e1Var) {
        this.f72106X = e1Var;
        synchronized (this) {
            this.f72214a0 |= 1;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72214a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72214a0 = 4L;
        }
        b0();
    }
}
