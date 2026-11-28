package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22610r extends AbstractC22593q {

    /* JADX INFO: renamed from: f0 */
    public static final ViewDataBinding.C8869f f75039f0;

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f75040g0;

    /* JADX INFO: renamed from: e0 */
    public long f75041e0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(15);
        f75039f0 = c8869f;
        c8869f.m11700a(1, new String[]{"item_preference_title_description"}, new int[]{4}, new int[]{R.layout.item_preference_title_description});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75040g0 = sparseIntArray;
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
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75041e0 |= 1;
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
            this.f75041e0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f74936Z = (InterfaceC11571R0) obj;
            return true;
        }
        if (441 == i10) {
            return true;
        }
        if (92 != i10) {
            return false;
        }
        this.f74935Y = (CollectionItemView) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f75041e0 = 0L;
        }
        ((AbstractC22618r7) this.f74940d0).m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75041e0 != 0) {
                    return true;
                }
                return ((AbstractC22618r7) this.f74940d0).mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75041e0 = 32L;
        }
        ((AbstractC22618r7) this.f74940d0).mo11697x();
        m11684b0();
    }
}
