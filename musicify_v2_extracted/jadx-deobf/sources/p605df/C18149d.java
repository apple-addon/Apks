package p605df;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p965y2.InterfaceC25283l;

/* JADX INFO: renamed from: df.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18149d implements InterfaceC25283l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f58384a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BottomSheetBehavior f58385b;

    public C18149d(BottomSheetBehavior bottomSheetBehavior, int i10) {
        this.f58385b = bottomSheetBehavior;
        this.f58384a = i10;
    }

    @Override // p965y2.InterfaceC25283l
    /* JADX INFO: renamed from: a */
    public final boolean mo1208a(View view) {
        this.f58385b.m22239M(this.f58384a);
        return true;
    }
}
