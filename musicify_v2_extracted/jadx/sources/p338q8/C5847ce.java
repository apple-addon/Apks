package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.Editor;

/* JADX INFO: renamed from: q8.ce, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5847ce extends Ib implements c.a, b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f72056a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f72057b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f72058c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f72059d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f72060e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f72061f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72062g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5847ce(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        this.f72062g0 = -1L;
        k(InterfaceC6171w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f72056a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f72057b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f72058c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f72059d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72060e0 = new c(this, 2);
        this.f72061f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72062g0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f72062g0 |= 8;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70169X;
        int i11 = this.f70170Y;
        Editor editor = (Editor) this.f70171Z;
        if (r10 != null) {
            r10.z(i11, view, editor);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70169X;
        int i10 = this.f70170Y;
        Editor editor = (Editor) this.f70171Z;
        if (r10 != null) {
            return r10.s(i10, view, editor);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70170Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72062g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            Editor editor = (Editor) obj;
            n0(0, editor);
            this.f70171Z = editor;
            synchronized (this) {
                this.f72062g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70169X = (R0) obj;
        synchronized (this) {
            this.f72062g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f72062g0;
            this.f72062g0 = 0L;
        }
        int i12 = this.f70170Y;
        Editor editor = (Editor) this.f70171Z;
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
            this.f72056a0.setOnClickListener(this.f72061f0);
            this.f72056a0.setOnLongClickListener(this.f72060e0);
        }
        if ((j10 & 17) != r4) {
            this.f72057b0.setAspectRatio(f10);
            this.f72058c0.setMaxLines(i13);
            e.a(this.f72058c0, imageUrl);
            G0.D(this.f72058c0, editor);
            e.a(this.f72059d0, title);
            this.f72059d0.setVisibility(i10);
            G0.D(this.f72059d0, editor);
        }
        if ((j10 & 25) != r4) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f72057b0, str, editor, null, EnumC3607i0.SQUARE, null, null, null, 0.0f, null);
        }
        if ((j10 & 19) != 0) {
            this.f30570k.p().a(i12, this.f72059d0, editor);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72062g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72062g0 = 16L;
        }
        b0();
    }
}
