package p377S;

import android.view.View;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S.v1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5637v1 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5640w1 f19103a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f19104b;

    public C5637v1(C5640w1 c5640w1, View view) {
        this.f19103a = c5640w1;
        this.f19104b = view;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C5640w1 c5640w1 = this.f19103a;
        int i10 = c5640w1.f19129v - 1;
        c5640w1.f19129v = i10;
        if (i10 == 0) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            View view = this.f19104b;
            C24861E.d.m30944m(view, null);
            view.setWindowInsetsAnimationCallback(null);
            view.removeOnAttachStateChangeListener(c5640w1.f19130w);
        }
    }
}
