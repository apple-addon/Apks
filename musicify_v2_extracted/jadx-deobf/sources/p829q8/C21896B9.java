package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.B9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21896B9 extends AbstractC21879A9 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final ViewOnClickListenerC6669b f71328a0;

    /* JADX INFO: renamed from: b0 */
    public long f71329b0;

    public C21896B9(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, (CustomTextView) ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null)[0]);
        this.f71329b0 = -1L;
        this.f71264X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71328a0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71329b0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        C11663e c11663e = this.f71266Z;
        CollectionItemView collectionItemView = this.f71265Y;
        if (c11663e != null) {
            c11663e.m15925A0(view, collectionItemView, Boolean.FALSE);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71266Z = (C11663e) obj;
            synchronized (this) {
                this.f71329b0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f71265Y = collectionItemView;
        synchronized (this) {
            this.f71329b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71329b0;
            this.f71329b0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f71264X.setOnClickListener(this.f71328a0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71329b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71329b0 = 4L;
        }
        m11684b0();
    }
}
