package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0245b extends C0249f {

    /* JADX INFO: renamed from: a */
    public String f880a;

    /* JADX INFO: renamed from: a */
    public static C0245b m509a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0245b c0245b = new C0245b();
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVAlbum", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().get64BitNumericProperty(2);
        if (sVEntitySRef.get().getDataProperty(800).get() != null) {
            sVEntitySRef.get().getDataProperty(800).get().toString();
        }
        c0245b.f880a = "";
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty != null && dataProperty.get() != null) {
            c0245b.f880a = dataProperty.get().toString();
        }
        String str = c0245b.f880a;
        if ((str == null || str.isEmpty()) && sVEntitySRef.get().getDataProperty(802).get() != null) {
            c0245b.f880a = sVEntitySRef.get().getDataProperty(802).get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(804);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().getBooleanProperty(401);
        sVEntitySRef.get().getBooleanProperty(402);
        sVEntitySRef.get().get64BitNumericProperty(3);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(4);
        sVEntitySRef.get().get64BitNumericProperty(8);
        sVEntitySRef.get().get64BitNumericProperty(5);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().likeState();
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            sVEntitySRef.get().getDataProperty(800).get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(9);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAddMusicMode);
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(806);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            dataProperty4.get().toString();
        }
        return c0245b;
    }
}
