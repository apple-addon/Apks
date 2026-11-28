package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {
    public static e a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        e eVar = new e();
        f.a aVar = f.a.NONE;
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVComposer", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        sVEntitySRef.get().persistentID();
        sVEntitySRef.get().get64BitNumericProperty(0);
        f.a.a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(1);
        return eVar;
    }
}
