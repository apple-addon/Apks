package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.ConnectPost;
import com.google.android.flexbox.FlexboxLayout;

/* JADX INFO: renamed from: q8.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6021n2 extends AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomImageView f73028Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73029a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6021n2(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        this.f73029a0 = -1L;
        ((FlexboxLayout) objArrC[0]).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f73028Z = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73029a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71883Y = (R0) obj;
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        ConnectPost connectPost = (ConnectPost) obj;
        n0(0, connectPost);
        this.f71882X = connectPost;
        synchronized (this) {
            this.f73029a0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73029a0;
            this.f73029a0 = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f71882X;
        if ((j10 & 9) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73028Z, null, connectPost, null, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73029a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73029a0 = 8L;
        }
        b0();
    }
}
