package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.player.C13655e1;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22384e1 extends AbstractC22366d1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f73919b0;

    /* JADX INFO: renamed from: Y */
    public final LinearLayout f73920Y;

    /* JADX INFO: renamed from: Z */
    public final ViewOnClickListenerC6669b f73921Z;

    /* JADX INFO: renamed from: a0 */
    public long f73922a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73919b0 = sparseIntArray;
        sparseIntArray.put(R.id.button_container, 1);
        sparseIntArray.put(R.id.title, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22384e1(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, f73919b0);
        this.f73922a0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73920Y = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73921Z = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        C13655e1 c13655e1 = this.f73814X;
        if (c13655e1 != null) {
            Toast.makeText(c13655e1.m16067K(), "Media Picker is WIP", 0).show();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            mo28864o0((C13655e1) obj);
            return true;
        }
        if (213 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73922a0;
            this.f73922a0 = 0L;
        }
        if ((j10 & 4) != 0) {
            this.f73920Y.setOnClickListener(this.f73921Z);
        }
    }

    @Override // p829q8.AbstractC22366d1
    /* JADX INFO: renamed from: o0 */
    public final void mo28864o0(C13655e1 c13655e1) {
        this.f73814X = c13655e1;
        synchronized (this) {
            this.f73922a0 |= 1;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73922a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73922a0 = 4L;
        }
        m11684b0();
    }
}
