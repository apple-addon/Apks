package p605df;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: df.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC18146a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f58378a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f58379b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BottomSheetBehavior f58380c;

    public RunnableC18146a(BottomSheetBehavior bottomSheetBehavior, View view, int i10) {
        this.f58380c = bottomSheetBehavior;
        this.f58378a = view;
        this.f58379b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f58380c.m22242P(this.f58378a, this.f58379b, false);
    }
}
