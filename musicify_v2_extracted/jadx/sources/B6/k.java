package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f917k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f918m;

    public static k a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        k kVar = new k();
        if (sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVPlaylist", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        kVar.f907a = sVEntitySRef.get().persistentID();
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(802).get();
        if (dataNative != null) {
            dataNative.toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        Data.DataNative dataNative2 = sVEntitySRef.get().getDataProperty(803).get();
        if (dataNative2 != null) {
            kVar.f908b = dataNative2.toString();
        }
        kVar.f909c = sVEntitySRef.get().getBooleanProperty(BR.sidePadding);
        kVar.f910d = sVEntitySRef.get().getBooleanProperty(401);
        long j10 = sVEntitySRef.get().get64BitNumericProperty(0);
        kVar.f911e = sVEntitySRef.get().get64BitNumericProperty(4);
        Data.DataNative dataNative3 = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative3 != null) {
            dataNative3.toString();
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty != null && dataProperty.get() != null && dataProperty.get().getLength() > 0) {
            dataProperty.get().toString();
        }
        sVEntitySRef.get().getStringProperty(K.SMALLEST_WIDTH_TABLET);
        kVar.f912f = sVEntitySRef.get().getBooleanProperty(402);
        kVar.f913g = sVEntitySRef.get().getBooleanProperty(BR.skipTopPadding);
        kVar.f914h = sVEntitySRef.get().getBooleanProperty(404);
        sVEntitySRef.get().getBooleanProperty(405);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().getBooleanProperty(BR.softKeyboardHeight);
        kVar.f915i = sVEntitySRef.get().isShareable();
        sVEntitySRef.get().getStringProperty(601);
        f.a.a(sVEntitySRef.get().downloadState());
        kVar.f916j = sVEntitySRef.get().likeState();
        kVar.f917k = (j10 == 0 || sVEntitySRef.get().getBooleanProperty(407)) ? false : true;
        kVar.l = sVEntitySRef.get().getBooleanProperty(BR.sourceData);
        kVar.f918m = sVEntitySRef.get().getStringProperty(602);
        sVEntitySRef.get().get64BitNumericProperty(5);
        sVEntitySRef.get().getBooleanProperty(410);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(BR.isActionDisabled);
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(805);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        sVEntitySRef.get().getStringProperty(603);
        sVEntitySRef.get().getBooleanProperty(BR.spotlightTitle);
        sVEntitySRef.get().getStringProperty(604);
        sVEntitySRef.get().getStringProperty(605);
        sVEntitySRef.get().getBooleanProperty(BR.startTime);
        return kVar;
    }
}
