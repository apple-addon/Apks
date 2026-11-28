package p338q8;

import H.C1151a;
import I2.e;
import U8.b;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.storeapi.model.BagConfig;

/* JADX INFO: renamed from: q8.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6038o2 extends E1 implements b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f73101c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f73102d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f73103e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73104f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6038o2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (View) objArrC[2], (View) objArrC[1]);
        this.f73104f0 = -1L;
        ((CustomTextView) this.f69831X).setTag(null);
        ((CustomTextView) this.f69834a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f73101c0 = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArrC[3];
        this.f73102d0 = imageView;
        imageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73103e0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73104f0 |= 1;
            }
            return true;
        }
        if (i11 == 269) {
            synchronized (this) {
                this.f73104f0 |= 8;
            }
            return true;
        }
        if (i11 != 87) {
            return false;
        }
        synchronized (this) {
            this.f73104f0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = (R0) this.f69832Y;
        int i11 = this.f69833Z;
        ConnectPost connectPost = (ConnectPost) this.f69835b0;
        if (r10 != null) {
            r10.z(i11, view, connectPost);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f69833Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73104f0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            ConnectPost connectPost = (ConnectPost) obj;
            n0(0, connectPost);
            this.f69835b0 = connectPost;
            synchronized (this) {
                this.f73104f0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f69832Y = (R0) obj;
        synchronized (this) {
            this.f73104f0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f73104f0;
            this.f73104f0 = 0L;
        }
        int i11 = this.f69833Z;
        ConnectPost connectPost = (ConnectPost) this.f69835b0;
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
            int i13 = C6105s2.f73415b;
            BagConfig bagConfigB = C1151a.b();
            hasConnectRestrictions = bagConfigB != null ? bagConfigB.getHasConnectRestrictions() : false;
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
            int i14 = C6105s2.f73415b;
            if (likeCount != 0) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                AppleMusicApplication.a.a().getResources();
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
            string = z13 ? ((CustomTextView) this.f69834a0).getResources().getString(R.string.view_post) : str;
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
            ((CustomTextView) this.f69831X).setVisibility(i12);
        }
        if ((j10 & 59) != 0) {
            e.a((CustomTextView) this.f69834a0, string);
        }
        if ((32 & j10) != 0) {
            this.f73101c0.setOnClickListener(this.f73103e0);
        }
        if ((j10 & 34) != 0) {
            this.f73102d0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73104f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73104f0 = 32L;
        }
        b0();
    }
}
