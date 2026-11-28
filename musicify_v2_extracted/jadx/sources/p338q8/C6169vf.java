package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;
import p119f8.g;

/* JADX INFO: renamed from: q8.vf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6169vf extends F3 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f73720f0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final J6 f73721b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f73722c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final RecyclerView f73723d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73724e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73720f0 = fVar;
        fVar.a(0, new String[]{"header_section_a"}, new int[]{2}, new int[]{R.layout.header_section_a});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6169vf(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73720f0, null);
        this.f73724e0 = -1L;
        J6 j10 = (J6) objArrC[2];
        this.f73721b0 = j10;
        if (j10 != null) {
            j10.l = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f73722c0 = linearLayout;
        linearLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrC[1];
        this.f73723d0 = recyclerView;
        recyclerView.setTag(null);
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
            this.f73724e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f69909Y = (R0) obj;
            synchronized (this) {
                this.f73724e0 |= 2;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (420 == i10) {
            this.f69910Z = (g) obj;
            synchronized (this) {
                this.f73724e0 |= 4;
            }
            notifyPropertyChanged(BR.structureController);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69911a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73724e0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        PageModule pageModule = (PageModule) obj;
        n0(0, pageModule);
        this.f69908X = pageModule;
        synchronized (this) {
            this.f73724e0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73724e0;
            this.f73724e0 = 0L;
        }
        R0 r10 = this.f69909Y;
        g gVar = this.f69910Z;
        int i10 = this.f69911a0;
        PageModule pageModule = this.f69908X;
        long j11 = 18 & j10;
        long j12 = 29 & j10;
        int backgroundColor = (j12 == 0 || (j10 & 17) == 0 || pageModule == null) ? 0 : pageModule.getBackgroundColor();
        if ((j10 & 17) != 0) {
            this.f73721b0.o0(pageModule);
            this.f73722c0.setBackground(new ColorDrawable(backgroundColor));
        }
        if (j11 != 0) {
            this.f73721b0.p0(r10);
        }
        if (j12 != 0) {
            G0.E((InterfaceC6171w0) this.f30570k, this.f73723d0, pageModule, gVar, null, BR.showcaseTimeCaption, i10);
        }
        this.f73721b0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73724e0 != 0) {
                    return true;
                }
                return this.f73721b0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73724e0 = 16L;
        }
        this.f73721b0.x();
        b0();
    }
}
