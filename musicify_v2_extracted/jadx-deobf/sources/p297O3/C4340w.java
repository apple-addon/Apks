package p297O3;

import android.content.Context;
import p987z3.C25739r;

/* JADX INFO: renamed from: O3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4340w implements C4342y.d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f14768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25739r f14769b;

    public /* synthetic */ C4340w(Context context, C25739r c25739r) {
        this.f14768a = context;
        this.f14769b = c25739r;
    }

    @Override // p297O3.C4342y.d
    public final int getScore(Object obj) {
        C4335r c4335r = (C4335r) obj;
        c4335r.getClass();
        C25739r c25739r = this.f14769b;
        String str = c25739r.f88847o;
        String str2 = c4335r.f14673b;
        return ((str2.equals(str) || str2.equals(C4342y.m6647c(c25739r))) && c4335r.m6601c(this.f14768a, c25739r, false) && c4335r.m6602d(c25739r)) ? 1 : 0;
    }
}
