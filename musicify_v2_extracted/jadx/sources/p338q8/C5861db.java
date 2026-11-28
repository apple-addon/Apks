package p338q8;

import A.e;
import I2.b;
import I2.d;
import android.content.Context;
import android.text.Html;
import android.text.TextWatcher;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.db, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5861db extends AbstractC5844cb {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomEditText f72162e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a f72163f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72164g0;

    /* JADX INFO: renamed from: q8.db$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5861db(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        super(fVar, view, (View) objArrC[1], (FrameLayout) objArrC[2], (ExpandCollapseTextView) objArrC[4]);
        this.f72163f0 = new a();
        this.f72164g0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72012X.setTag(null);
        ((FrameLayout) objArrC[0]).setTag(null);
        CustomEditText customEditText = (CustomEditText) objArrC[3];
        this.f72162e0 = customEditText;
        customEditText.setTag(null);
        ((FrameLayout) this.f72016b0).setTag(null);
        this.f72013Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72164g0 |= 1;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f72164g0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72014Z = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72164g0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (124 == i10) {
            this.f72017c0 = (Boolean) obj;
            synchronized (this) {
                this.f72164g0 |= 4;
            }
            notifyPropertyChanged(124);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f72018d0 = collectionItemView;
            synchronized (this) {
                this.f72164g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (120 != i10) {
            return false;
        }
        this.f72015a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72164g0 |= 8;
        }
        notifyPropertyChanged(120);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f72164g0;
            this.f72164g0 = 0L;
        }
        boolean z12 = this.f72014Z;
        Boolean bool = (Boolean) this.f72017c0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f72018d0;
        boolean z13 = this.f72015a0;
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
                Context context = this.f30564d.getContext();
                DateFormat dateFormat = G0.f69971a;
                if (collectionItemView.getDescription() != null) {
                    string = Html.fromHtml(collectionItemView.getDescription()).toString();
                    j12 = 42;
                    if ((collectionItemView instanceof AlbumCollectionItem) && collectionItemView.isPreOrder()) {
                        StringBuilder sbE = e.e(string, " ");
                        sbE.append(context.getResources().getString(R.string.prerelease_album_description_text, G0.f69971a.format((Object) ((AlbumCollectionItem) collectionItemView).getReleaseDate())));
                        string = sbE.toString();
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
            this.f30570k.p().x(this.f72012X);
            CustomEditText customEditText = this.f72162e0;
            DateFormat dateFormat2 = G0.f69971a;
            customEditText.setOnFocusChangeListener(new D0());
            CustomEditText customEditText2 = this.f72162e0;
            a aVar = this.f72163f0;
            d dVar = aVar == null ? null : new d(aVar);
            int i13 = b.f6957a;
            Object tag = customEditText2.getTag(R.id.textWatcher);
            customEditText2.setTag(R.id.textWatcher, dVar);
            TextWatcher textWatcher = (TextWatcher) tag;
            if (textWatcher != null) {
                customEditText2.removeTextChangedListener(textWatcher);
            }
            if (dVar != null) {
                customEditText2.addTextChangedListener(dVar);
            }
            W2 w2P = this.f30570k.p();
            FrameLayout frameLayout = (FrameLayout) this.f72016b0;
            w2P.u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f72016b0).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
        if ((j10 & 49) != j11) {
            I2.e.a(this.f72162e0, description);
        }
        if ((j10 & j12) != j11) {
            this.f72162e0.setVisibility(i11);
            this.f72013Y.setVisibility(i10);
        }
        if ((j10 & 33) != j11) {
            I2.e.a(this.f72013Y, string);
        }
        if ((j10 & 36) != j11) {
            this.f72013Y.setEllipsizeEnabled(zBooleanValue);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72164g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72164g0 = 32L;
        }
        b0();
    }
}
