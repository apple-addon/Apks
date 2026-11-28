package p829q8;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Hd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22002Hd extends AbstractC21962F7 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public final ViewOnLongClickListenerC6670c f71827g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f71828h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f71829i0;

    /* JADX INFO: renamed from: j0 */
    public long f71830j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22002Hd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (ImageView) objArrM11671C[2], (CustomTextView) objArrM11671C[3], (FrameLayout) objArrM11671C[0]);
        this.f71830j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71632X.setTag(null);
        this.f71633Y.setTag(null);
        ((CustomTextView) this.f71639e0).setTag(null);
        ((FrameLayout) this.f71640f0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71827g0 = new ViewOnLongClickListenerC6670c(this, 3);
        this.f71828h0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71829i0 = new ViewOnClickListenerC6669b(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71830j0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71830j0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f71635a0;
            int i11 = this.f71636b0;
            CollectionItemView collectionItemView = this.f71634Z;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f71635a0;
        int i12 = this.f71636b0;
        CollectionItemView collectionItemView2 = this.f71634Z;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2737z(i12, view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71635a0;
        int i10 = this.f71636b0;
        CollectionItemView collectionItemView = this.f71634Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71637c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71830j0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71636b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71830j0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71635a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71830j0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71634Z = collectionItemView;
            synchronized (this) {
                this.f71830j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f71638d0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71830j0 |= 16;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[PHI: r2
      0x002d: PHI (r2v1 long) = (r2v0 long), (r2v8 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x004a A[PHI: r2
      0x004a: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:18:0x0034, B:27:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f71830j0;
            this.f71830j0 = 0L;
        }
        boolean z10 = this.f71637c0;
        int i12 = this.f71636b0;
        CollectionItemView collectionItemView = this.f71634Z;
        int i13 = this.f71638d0;
        long j11 = j10 & 66;
        int color = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 1024L : 512L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 84;
        if (j12 != 0) {
            boolean z11 = i12 == i13;
            if (j12 != 0) {
                j10 |= z11 ? 256L : 128L;
            }
            i11 = z11 ? 8 : 0;
        }
        long j13 = j10 & 97;
        String title = null;
        if (j13 != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            if ((j10 & 65) != 0) {
                Context context = this.f31017d.getContext();
                int i14 = C22014I8.f71867b;
                color = context.getColor(R.color.label_color);
            }
        }
        if ((84 & j10) != 0) {
            this.f71632X.setVisibility(i11);
        }
        if ((64 & j10) != 0) {
            this.f71633Y.setOnClickListener(this.f71828h0);
            ((CustomTextView) this.f71639e0).setOnClickListener(this.f71829i0);
            ((CustomTextView) this.f71639e0).setOnLongClickListener(this.f71827g0);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            FrameLayout frameLayout = (FrameLayout) this.f71640f0;
            c22245w2Mo11711p.mo17205u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f71640f0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        if ((66 & j10) != 0) {
            this.f71633Y.setVisibility(i10);
        }
        if (j13 != 0) {
            C2177e.m3548a((CustomTextView) this.f71639e0, title);
        }
        if ((j10 & 65) != 0) {
            ((CustomTextView) this.f71639e0).setTextColor(color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71830j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71830j0 = 64L;
        }
        m11684b0();
    }
}
