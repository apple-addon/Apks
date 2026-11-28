package p083df;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f56869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f56871c;

    public a(BottomSheetBehavior bottomSheetBehavior, View view, int i10) {
        this.f56871c = bottomSheetBehavior;
        this.f56869a = view;
        this.f56870b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56871c.P(this.f56869a, this.f56870b, false);
    }
}
