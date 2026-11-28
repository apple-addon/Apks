package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC6069q {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f73331f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f73332g0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f73333e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(15);
        f73331f0 = fVar;
        fVar.a(1, new String[]{"item_preference_title_description"}, new int[]{4}, new int[]{R.layout.item_preference_title_description});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73332g0 = sparseIntArray;
        sparseIntArray.put(R.id.subscription_aristotle_am_explanation, 2);
        sparseIntArray.put(R.id.auto_renew_description, 3);
        sparseIntArray.put(R.id.subscriptions_listview, 5);
        sparseIntArray.put(R.id.subscription_detail_view, 6);
        sparseIntArray.put(R.id.subscription_title, 7);
        sparseIntArray.put(R.id.aristotle_extra_subtext, 8);
        sparseIntArray.put(R.id.renewal_title, 9);
        sparseIntArray.put(R.id.list, 10);
        sparseIntArray.put(R.id.supplementary_info, 11);
        sparseIntArray.put(R.id.subscription_cancel_button, 12);
        sparseIntArray.put(R.id.dialog_view, 13);
        sparseIntArray.put(R.id.activity_loader, 14);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73333e0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73333e0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f73228Z = (R0) obj;
            return true;
        }
        if (441 == i10) {
            return true;
        }
        if (92 != i10) {
            return false;
        }
        this.f73227Y = (CollectionItemView) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f73333e0 = 0L;
        }
        ((AbstractC6093r7) this.f73232d0).m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73333e0 != 0) {
                    return true;
                }
                return ((AbstractC6093r7) this.f73232d0).v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73333e0 = 32L;
        }
        ((AbstractC6093r7) this.f73232d0).x();
        b0();
    }
}
