package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends f {
    public static g a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        g gVar = new g();
        f.a aVar = f.a.NONE;
        if (sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVGenre", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative != null) {
            dataNative.toString();
        }
        sVEntitySRef.get().persistentID();
        sVEntitySRef.get().get64BitNumericProperty(0);
        f.a.a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().getStringProperty(K.SMALLEST_WIDTH_TABLET);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(1);
        return gVar;
    }
}
