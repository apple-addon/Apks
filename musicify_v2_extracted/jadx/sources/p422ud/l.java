package p422ud;

import L4.h;
import p303od.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h[] f76786d;

    public l(D d10, h hVar, h[] hVarArr) {
        super(d10, hVar);
        this.f76786d = hVarArr;
    }

    public final k o1(int i10) {
        g gVarQ1 = q1(i10);
        h[] hVarArr = this.f76786d;
        return new k(this, gVarQ1, this.f76770b, (hVarArr == null || i10 < 0 || i10 >= hVarArr.length) ? null : hVarArr[i10], i10);
    }

    public abstract g q1(int i10);
}
