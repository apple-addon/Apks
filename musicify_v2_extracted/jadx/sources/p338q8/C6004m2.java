package p338q8;

import H.C1151a;
import I2.a;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextToggleButton;
import com.apple.android.music.model.ConnectPost;
import com.apple.android.music.storeapi.model.BagConfig;

/* JADX INFO: renamed from: q8.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6004m2 extends AbstractC5987l2 implements b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f72936d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f72937e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f72938f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72939g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6004m2(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextButton) objArrC[2], (CustomTextToggleButton) objArrC[1], (CustomTextButton) objArrC[3]);
        this.f72939g0 = -1L;
        ((CustomTextButton) this.f72836X).setTag(null);
        ((CustomTextToggleButton) this.f72840b0).setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        ((CustomTextButton) this.f72839a0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72936d0 = new b(this, 3);
        this.f72937e0 = new b(this, 1);
        this.f72938f0 = new b(this, 2);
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
            this.f72939g0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72837Y;
            int i11 = this.f72838Z;
            ConnectPost connectPost = (ConnectPost) this.f72841c0;
            if (r10 != null) {
                r10.z(i11, view, connectPost);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f72837Y;
            int i12 = this.f72838Z;
            ConnectPost connectPost2 = (ConnectPost) this.f72841c0;
            if (r11 != null) {
                r11.z(i12, view, connectPost2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r12 = this.f72837Y;
        int i13 = this.f72838Z;
        ConnectPost connectPost3 = (ConnectPost) this.f72841c0;
        if (r12 != null) {
            r12.z(i13, view, connectPost3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72838Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72939g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            ConnectPost connectPost = (ConnectPost) obj;
            n0(0, connectPost);
            this.f72841c0 = connectPost;
            synchronized (this) {
                this.f72939g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72837Y = (R0) obj;
        synchronized (this) {
            this.f72939g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033 A[PHI: r0
      0x0033: PHI (r0v2 long) = (r0v1 long), (r0v8 long) binds: [B:6:0x0013, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72939g0;
            this.f72939g0 = 0L;
        }
        ConnectPost connectPost = (ConnectPost) this.f72841c0;
        long j11 = j10 & 8;
        boolean z10 = false;
        if (j11 != 0) {
            int i11 = C6105s2.f73415b;
            BagConfig bagConfigB = C1151a.b();
            boolean hasConnectRestrictions = bagConfigB != null ? bagConfigB.getHasConnectRestrictions() : false;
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
            ((CustomTextButton) this.f72836X).setOnClickListener(this.f72938f0);
            ((CustomTextButton) this.f72836X).setTag("comment");
            ((CustomTextButton) this.f72836X).setVisibility(i10);
            ((CustomTextToggleButton) this.f72840b0).setOnClickListener(this.f72937e0);
            ((CustomTextToggleButton) this.f72840b0).setTag("like");
            ((CustomTextButton) this.f72839a0).setOnClickListener(this.f72936d0);
            ((CustomTextButton) this.f72839a0).setTag("share");
        }
        if ((j10 & 9) != 0) {
            a.a((CustomTextToggleButton) this.f72840b0, z10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72939g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72939g0 = 8L;
        }
        b0();
    }
}
