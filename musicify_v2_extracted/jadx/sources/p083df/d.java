package p083df;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p488y2.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f56876b;

    public d(BottomSheetBehavior bottomSheetBehavior, int i10) {
        this.f56876b = bottomSheetBehavior;
        this.f56875a = i10;
    }

    @Override // p488y2.l
    public final boolean a(View view) {
        this.f56876b.M(this.f56875a);
        return true;
    }
}
