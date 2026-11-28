package D9;

import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Dh.e<SVMediaError> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f2804a;

    public d(e eVar) {
        this.f2804a = eVar;
    }

    @Override // Dh.e
    public final void accept(SVMediaError sVMediaError) throws Throwable {
        SVMediaError.a aVarCode = sVMediaError.code();
        SVMediaError.a aVar = SVMediaError.a.NoError;
        e eVar = this.f2804a;
        if (aVarCode == aVar) {
            eVar.c();
        } else {
            eVar.a();
        }
    }
}
