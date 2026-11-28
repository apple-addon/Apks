package p829q8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.storeapi.model.BagConfig;
import p150H.C1787a;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.o2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22562o2 extends AbstractC21939E1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f74809c0;

    /* JADX INFO: renamed from: d0 */
    public final ImageView f74810d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f74811e0;

    /* JADX INFO: renamed from: f0 */
    public long f74812f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22562o2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[2], (View) objArrM11671C[1]);
        this.f74812f0 = -1L;
        ((CustomTextView) this.f71539X).setTag(null);
        ((CustomTextView) this.f71542a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f74809c0 = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[3];
        this.f74810d0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74811e0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74812f0 |= 1;
            }
            return true;
        }
        if (i11 == 269) {
            synchronized (this) {
                this.f74812f0 |= 8;
            }
            return true;
        }
        if (i11 != 87) {
            return false;
        }
        synchronized (this) {
            this.f74812f0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i11 = this.f71541Z;
        ConnectPost connectPost = (ConnectPost) this.f71543b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, connectPost);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71541Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74812f0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            ConnectPost connectPost = (ConnectPost) obj;
            m11695n0(0, connectPost);
            this.f71543b0 = connectPost;
            synchronized (this) {
                this.f74812f0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71540Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f74812f0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        boolean hasConnectRestrictions;
        int likeCount;
        boolean z11;
        int commentCount;
        boolean z12;
        boolean z13;
        String str;
        synchronized (this) {
            j10 = this.f74812f0;
            this.f74812f0 = 0L;
        }
        int i11 = this.f71541Z;
        ConnectPost connectPost = (ConnectPost) this.f71543b0;
        long j11 = j10 & 34;
        int i12 = 0;
        if (j11 != 0) {
            z10 = i11 == 0;
            if (j11 != 0) {
                j10 = z10 ? j10 | 131072 : j10 | 65536;
            }
            i10 = z10 ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j12 = j10 & 51;
        if (j12 != 0) {
            int i13 = C22630s2.f75123b;
            BagConfig bagConfigM3016b = C1787a.m3016b();
            hasConnectRestrictions = bagConfigM3016b != null ? bagConfigM3016b.getHasConnectRestrictions() : false;
            if (j12 != 0) {
                j10 = hasConnectRestrictions ? j10 | 2048 : j10 | 1024;
            }
        } else {
            hasConnectRestrictions = false;
        }
        long j13 = j10 & 59;
        if (j13 != 0) {
            likeCount = connectPost != null ? connectPost.getLikeCount() : 0;
            z11 = likeCount == 0;
            if (j13 != 0) {
                j10 = z11 ? j10 | 512 : j10 | 256;
            }
        } else {
            likeCount = 0;
            z11 = false;
        }
        if ((j10 & 1024) != 0) {
            z10 = i11 == 0;
            if ((j10 & 34) != 0) {
                j10 = z10 ? j10 | 131072 : j10 | 65536;
            }
        }
        if ((j10 & 512) != 0) {
            commentCount = connectPost != null ? connectPost.getCommentCount() : 0;
            z12 = commentCount == 0;
        } else {
            commentCount = 0;
            z12 = false;
        }
        long j14 = j10 & 59;
        if (j14 != 0) {
            z13 = z11 ? z12 : false;
            if (j14 != 0) {
                j10 = z13 ? j10 | 128 : j10 | 64;
            }
        } else {
            z13 = false;
        }
        long j15 = j10 & 51;
        if (j15 != 0) {
            if (hasConnectRestrictions) {
                z10 = true;
            }
            if (j15 != 0) {
                j10 = z10 ? j10 | 8192 : j10 | 4096;
            }
        } else {
            z10 = false;
        }
        String string = null;
        if ((j10 & 64) != 0) {
            int i14 = C22630s2.f75123b;
            if (likeCount != 0) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a().getResources();
            }
            str = "";
        } else {
            str = null;
        }
        if ((j10 & 4096) != 0) {
            if (connectPost != null) {
                commentCount = connectPost.getCommentCount();
            }
            z12 = commentCount == 0;
        }
        if ((j10 & 59) != 0) {
            string = z13 ? ((CustomTextView) this.f71542a0).getResources().getString(R.string.view_post) : str;
        }
        long j16 = j10 & 51;
        if (j16 != 0) {
            boolean z14 = z10 ? true : z12;
            if (j16 != 0) {
                j10 |= z14 ? 32768L : 16384L;
            }
            if (z14) {
                i12 = 8;
            }
        }
        if ((j10 & 51) != 0) {
            ((CustomTextView) this.f71539X).setVisibility(i12);
        }
        if ((j10 & 59) != 0) {
            C2177e.m3548a((CustomTextView) this.f71542a0, string);
        }
        if ((32 & j10) != 0) {
            this.f74809c0.setOnClickListener(this.f74811e0);
        }
        if ((j10 & 34) != 0) {
            this.f74810d0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74812f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74812f0 = 32L;
        }
        m11684b0();
    }
}
