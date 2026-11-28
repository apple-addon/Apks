package O3;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements y.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p509z3.r f14583b;

    public /* synthetic */ w(Context context, p509z3.r rVar) {
        this.f14582a = context;
        this.f14583b = rVar;
    }

    @Override // O3.y.d
    public final int getScore(Object obj) {
        r rVar = (r) obj;
        rVar.getClass();
        p509z3.r rVar2 = this.f14583b;
        String str = rVar2.f86915o;
        String str2 = rVar.f14488b;
        return ((str2.equals(str) || str2.equals(y.c(rVar2))) && rVar.c(this.f14582a, rVar2, false) && rVar.d(rVar2)) ? 1 : 0;
    }
}
