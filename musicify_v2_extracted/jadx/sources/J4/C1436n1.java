package J4;

import C3.C1004w;

/* JADX INFO: renamed from: J4.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1436n1 implements C1004w.a, Pd.b.a, Dh.e, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8830a;

    public /* synthetic */ C1436n1(Object obj) {
        this.f8830a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((Dh.e) this.f8830a).accept((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // Pd.b.a
    public Object d() {
        return Integer.valueOf(((Od.d) this.f8830a).e());
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onShuffleModeEnabledChanged(((C1441o1.c) this.f8830a).f8863a.f8805i);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) throws Exception {
        ((S.o1) this.f8830a).invoke(obj);
    }
}
