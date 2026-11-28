package p855rf;

import android.view.View;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: rf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22973m extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f76816d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f76817e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C22972l.c f76818f;

    public C22973m(C22972l.c cVar, int i10, boolean z10) {
        this.f76818f = cVar;
        this.f76816d = i10;
        this.f76817e = z10;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
        int i10 = this.f76816d;
        int i11 = 0;
        int i12 = i10;
        while (true) {
            C22972l.c cVar = this.f76818f;
            if (i11 >= i10) {
                cVar.getClass();
                c25281j.m31344j(C25281j.e.m31356a(i12, 1, 1, 1, this.f76817e, view.isSelected()));
                return;
            } else {
                C22972l c22972l = C22972l.this;
                if (c22972l.f76796e.mo10768f(i11) == 2 || c22972l.f76796e.mo10768f(i11) == 3) {
                    i12--;
                }
                i11++;
            }
        }
    }
}
