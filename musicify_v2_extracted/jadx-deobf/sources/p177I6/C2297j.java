package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.AudioCapability;
import java.util.concurrent.atomic.AtomicInteger;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.InterfaceC25929o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p259M6.C3648a;
import p259M6.C3651d;
import p259M6.EnumC3649b;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: I6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2297j extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7385f;

    /* JADX INFO: renamed from: g */
    public C3651d f7386g;

    /* JADX INFO: renamed from: h */
    public int f7387h;

    /* JADX INFO: renamed from: i */
    public MediaLibrary.EnumC10499d f7388i;

    /* JADX INFO: renamed from: j */
    public String f7389j;

    /* JADX INFO: renamed from: k */
    public long f7390k;

    /* JADX INFO: renamed from: l */
    public long f7391l;

    /* JADX INFO: renamed from: m */
    public AudioCapability f7392m;

    /* JADX INFO: renamed from: n */
    public boolean f7393n;

    /* JADX INFO: renamed from: o */
    public Long f7394o;

    public C2297j(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, int i10, MediaLibrary.EnumC10499d enumC10499d, C10503a c10503a, int i11) {
        super(i11, "j", c10503a);
        this.f7385f = sVMediaLibraryPtr;
        this.f7386g = c3651d;
        this.f7387h = i10;
        this.f7388i = enumC10499d;
        this.f7389j = "";
        this.f7390k = 0L;
        this.f7391l = 0L;
        this.f7392m = AudioCapability.Undefined;
        this.f7393n = false;
        this.f7394o = 0L;
    }

    /* JADX INFO: renamed from: v */
    public static C3753g m3639v(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3648a c3648a, MediaLibrary.EnumC10499d enumC10499d, C10503a c10503a, C1002a c1002a, C1000b c1000b) {
        C2297j c2297j = new C2297j(((AtomicInteger) c1000b.f3199a).getAndIncrement(), "j", c10503a);
        c2297j.f7385f = sVMediaLibraryPtr;
        c2297j.f7386g = c3648a.f12450a;
        c2297j.f7387h = 1;
        c2297j.f7388i = enumC10499d;
        c2297j.f7389j = c3648a.f12451b;
        c2297j.f7390k = c3648a.f12452c;
        c2297j.f7391l = c3648a.f12453d;
        c2297j.f7392m = c3648a.f12454e;
        c2297j.f7393n = c3648a.f12455f == EnumC3649b.LYRICS;
        c2297j.f7394o = Long.valueOf(c3648a.f12456g);
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2297j.m32296l(new C4507d(AbstractC2287V.f7345e)), new C1570i(c2297j, c1002a)), new C1569h(c2297j, c1002a)), new C1571j(c2297j, c1002a));
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        SVMediaError sVMediaError = new SVMediaError();
        MediaLibrary.EnumC10499d enumC10499d = this.f7388i;
        C3651d c3651d = this.f7386g;
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f7385f;
        int i10 = this.f7387h;
        MediaErr.MediaError mediaErrorClearItemDownloadState = i10 == 0 ? sVMediaLibraryPtr.get().clearItemDownloadState(c3651d.f12459a, enumC10499d.m15106a()) : null;
        if (i10 == 1) {
            AudioCapability audioCapability = this.f7392m;
            audioCapability.getValue();
            mediaErrorClearItemDownloadState = sVMediaLibraryPtr.get().setItemDownloaded(c3651d.f12459a, this.f7389j, this.f7390k, this.f7391l, audioCapability.getValue(), this.f7393n, this.f7394o.longValue());
        } else if (i10 == 2) {
            mediaErrorClearItemDownloadState = sVMediaLibraryPtr.get().setCollectionPartiallyDownloaded(c3651d.f12459a, enumC10499d.m15106a());
        }
        if (mediaErrorClearItemDownloadState != null) {
            sVMediaError = new SVMediaError(mediaErrorClearItemDownloadState.errorCode());
            mediaErrorClearItemDownloadState.deallocate();
        }
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
