package p829q8;

import android.content.Context;
import android.text.Html;
import android.text.TextWatcher;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import java.text.DateFormat;
import p000A.C0004e;
import p173I2.C2174b;
import p173I2.C2176d;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.db */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22376db extends AbstractC22358cb {

    /* JADX INFO: renamed from: e0 */
    public final CustomEditText f73870e0;

    /* JADX INFO: renamed from: f0 */
    public final a f73871f0;

    /* JADX INFO: renamed from: g0 */
    public long f73872g0;

    /* JADX INFO: renamed from: q8.db$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22376db(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (FrameLayout) objArrM11671C[2], (ExpandCollapseTextView) objArrM11671C[4]);
        this.f73871f0 = new a();
        this.f73872g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f73720X.setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        CustomEditText customEditText = (CustomEditText) objArrM11671C[3];
        this.f73870e0 = customEditText;
        customEditText.setTag(null);
        ((FrameLayout) this.f73724b0).setTag(null);
        this.f73721Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
                this.f73872g0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f73872g0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73722Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73872g0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (124 == i10) {
            this.f73725c0 = (Boolean) obj;
            synchronized (this) {
                this.f73872g0 |= 4;
            }
            notifyPropertyChanged(124);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73726d0 = collectionItemView;
            synchronized (this) {
                this.f73872g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (120 != i10) {
            return false;
        }
        this.f73723a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73872g0 |= 8;
        }
        notifyPropertyChanged(120);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        long j11;
        long j12;
        boolean z11;
        String string;
        String description;
        boolean zBooleanValue;
        int i10;
        synchronized (this) {
            j10 = this.f73872g0;
            this.f73872g0 = 0L;
        }
        boolean z12 = this.f73722Z;
        Boolean bool = (Boolean) this.f73725c0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f73726d0;
        boolean z13 = this.f73723a0;
        long j13 = j10 & 42;
        if (j13 != 0 && j13 != 0) {
            j10 |= z12 ? 8192L : 4096L;
        }
        long j14 = j10 & 36;
        int i11 = 0;
        if (j14 != 0) {
            z10 = bool != null;
            if (j14 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
        } else {
            z10 = false;
        }
        if ((j10 & 49) != 0) {
            description = collectionItemView != null ? collectionItemView.getDescription() : null;
            long j15 = j10 & 33;
            j11 = 0;
            if (j15 != 0) {
                Context context = this.f31017d.getContext();
                DateFormat dateFormat = C21972G0.f71679a;
                if (collectionItemView.getDescription() != null) {
                    string = Html.fromHtml(collectionItemView.getDescription()).toString();
                    j12 = 42;
                    if ((collectionItemView instanceof AlbumCollectionItem) && collectionItemView.isPreOrder()) {
                        StringBuilder sbM32e = C0004e.m32e(string, " ");
                        sbM32e.append(context.getResources().getString(R.string.prerelease_album_description_text, C21972G0.f71679a.format((Object) ((AlbumCollectionItem) collectionItemView).getReleaseDate())));
                        string = sbM32e.toString();
                    }
                } else {
                    j12 = 42;
                    string = "";
                }
                z11 = string == null;
                if (j15 != 0) {
                    j10 |= z11 ? 2048L : 1024L;
                }
            } else {
                j12 = 42;
                z11 = false;
                string = null;
            }
        } else {
            j11 = 0;
            j12 = 42;
            z11 = false;
            string = null;
            description = null;
        }
        if ((j10 & 36) != j11) {
            zBooleanValue = z10 ? bool.booleanValue() : true;
        } else {
            zBooleanValue = false;
        }
        if ((j10 & 33) == j11) {
            string = null;
        } else if (z11) {
            string = "";
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            if (z12) {
                z13 = true;
            }
            if (j16 != j11) {
                j10 |= z13 ? 32896L : 16448L;
            }
            int i12 = z13 ? 0 : 8;
            i10 = z13 ? 8 : 0;
            i11 = i12;
        } else {
            i10 = 0;
        }
        if ((32 & j10) != j11) {
            this.f31023k.mo11711p().mo24260x(this.f73720X);
            CustomEditText customEditText = this.f73870e0;
            DateFormat dateFormat2 = C21972G0.f71679a;
            customEditText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC21921D0());
            CustomEditText customEditText2 = this.f73870e0;
            a aVar = this.f73871f0;
            C2176d c2176d = aVar == null ? null : new C2176d(aVar);
            int i13 = C2174b.f7025a;
            Object tag = customEditText2.getTag(R.id.textWatcher);
            customEditText2.setTag(R.id.textWatcher, c2176d);
            TextWatcher textWatcher = (TextWatcher) tag;
            if (textWatcher != null) {
                customEditText2.removeTextChangedListener(textWatcher);
            }
            if (c2176d != null) {
                customEditText2.addTextChangedListener(c2176d);
            }
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            FrameLayout frameLayout = (FrameLayout) this.f73724b0;
            c22245w2Mo11711p.mo17205u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f73724b0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        if ((j10 & 49) != j11) {
            C2177e.m3548a(this.f73870e0, description);
        }
        if ((j10 & j12) != j11) {
            this.f73870e0.setVisibility(i11);
            this.f73721Y.setVisibility(i10);
        }
        if ((j10 & 33) != j11) {
            C2177e.m3548a(this.f73721Y, string);
        }
        if ((j10 & 36) != j11) {
            this.f73721Y.setEllipsizeEnabled(zBooleanValue);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73872g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73872g0 = 32L;
        }
        m11684b0();
    }
}
