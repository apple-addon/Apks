package p605df;

import android.view.View;
import java.util.List;
import p491Xe.C7829b;
import p943x2.C24876U;
import p943x2.C24877V;

/* JADX INFO: renamed from: df.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18153h extends C24876U.b {

    /* JADX INFO: renamed from: b */
    public final View f58388b;

    /* JADX INFO: renamed from: c */
    public int f58389c;

    /* JADX INFO: renamed from: d */
    public int f58390d;

    /* JADX INFO: renamed from: e */
    public final int[] f58391e;

    public C18153h(View view) {
        super(0);
        this.f58391e = new int[2];
        this.f58388b = view;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: a */
    public final void mo8220a(C24876U c24876u) {
        this.f58388b.setTranslationY(0.0f);
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: b */
    public final void mo8221b() {
        View view = this.f58388b;
        int[] iArr = this.f58391e;
        view.getLocationOnScreen(iArr);
        this.f58389c = iArr[1];
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: c */
    public final C24877V mo7167c(C24877V c24877v, List<C24876U> list) {
        for (C24876U c24876u : list) {
            if ((c24876u.f84656a.f84660a.getTypeMask() & 8) != 0) {
                this.f58388b.setTranslationY(C7829b.m10267c(c24876u.f84656a.f84660a.getInterpolatedFraction(), this.f58390d, 0));
                break;
            }
        }
        return c24877v;
    }

    @Override // p943x2.C24876U.b
    /* JADX INFO: renamed from: d */
    public final C24876U.a mo7168d(C24876U c24876u, C24876U.a aVar) {
        View view = this.f58388b;
        int[] iArr = this.f58391e;
        view.getLocationOnScreen(iArr);
        int i10 = this.f58389c - iArr[1];
        this.f58390d = i10;
        view.setTranslationY(i10);
        return aVar;
    }
}
