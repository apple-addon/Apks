package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.AudioCapability;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: I6.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1314j extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaLibrary.d f7313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f7314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7315k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AudioCapability f7316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Long f7318o;

    public C1314j(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, int i10, MediaLibrary.d dVar2, com.apple.android.medialibrary.library.a aVar, int i11) {
        super(i11, "j", aVar);
        this.f7310f = sVMediaLibraryPtr;
        this.f7311g = dVar;
        this.f7312h = i10;
        this.f7313i = dVar2;
        this.f7314j = "";
        this.f7315k = 0L;
        this.l = 0L;
        this.f7316m = AudioCapability.Undefined;
        this.f7317n = false;
        this.f7318o = 0L;
    }

    public static Mh.g v(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.a aVar, MediaLibrary.d dVar, com.apple.android.medialibrary.library.a aVar2, E6.a aVar3, E5.b bVar) {
        C1314j c1314j = new C1314j(((AtomicInteger) bVar.f3194a).getAndIncrement(), "j", aVar2);
        c1314j.f7310f = sVMediaLibraryPtr;
        c1314j.f7311g = aVar.f12298a;
        c1314j.f7312h = 1;
        c1314j.f7313i = dVar;
        c1314j.f7314j = aVar.f12299b;
        c1314j.f7315k = aVar.f12300c;
        c1314j.l = aVar.f12301d;
        c1314j.f7316m = aVar.f12302e;
        c1314j.f7317n = aVar.f12303f == M6.b.LYRICS;
        c1314j.f7318o = Long.valueOf(aVar.f12304g);
        Oh.o oVar = Wh.a.f25060a;
        return new Mh.g(new Mh.d(new Mh.f(c1314j.l(new Oh.d(V.f7270e)), new G6.i(c1314j, aVar3)), new G6.h(c1314j, aVar3)), new G6.j(c1314j, aVar3));
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        SVMediaError sVMediaError = new SVMediaError();
        MediaLibrary.d dVar = this.f7313i;
        M6.d dVar2 = this.f7311g;
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f7310f;
        int i10 = this.f7312h;
        MediaErr.MediaError mediaErrorClearItemDownloadState = i10 == 0 ? sVMediaLibraryPtr.get().clearItemDownloadState(dVar2.f12307a, dVar.a()) : null;
        if (i10 == 1) {
            AudioCapability audioCapability = this.f7316m;
            audioCapability.getValue();
            mediaErrorClearItemDownloadState = sVMediaLibraryPtr.get().setItemDownloaded(dVar2.f12307a, this.f7314j, this.f7315k, this.l, audioCapability.getValue(), this.f7317n, this.f7318o.longValue());
        } else if (i10 == 2) {
            mediaErrorClearItemDownloadState = sVMediaLibraryPtr.get().setCollectionPartiallyDownloaded(dVar2.f12307a, dVar.a());
        }
        if (mediaErrorClearItemDownloadState != null) {
            sVMediaError = new SVMediaError(mediaErrorClearItemDownloadState.errorCode());
            mediaErrorClearItemDownloadState.deallocate();
        }
        r(oVar, sVMediaError, null);
    }
}
