package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.DialogC17562b;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC11724v extends DialogC17562b {

    /* JADX INFO: renamed from: Q */
    public Integer f42317Q;

    /* JADX INFO: renamed from: T */
    public Integer f42318T;

    /* JADX INFO: renamed from: U */
    public BottomSheetBehavior<View> f42319U;

    /* JADX INFO: renamed from: V */
    public final b f42320V;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC11724v dialogC11724v = DialogC11724v.this;
            if (dialogC11724v.isShowing()) {
                dialogC11724v.cancel();
            }
        }
    }

    public DialogC11724v(Context context, int i10) {
        super(context, i10);
        this.f42320V = new b();
    }

    @Override // com.google.android.material.bottomsheet.DialogC17562b, p722k.DialogC19623r, p609e.DialogC18202m, android.app.Dialog
    public final void setContentView(View view) {
        m26168c().mo26117p(view);
        if (view.findViewById(R.id.action_sheet_list) != null) {
            BottomSheetBehavior<View> bottomSheetBehaviorM22228D = BottomSheetBehavior.m22228D(view.findViewById(R.id.action_sheet_list));
            this.f42319U = bottomSheetBehaviorM22228D;
            b bVar = this.f42320V;
            bottomSheetBehaviorM22228D.m22235I(bVar);
            this.f42319U.m22251x(bVar);
            this.f42319U.m22237K(true);
            BottomSheetBehavior<View> bottomSheetBehavior = this.f42319U;
            Integer num = this.f42317Q;
            bottomSheetBehavior.m22238L(num == null ? -1 : num.intValue(), false);
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.f42319U;
            Integer num2 = this.f42318T;
            bottomSheetBehavior2.m22239M(num2 == null ? 3 : num2.intValue());
            this.f42319U.m22236J(true);
            this.f42319U.f55857l0 = true;
            view.findViewById(R.id.action_sheet_outside).setOnClickListener(new a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends BottomSheetBehavior.AbstractC17558c {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: c */
        public final void mo15935c(View view, int i10) {
            if (i10 == 5) {
                DialogC11724v.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: b */
        public final void mo15934b(View view, float f10) {
        }
    }
}
