package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0254k extends C0249f {

    /* JADX INFO: renamed from: a */
    public long f888a;

    /* JADX INFO: renamed from: b */
    public String f889b;

    /* JADX INFO: renamed from: c */
    public boolean f890c;

    /* JADX INFO: renamed from: d */
    public boolean f891d;

    /* JADX INFO: renamed from: e */
    public long f892e;

    /* JADX INFO: renamed from: f */
    public boolean f893f;

    /* JADX INFO: renamed from: g */
    public boolean f894g;

    /* JADX INFO: renamed from: h */
    public boolean f895h;

    /* JADX INFO: renamed from: i */
    public boolean f896i;

    /* JADX INFO: renamed from: j */
    public int f897j;

    /* JADX INFO: renamed from: k */
    public boolean f898k;

    /* JADX INFO: renamed from: l */
    public boolean f899l;

    /* JADX INFO: renamed from: m */
    public String f900m;

    /* JADX INFO: renamed from: a */
    public static C0254k m517a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0254k c0254k = new C0254k();
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVPlaylist", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        c0254k.f888a = sVEntitySRef.get().persistentID();
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(802).get();
        if (dataNative != null) {
            dataNative.toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        Data.DataNative dataNative2 = sVEntitySRef.get().getDataProperty(803).get();
        if (dataNative2 != null) {
            c0254k.f889b = dataNative2.toString();
        }
        c0254k.f890c = sVEntitySRef.get().getBooleanProperty(C13449BR.sidePadding);
        c0254k.f891d = sVEntitySRef.get().getBooleanProperty(401);
        long j10 = sVEntitySRef.get().get64BitNumericProperty(0);
        c0254k.f892e = sVEntitySRef.get().get64BitNumericProperty(4);
        Data.DataNative dataNative3 = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative3 != null) {
            dataNative3.toString();
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty != null && dataProperty.get() != null && dataProperty.get().getLength() > 0) {
            dataProperty.get().toString();
        }
        sVEntitySRef.get().getStringProperty(EnumC15503K.SMALLEST_WIDTH_TABLET);
        c0254k.f893f = sVEntitySRef.get().getBooleanProperty(402);
        c0254k.f894g = sVEntitySRef.get().getBooleanProperty(C13449BR.skipTopPadding);
        c0254k.f895h = sVEntitySRef.get().getBooleanProperty(404);
        sVEntitySRef.get().getBooleanProperty(405);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().getBooleanProperty(C13449BR.softKeyboardHeight);
        c0254k.f896i = sVEntitySRef.get().isShareable();
        sVEntitySRef.get().getStringProperty(601);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        c0254k.f897j = sVEntitySRef.get().likeState();
        c0254k.f898k = (j10 == 0 || sVEntitySRef.get().getBooleanProperty(407)) ? false : true;
        c0254k.f899l = sVEntitySRef.get().getBooleanProperty(C13449BR.sourceData);
        c0254k.f900m = sVEntitySRef.get().getStringProperty(602);
        sVEntitySRef.get().get64BitNumericProperty(5);
        sVEntitySRef.get().getBooleanProperty(410);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionDisabled);
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(805);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        sVEntitySRef.get().getStringProperty(603);
        sVEntitySRef.get().getBooleanProperty(C13449BR.spotlightTitle);
        sVEntitySRef.get().getStringProperty(604);
        sVEntitySRef.get().getStringProperty(605);
        sVEntitySRef.get().getBooleanProperty(C13449BR.startTime);
        return c0254k;
    }
}
