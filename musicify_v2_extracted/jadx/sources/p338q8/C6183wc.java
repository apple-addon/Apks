package p338q8;

import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.wc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6183wc extends AbstractC6097rb {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AutosizeTextView f73794Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73795Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6183wc(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f73795Z = -1L;
        ((LinearLayout) objArrC[0]).setTag(null);
        AutosizeTextView autosizeTextView = (AutosizeTextView) objArrC[1];
        this.f73794Y = autosizeTextView;
        autosizeTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        this.f73384X = (String) obj;
        synchronized (this) {
            this.f73795Z |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73795Z;
            this.f73795Z = 0L;
        }
        String str = this.f73384X;
        if ((j10 & 3) != 0) {
            e.a(this.f73794Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73795Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73795Z = 2L;
        }
        b0();
    }
}
