package F9;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.D0;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements Dh.g<Boolean, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p522zh.k<UpdateLibraryEvent> f4130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p522zh.k<MediaLibrary.MediaLibraryState> f4131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p522zh.k f4132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p522zh.k f4133d;

    public p(p522zh.k kVar, p522zh.k kVar2) {
        this.f4132c = kVar;
        this.f4133d = kVar2;
        this.f4130a = kVar;
        this.f4131b = kVar2;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo3apply(Boolean bool) throws Throwable {
        Boolean bool2 = bool;
        if (bool2.booleanValue()) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            p522zh.k<UpdateLibraryEvent> kVar = this.f4130a;
            boolean z10 = false;
            boolean z11 = (kVar instanceof Sh.a) && ((Sh.a) kVar).e();
            p522zh.k<UpdateLibraryEvent> kVar2 = this.f4130a;
            if (kVar2 == null || z11) {
                Objects.toString(kVar2);
            } else {
                new Kh.e(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37787q.i(p502yh.a.a()), new D0().a()).d(this.f4130a);
                this.f4130a = null;
            }
            p522zh.k<MediaLibrary.MediaLibraryState> kVar3 = this.f4131b;
            if ((kVar3 instanceof Sh.a) && ((Sh.a) kVar3).e()) {
                z10 = true;
            }
            p522zh.k<MediaLibrary.MediaLibraryState> kVar4 = this.f4131b;
            if (kVar4 != null && !z10) {
                new Kh.e(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.i(p502yh.a.a()), new D0().a()).d(this.f4131b);
                this.f4131b = null;
                return bool2;
            }
            Objects.toString(kVar4);
        }
        return bool2;
    }
}
