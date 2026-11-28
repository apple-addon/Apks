package Kc;

import I.k1;
import Rf.B;
import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10929b;

    public s(p248lh.f fVar, Rf.p pVar, k1 k1Var) {
        this.f10928a = fVar;
        this.f10929b = pVar;
    }

    @Override // Rf.s
    public Object o() {
        return new Mf.p((Context) ((p248lh.f) this.f10928a).f64508a, (B) ((Rf.p) this.f10929b).o(), new Kf.f(2));
    }

    public s() {
        this.f10928a = new HashMap();
        this.f10929b = new HashMap();
    }
}
