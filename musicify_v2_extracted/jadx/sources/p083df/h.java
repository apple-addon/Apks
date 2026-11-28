package p083df;

import Xe.b;
import android.view.View;
import java.util.List;
import p468x2.U;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends U.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f56879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f56882e;

    public h(View view) {
        super(0);
        this.f56882e = new int[2];
        this.f56879b = view;
    }

    @Override // x2.U.b
    public final void a(U u9) {
        this.f56879b.setTranslationY(0.0f);
    }

    @Override // x2.U.b
    public final void b() {
        View view = this.f56879b;
        int[] iArr = this.f56882e;
        view.getLocationOnScreen(iArr);
        this.f56880c = iArr[1];
    }

    @Override // x2.U.b
    public final V c(V v9, List<U> list) {
        for (U u9 : list) {
            if ((u9.f82808a.f82812a.getTypeMask() & 8) != 0) {
                this.f56879b.setTranslationY(b.c(u9.f82808a.f82812a.getInterpolatedFraction(), this.f56881d, 0));
                break;
            }
        }
        return v9;
    }

    @Override // x2.U.b
    public final U.a d(U u9, U.a aVar) {
        View view = this.f56879b;
        int[] iArr = this.f56882e;
        view.getLocationOnScreen(iArr);
        int i10 = this.f56880c - iArr[1];
        this.f56881d = i10;
        view.setTranslationY(i10);
        return aVar;
    }
}
