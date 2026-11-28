package J4;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X2 implements C1373a3.g, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8343b;

    public /* synthetic */ X2(Object obj, long j10) {
        this.f8343b = obj;
        this.f8342a = j10;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.medialibrary.results.l results = (com.apple.android.medialibrary.results.l) obj;
        kotlin.jvm.internal.l.g(results, "results");
        if (results.getItemCount() > 0) {
            CollectionItemView itemAtIndex = results.getItemAtIndex(0);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (itemAtIndex.isDownloaded()) {
                AppleMusicApplication.d dVar = (AppleMusicApplication.d) this.f8343b;
                dVar.getClass();
                long j10 = this.f8342a;
                if (j10 > 0) {
                    AppleMusicApplication.this.f37889x.c(AppleMusicApplication.d.e(4, p042bi.o.v(Long.valueOf(j10))).j(new I3.J(dVar, 2), new com.apple.android.music.common.D0().a()));
                }
            }
        }
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f8343b).f8389f.f8095t.seekTo(this.f8342a);
    }
}
