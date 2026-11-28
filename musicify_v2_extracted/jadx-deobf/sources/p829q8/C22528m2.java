package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.storeapi.model.BagConfig;
import p150H.C1787a;
import p173I2.C2173a;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22528m2 extends AbstractC22511l2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f74644d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f74645e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f74646f0;

    /* JADX INFO: renamed from: g0 */
    public long f74647g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22528m2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextButton) objArrM11671C[2], (CustomTextToggleButton) objArrM11671C[1], (CustomTextButton) objArrM11671C[3]);
        this.f74647g0 = -1L;
        ((CustomTextButton) this.f74544X).setTag(null);
        ((CustomTextToggleButton) this.f74548b0).setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        ((CustomTextButton) this.f74547a0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74644d0 = new ViewOnClickListenerC6669b(this, 3);
        this.f74645e0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74646f0 = new ViewOnClickListenerC6669b(this, 2);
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
            this.f74647g0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74545Y;
            int i11 = this.f74546Z;
            ConnectPost connectPost = (ConnectPost) this.f74549c0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, connectPost);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f74545Y;
            int i12 = this.f74546Z;
            ConnectPost connectPost2 = (ConnectPost) this.f74549c0;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo2737z(i12, view, connectPost2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R2 = this.f74545Y;
        int i13 = this.f74546Z;
        ConnectPost connectPost3 = (ConnectPost) this.f74549c0;
        if (interfaceC11571R2 != null) {
            interfaceC11571R2.mo2737z(i13, view, connectPost3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74546Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74647g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            ConnectPost connectPost = (ConnectPost) obj;
            m11695n0(0, connectPost);
            this.f74549c0 = connectPost;
            synchronized (this) {
                this.f74647g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74545Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74647g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[PHI: r0
      0x0033: PHI (r0v2 long) = (r0v1 long), (r0v8 long) binds: [B:6:0x0013, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f74647g0;
            this.f74647g0 = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f74549c0;
        long j11 = j10 & 8;
        boolean z10 = false;
        if (j11 != 0) {
            int i11 = C22630s2.f75123b;
            BagConfig bagConfigM3016b = C1787a.m3016b();
            boolean hasConnectRestrictions = bagConfigM3016b != null ? bagConfigM3016b.getHasConnectRestrictions() : false;
            if (j11 != 0) {
                j10 |= hasConnectRestrictions ? 32L : 16L;
            }
            if (hasConnectRestrictions) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j12 = j10 & 9;
        if (j12 != 0) {
            z10 = (connectPost != null ? connectPost.getLikeState() : 0) == 2;
            if (j12 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
        }
        if ((j10 & 8) != 0) {
            ((CustomTextButton) this.f74544X).setOnClickListener(this.f74646f0);
            ((CustomTextButton) this.f74544X).setTag("comment");
            ((CustomTextButton) this.f74544X).setVisibility(i10);
            ((CustomTextToggleButton) this.f74548b0).setOnClickListener(this.f74645e0);
            ((CustomTextToggleButton) this.f74548b0).setTag("like");
            ((CustomTextButton) this.f74547a0).setOnClickListener(this.f74644d0);
            ((CustomTextButton) this.f74547a0).setTag("share");
        }
        if ((j10 & 9) != 0) {
            C2173a.m3547a((CustomTextToggleButton) this.f74548b0, z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74647g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74647g0 = 8L;
        }
        m11684b0();
    }
}
