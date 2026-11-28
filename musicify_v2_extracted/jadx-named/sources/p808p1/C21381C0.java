package p808p1;

import android.content.Context;
import android.view.GestureDetector;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;

/* JADX INFO: renamed from: p1.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21381C0 {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a.i f69463a;

    /* JADX INFO: renamed from: b */
    public int f69464b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f69465c;

    /* JADX INFO: renamed from: d */
    public final GestureDetector f69466d;

    public C21381C0(Context context, ViewTreeObserverOnGlobalLayoutListenerC8824a.i iVar) {
        this.f69463a = iVar;
        this.f69466d = new GestureDetector(context, new GestureDetectorOnGestureListenerC21378B0(this));
    }
}
