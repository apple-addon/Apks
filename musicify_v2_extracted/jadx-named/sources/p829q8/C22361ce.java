package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.Editor;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.ce */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22361ce extends AbstractC22017Ib implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f73764a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f73765b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73766c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73767d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnLongClickListenerC6670c f73768e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73769f0;

    /* JADX INFO: renamed from: g0 */
    public long f73770g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22361ce(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        this.f73770g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73764a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f73765b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73766c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f73767d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73768e0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73769f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73770g0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f73770g0 |= 8;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71877X;
        int i11 = this.f71878Y;
        Editor editor = (Editor) this.f71879Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, editor);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71877X;
        int i10 = this.f71878Y;
        Editor editor = (Editor) this.f71879Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, editor);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71878Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73770g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            Editor editor = (Editor) obj;
            m11695n0(0, editor);
            this.f71879Z = editor;
            synchronized (this) {
                this.f73770g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71877X = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73770g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        String title;
        float f10;
        int i10;
        int i11;
        float imageAspectRatio;
        String shortName;
        int position;
        synchronized (this) {
            j10 = this.f73770g0;
            this.f73770g0 = 0L;
        }
        int i12 = this.f71878Y;
        Editor editor = (Editor) this.f71879Z;
        String imageUrl = null;
        int i13 = 0;
        if ((27 & j10) != 0) {
            long j11 = j10 & 17;
            if (j11 != 0) {
                if (editor != null) {
                    shortName = editor.getShortName();
                    title = editor.getTitle();
                    position = editor.getPosition();
                    imageAspectRatio = editor.getImageAspectRatio();
                } else {
                    title = null;
                    position = 0;
                    imageAspectRatio = 0.0f;
                    shortName = null;
                }
                boolean z10 = title == null;
                boolean z11 = position > 0;
                if (j11 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                if ((j10 & 17) != 0) {
                    j10 |= z11 ? 64L : 32L;
                }
                i11 = z10 ? 8 : 0;
                i13 = z11 ? 1 : 2;
            } else {
                title = null;
                i11 = 0;
                imageAspectRatio = 0.0f;
                shortName = null;
            }
            if ((j10 & 25) != 0 && editor != null) {
                imageUrl = editor.getImageUrl();
            }
            String str2 = shortName;
            i10 = i11;
            str = imageUrl;
            imageUrl = str2;
            f10 = imageAspectRatio;
        } else {
            str = null;
            title = null;
            f10 = 0.0f;
            i10 = 0;
        }
        if ((j10 & 16) != r4) {
            this.f73764a0.setOnClickListener(this.f73769f0);
            this.f73764a0.setOnLongClickListener(this.f73768e0);
        }
        if ((j10 & 17) != r4) {
            this.f73765b0.setAspectRatio(f10);
            this.f73766c0.setMaxLines(i13);
            C2177e.m3548a(this.f73766c0, imageUrl);
            C21972G0.m28606D(this.f73766c0, editor);
            C2177e.m3548a(this.f73767d0, title);
            this.f73767d0.setVisibility(i10);
            C21972G0.m28606D(this.f73767d0, editor);
        }
        if ((j10 & 25) != r4) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73765b0, str, editor, null, EnumC12444i0.SQUARE, null, null, null, 0.0f, null);
        }
        if ((j10 & 19) != 0) {
            this.f31023k.mo11711p().mo16523a(i12, this.f73767d0, editor);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73770g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73770g0 = 16L;
        }
        m11684b0();
    }
}
