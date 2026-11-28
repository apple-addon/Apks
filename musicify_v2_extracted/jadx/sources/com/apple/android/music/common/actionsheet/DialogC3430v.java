package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC3430v extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Integer f41125Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Integer f41126T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public BottomSheetBehavior<View> f41127U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final b f41128V;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DialogC3430v dialogC3430v = DialogC3430v.this;
            if (dialogC3430v.isShowing()) {
                dialogC3430v.cancel();
            }
        }
    }

    public DialogC3430v(Context context, int i10) {
        super(context, i10);
        this.f41128V = new b();
    }

    @Override // com.google.android.material.bottomsheet.b, p212k.r, p089e.m, android.app.Dialog
    public final void setContentView(View view) {
        c().p(view);
        if (view.findViewById(R.id.action_sheet_list) != null) {
            BottomSheetBehavior<View> bottomSheetBehaviorD = BottomSheetBehavior.D(view.findViewById(R.id.action_sheet_list));
            this.f41127U = bottomSheetBehaviorD;
            b bVar = this.f41128V;
            bottomSheetBehaviorD.I(bVar);
            this.f41127U.x(bVar);
            this.f41127U.K(true);
            BottomSheetBehavior<View> bottomSheetBehavior = this.f41127U;
            Integer num = this.f41125Q;
            bottomSheetBehavior.L(num == null ? -1 : num.intValue(), false);
            BottomSheetBehavior<View> bottomSheetBehavior2 = this.f41127U;
            Integer num2 = this.f41126T;
            bottomSheetBehavior2.M(num2 == null ? 3 : num2.intValue());
            this.f41127U.J(true);
            this.f41127U.f54407l0 = true;
            view.findViewById(R.id.action_sheet_outside).setOnClickListener(new a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends BottomSheetBehavior.c {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(View view, int i10) {
            if (i10 == 5) {
                DialogC3430v.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(View view, float f10) {
        }
    }
}
