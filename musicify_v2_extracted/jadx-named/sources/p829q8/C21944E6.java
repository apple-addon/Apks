package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.ViewOnClickListenerC13600I0;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p177I6.C2282P;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.E6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21944E6 extends AbstractC21927D6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public final ViewOnClickListenerC6669b f71564b0;

    /* JADX INFO: renamed from: c0 */
    public long f71565c0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21944E6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(view, (ConstraintLayout) objArrM11671C[0], interfaceC8877f, (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[1]);
        this.f71565c0 = -1L;
        this.f71471X.setTag(null);
        this.f71472Y.setTag(null);
        this.f71473Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71564b0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        C13655e1 c13655e1 = this.f71474a0;
        if (c13655e1 == null || !c13655e1.f47684h0) {
            return;
        }
        BaseActivity context = c13655e1.m16067K();
        C13606L0 c13606l0 = C13606L0.f47246a;
        C19981l.m26525g(context, "context");
        ViewOnClickListenerC13600I0 viewOnClickListenerC13600I0 = new ViewOnClickListenerC13600I0();
        String string = context.getString(R.string.clear_history_dialog_message);
        C19981l.m26524f(string, "getString(...)");
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(context.getString(R.string.clear_history_button_text), viewOnClickListenerC13600I0));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(context.getString(R.string.cancel), null));
        cVarM3638d.f41407b = string;
        cVarM3638d.f41408c = arrayList;
        C11378b.e eVar = C11378b.e.VERTICAL;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        cVarM3638d.f41409d = true;
        C11378b.m15723e1(cVarM3638d).show(context.m12337M(), "b");
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 != i10) {
            return false;
        }
        mo28586o0((C13655e1) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71565c0;
            this.f71565c0 = 0L;
        }
        long j11 = j10 & 2;
        if (j11 != 0 && j11 != 0) {
            j10 |= C10503a.m15114d0() != null ? 8L : 4L;
        }
        if ((j10 & 2) != 0) {
            this.f71471X.setVisibility(C10503a.m15114d0() != null ? 0 : 4);
            this.f71471X.setOnClickListener(this.f71564b0);
            if (ViewDataBinding.f31006L >= 4) {
                CustomTextView customTextView = this.f71471X;
                customTextView.setContentDescription(customTextView.getResources().getString(R.string.ax_section_title_heading, this.f71471X.getResources().getString(R.string.clear)));
                CustomTextView customTextView2 = this.f71473Z;
                customTextView2.setContentDescription(customTextView2.getResources().getString(R.string.ax_section_title_heading, this.f71473Z.getResources().getString(R.string.queue_history)));
            }
        }
    }

    @Override // p829q8.AbstractC21927D6
    /* JADX INFO: renamed from: o0 */
    public final void mo28586o0(C13655e1 c13655e1) {
        this.f71474a0 = c13655e1;
        synchronized (this) {
            this.f71565c0 |= 1;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71565c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71565c0 = 2L;
        }
        m11684b0();
    }
}
