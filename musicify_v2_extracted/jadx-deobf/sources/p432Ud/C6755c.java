package p432Ud;

import android.view.View;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: Ud.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6755c {

    /* JADX INFO: renamed from: e */
    public int f22921e;

    /* JADX INFO: renamed from: f */
    public int f22922f;

    /* JADX INFO: renamed from: g */
    public int f22923g;

    /* JADX INFO: renamed from: h */
    public int f22924h;

    /* JADX INFO: renamed from: i */
    public int f22925i;

    /* JADX INFO: renamed from: j */
    public float f22926j;

    /* JADX INFO: renamed from: k */
    public float f22927k;

    /* JADX INFO: renamed from: l */
    public int f22928l;

    /* JADX INFO: renamed from: m */
    public int f22929m;

    /* JADX INFO: renamed from: o */
    public int f22931o;

    /* JADX INFO: renamed from: p */
    public int f22932p;

    /* JADX INFO: renamed from: q */
    public boolean f22933q;

    /* JADX INFO: renamed from: r */
    public boolean f22934r;

    /* JADX INFO: renamed from: a */
    public int f22917a = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: b */
    public int f22918b = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: c */
    public int f22919c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public int f22920d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public final ArrayList f22930n = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final int m9085a() {
        return this.f22924h - this.f22925i;
    }

    /* JADX INFO: renamed from: b */
    public final void m9086b(View view, int i10, int i11, int i12, int i13) {
        InterfaceC6754b interfaceC6754b = (InterfaceC6754b) view.getLayoutParams();
        this.f22917a = Math.min(this.f22917a, (view.getLeft() - interfaceC6754b.mo9077T()) - i10);
        this.f22918b = Math.min(this.f22918b, (view.getTop() - interfaceC6754b.mo9069B()) - i11);
        this.f22919c = Math.max(this.f22919c, interfaceC6754b.mo9078W() + view.getRight() + i12);
        this.f22920d = Math.max(this.f22920d, interfaceC6754b.mo9076R() + view.getBottom() + i13);
    }
}
