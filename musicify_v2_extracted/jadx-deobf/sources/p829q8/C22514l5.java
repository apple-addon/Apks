package p829q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.l5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22514l5 extends AbstractC22496k5 {

    /* JADX INFO: renamed from: n0 */
    public static final ViewDataBinding.C8869f f74563n0;

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f74564o0;

    /* JADX INFO: renamed from: l0 */
    public final AbstractC22241Vf f74565l0;

    /* JADX INFO: renamed from: m0 */
    public long f74566m0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(9);
        f74563n0 = c8869f;
        c8869f.m11700a(0, new String[]{"search_layout"}, new int[]{3}, new int[]{R.layout.search_layout});
        c8869f.m11700a(1, new String[]{"content_layout_search2_results", "view_loader_include", "search_custom_no_content_available"}, new int[]{5, 6, 7}, new int[]{R.layout.content_layout_search2_results, R.layout.view_loader_include, R.layout.search_custom_no_content_available});
        c8869f.m11700a(2, new String[]{"query_summarization_search_layout"}, new int[]{4}, new int[]{R.layout.query_summarization_search_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74564o0 = sparseIntArray;
        sparseIntArray.put(R.id.query_context_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22514l5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 9, f74563n0, f74564o0);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        LinearLayout linearLayout2 = (LinearLayout) objArrM11671C[2];
        super(interfaceC8877f, view, linearLayout, linearLayout2, (AbstractC22085Mb) objArrM11671C[4], (AbstractC21906C2) objArrM11671C[5], (AbstractC22521lc) objArrM11671C[3], (AbstractC22413fc) objArrM11671C[7]);
        this.f74566m0 = -1L;
        this.f74485X.setTag(null);
        ((CoordinatorLayout) objArrM11671C[1]).setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[6];
        this.f74565l0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        this.f74486Y.setTag(null);
        AbstractC22085Mb abstractC22085Mb = this.f74487Z;
        if (abstractC22085Mb != null) {
            abstractC22085Mb.f31024l = this;
        }
        AbstractC21906C2 abstractC21906C2 = this.f74488a0;
        if (abstractC21906C2 != null) {
            abstractC21906C2.f31024l = this;
        }
        AbstractC22521lc abstractC22521lc = this.f74489b0;
        if (abstractC22521lc != null) {
            abstractC22521lc.f31024l = this;
        }
        AbstractC22413fc abstractC22413fc = this.f74490c0;
        if (abstractC22413fc != null) {
            abstractC22413fc.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74566m0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74566m0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74566m0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74566m0 |= 8;
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74566m0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f74489b0.mo11685g0(interfaceC9131C);
        this.f74487Z.mo11685g0(interfaceC9131C);
        this.f74488a0.mo11685g0(interfaceC9131C);
        this.f74565l0.mo11685g0(interfaceC9131C);
        this.f74490c0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (2 == i10) {
            mo28955o0(((Integer) obj).intValue());
            return true;
        }
        if (181 == i10) {
            mo28956p0((Float) obj);
            return true;
        }
        if (349 == i10) {
            mo28961u0((String) obj);
            return true;
        }
        if (205 == i10) {
            mo28957q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (347 == i10) {
            mo28959s0((String) obj);
            return true;
        }
        if (346 == i10) {
            mo28958r0((CharSequence) obj);
            return true;
        }
        if (418 == i10) {
            mo28962v0((AbstractC9138H) obj);
            return true;
        }
        if (348 != i10) {
            return false;
        }
        mo28960t0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean zIsEmpty;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f74566m0;
            this.f74566m0 = 0L;
        }
        int i10 = this.f74493f0;
        Float f10 = this.f74498k0;
        String str = this.f74494g0;
        boolean z10 = this.f74491d0;
        String str2 = this.f74496i0;
        CharSequence charSequence = this.f74497j0;
        AbstractC9138H<Integer> abstractC9138H = this.f74492e0;
        String str3 = this.f74495h0;
        long j11 = j10 & 6272;
        int i11 = 0;
        if (j11 != 0) {
            zIsEmpty = TextUtils.isEmpty(str);
            if (j11 != 0) {
                j10 = zIsEmpty ? j10 | 65536 : j10 | 32768;
            }
        } else {
            zIsEmpty = false;
        }
        long j12 = j10 & 4392;
        if (j12 != 0 && j12 != 0) {
            j10 = z10 ? j10 | 16384 : j10 | 8192;
        }
        if ((j10 & 8192) != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null) + i10;
        } else {
            iM11674e0 = 0;
        }
        boolean zIsEmpty2 = (j10 & 65536) != 0 ? TextUtils.isEmpty(str3) : false;
        float f11 = 0.0f;
        if ((j10 & 4392) != 0 && !z10) {
            f11 = iM11674e0;
        }
        float f12 = f11;
        long j13 = j10 & 6272;
        if (j13 != 0) {
            if (!zIsEmpty) {
                zIsEmpty2 = false;
            }
            if (j13 != 0) {
                j10 |= zIsEmpty2 ? 262144L : 131072L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            }
        }
        int i12 = i11;
        if ((j10 & 4392) != 0) {
            C2178f.m3554f(this.f74485X, f12);
        }
        if ((6272 & j10) != 0) {
            this.f74486Y.setVisibility(i12);
        }
        if ((4160 & j10) != 0) {
            this.f74487Z.mo28675o0(f10);
            this.f74488a0.mo28583o0(f10);
            this.f74489b0.mo28980o0(f10);
            this.f74490c0.mo28900o0(f10);
        }
        if ((4608 & j10) != 0) {
            this.f74487Z.mo28677q0(str2);
        }
        if ((6144 & j10) != 0) {
            this.f74487Z.mo28678r0(str3);
        }
        if ((4224 & j10) != 0) {
            this.f74487Z.mo28679s0(str);
        }
        if ((j10 & 5120) != 0) {
            this.f74487Z.mo28676p0(charSequence);
        }
        this.f74489b0.m11692m();
        this.f74487Z.m11692m();
        this.f74488a0.m11692m();
        this.f74565l0.m11692m();
        this.f74490c0.m11692m();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: o0 */
    public final void mo28955o0(int i10) {
        this.f74493f0 = i10;
        synchronized (this) {
            this.f74566m0 |= 32;
        }
        notifyPropertyChanged(2);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: p0 */
    public final void mo28956p0(Float f10) {
        this.f74498k0 = f10;
        synchronized (this) {
            this.f74566m0 |= 64;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: q0 */
    public final void mo28957q0(boolean z10) {
        this.f74491d0 = z10;
        synchronized (this) {
            this.f74566m0 |= 256;
        }
        notifyPropertyChanged(C13449BR.isAddMusicMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: r0 */
    public final void mo28958r0(CharSequence charSequence) {
        this.f74497j0 = charSequence;
        synchronized (this) {
            this.f74566m0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.querySummarizationLink);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: s0 */
    public final void mo28959s0(String str) {
        this.f74496i0 = str;
        synchronized (this) {
            this.f74566m0 |= 512;
        }
        notifyPropertyChanged(347);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: t0 */
    public final void mo28960t0(String str) {
        this.f74495h0 = str;
        synchronized (this) {
            this.f74566m0 |= 2048;
        }
        notifyPropertyChanged(C13449BR.querySummarizationText);
        m11684b0();
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: u0 */
    public final void mo28961u0(String str) {
        this.f74494g0 = str;
        synchronized (this) {
            this.f74566m0 |= 128;
        }
        notifyPropertyChanged(C13449BR.querySummarizationTitle);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74566m0 != 0) {
                    return true;
                }
                return this.f74489b0.mo11696v() || this.f74487Z.mo11696v() || this.f74488a0.mo11696v() || this.f74565l0.mo11696v() || this.f74490c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22496k5
    /* JADX INFO: renamed from: v0 */
    public final void mo28962v0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(3, abstractC9138H);
        this.f74492e0 = abstractC9138H;
        synchronized (this) {
            this.f74566m0 |= 8;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74566m0 = 4096L;
        }
        this.f74489b0.mo11697x();
        this.f74487Z.mo11697x();
        this.f74488a0.mo11697x();
        this.f74565l0.mo11697x();
        this.f74490c0.mo11697x();
        m11684b0();
    }
}
