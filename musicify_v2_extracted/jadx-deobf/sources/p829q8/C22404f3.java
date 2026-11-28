package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22404f3 extends AbstractC22386e3 {

    /* JADX INFO: renamed from: d0 */
    public long f74013d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22404f3(InterfaceC8877f interfaceC8877f, View[] viewArr) {
        Object[] objArrM11672G = ViewDataBinding.m11672G(interfaceC8877f, viewArr, 4, null);
        super(viewArr[0], (ImageView) objArrM11672G[0], interfaceC8877f, (CustomTextView) objArrM11672G[1], (CustomTextView) objArrM11672G[2], (CustomTextView) objArrM11672G[3]);
        this.f74013d0 = -1L;
        this.f73928X.setTag(null);
        this.f73929Y.setTag(null);
        this.f73930Z.setTag(null);
        this.f73931a0.setTag(null);
        m11687i0(viewArr);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (198 == i10) {
            mo28888p0((String) obj);
            return true;
        }
        if (151 != i10) {
            return false;
        }
        mo28887o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74013d0;
            this.f74013d0 = 0L;
        }
        String str = this.f73932b0;
        String str2 = this.f73933c0;
        long j11 = 6 & j10;
        if ((5 & j10) != 0) {
            C2177e.m3548a(this.f73928X, str);
        }
        if ((j10 & 4) != 0) {
            this.f73928X.setTextColor(-1);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f73929Y, str2);
        }
    }

    @Override // p829q8.AbstractC22386e3
    /* JADX INFO: renamed from: o0 */
    public final void mo28887o0(String str) {
        this.f73933c0 = str;
        synchronized (this) {
            this.f74013d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.fullName);
        m11684b0();
    }

    @Override // p829q8.AbstractC22386e3
    /* JADX INFO: renamed from: p0 */
    public final void mo28888p0(String str) {
        this.f73932b0 = str;
        synchronized (this) {
            this.f74013d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.initials);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74013d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74013d0 = 4L;
        }
        m11684b0();
    }
}
