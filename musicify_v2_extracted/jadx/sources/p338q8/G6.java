package p338q8;

import I6.P;
import U8.b;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.medialibrary.library.a;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.player.H0;
import com.apple.android.music.player.L0;
import com.apple.android.music.player.e1;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G6 extends F6 implements b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final b f70000b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70001c0;

    /* JADX WARN: Illegal instructions before constructor call */
    public G6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(view, (ConstraintLayout) objArrC[0], fVar, (CustomTextView) objArrC[2], (CustomTextView) objArrC[1]);
        this.f70001c0 = -1L;
        this.f69920X.setTag(null);
        this.f69921Y.setTag(null);
        this.f69922Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70000b0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        e1 e1Var = this.f69923a0;
        if (e1Var != null) {
            BaseActivity context = e1Var.K();
            L0 l10 = L0.f45981a;
            l.g(context, "context");
            H0 h3 = new H0(0);
            String string = context.getString(R.string.clear_queue_dialog_message);
            l.f(string, "getString(...)");
            ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
            arrayList.add(new C3368b.d(context.getString(R.string.clear_queue_button_text), h3));
            C3368b.c cVarD = P.d(arrayList, new C3368b.d(context.getString(R.string.cancel), null));
            cVarD.f40224b = string;
            cVarD.f40225c = arrayList;
            C3368b.e eVar = C3368b.e.VERTICAL;
            if (eVar != null) {
                cVarD.f40228f = eVar;
            }
            cVarD.f40226d = true;
            C3368b.e1(cVarD).show(context.M(), "b");
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 != i10) {
            return false;
        }
        o0((e1) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70001c0;
            this.f70001c0 = 0L;
        }
        long j11 = j10 & 2;
        if (j11 != 0 && j11 != 0) {
            j10 |= a.d0() != null ? 8L : 4L;
        }
        if ((j10 & 2) != 0) {
            this.f69920X.setVisibility(a.d0() != null ? 0 : 4);
            this.f69920X.setOnClickListener(this.f70000b0);
            if (ViewDataBinding.f30553L >= 4) {
                CustomTextView customTextView = this.f69920X;
                customTextView.setContentDescription(customTextView.getResources().getString(R.string.ax_section_title_heading, this.f69920X.getResources().getString(R.string.clear)));
                CustomTextView customTextView2 = this.f69922Z;
                customTextView2.setContentDescription(customTextView2.getResources().getString(R.string.ax_section_title_heading, this.f69922Z.getResources().getString(R.string.queue_section)));
            }
        }
    }

    @Override // p338q8.F6
    public final void o0(e1 e1Var) {
        this.f69923a0 = e1Var;
        synchronized (this) {
            this.f70001c0 |= 1;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70001c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70001c0 = 2L;
        }
        b0();
    }
}
