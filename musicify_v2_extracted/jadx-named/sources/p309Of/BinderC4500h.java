package p309Of;

import p330Pf.AbstractBinderC4648f;
import p330Pf.C4649g;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Of.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC4500h extends AbstractBinderC4648f {

    /* JADX INFO: renamed from: f */
    public final C4649g f15248f;

    /* JADX INFO: renamed from: g */
    public final C7202l f15249g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C4501i f15250h;

    public BinderC4500h(C4501i c4501i, C7202l c7202l) {
        C4649g c4649g = new C4649g("OnRequestInstallCallback");
        this.f15250h = c4501i;
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
        this.f15248f = c4649g;
        this.f15249g = c7202l;
    }
}
