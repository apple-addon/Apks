package p511Ye;

import android.view.View;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: Ye.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7989g {

    /* JADX INFO: renamed from: a */
    public final View f27337a;

    /* JADX INFO: renamed from: b */
    public int f27338b;

    /* JADX INFO: renamed from: c */
    public int f27339c;

    /* JADX INFO: renamed from: d */
    public int f27340d;

    public C7989g(View view) {
        this.f27337a = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m10444a() {
        int i10 = this.f27340d;
        View view = this.f27337a;
        int top = i10 - (view.getTop() - this.f27338b);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f27339c));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10445b(int i10) {
        if (this.f27340d == i10) {
            return false;
        }
        this.f27340d = i10;
        m10444a();
        return true;
    }
}
