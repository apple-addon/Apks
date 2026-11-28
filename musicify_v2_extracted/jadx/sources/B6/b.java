package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f899a;

    public static b a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        b bVar = new b();
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVAlbum", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        sVEntitySRef.get().get32BitNumericProperty(BR.isActivated);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().get64BitNumericProperty(2);
        if (sVEntitySRef.get().getDataProperty(800).get() != null) {
            sVEntitySRef.get().getDataProperty(800).get().toString();
        }
        bVar.f899a = "";
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty != null && dataProperty.get() != null) {
            bVar.f899a = dataProperty.get().toString();
        }
        String str = bVar.f899a;
        if ((str == null || str.isEmpty()) && sVEntitySRef.get().getDataProperty(802).get() != null) {
            bVar.f899a = sVEntitySRef.get().getDataProperty(802).get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(804);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        sVEntitySRef.get().get32BitNumericProperty(BR.isActivated);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().getBooleanProperty(401);
        sVEntitySRef.get().getBooleanProperty(402);
        sVEntitySRef.get().get64BitNumericProperty(3);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(4);
        sVEntitySRef.get().get64BitNumericProperty(8);
        sVEntitySRef.get().get64BitNumericProperty(5);
        f.a.a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().likeState();
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            sVEntitySRef.get().getDataProperty(800).get().toString();
        }
        sVEntitySRef.get().get64BitNumericProperty(9);
        sVEntitySRef.get().get32BitNumericProperty(BR.isAddMusicMode);
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(806);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            dataProperty4.get().toString();
        }
        return bVar;
    }
}
