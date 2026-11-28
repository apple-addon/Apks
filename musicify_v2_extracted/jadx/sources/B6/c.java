package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {
    public static c a(SVEntityNative.SVEntitySRef sVEntitySRef, boolean z10) throws A6.b {
        c cVar = new c();
        if (sVEntitySRef.get() == null) {
            throw new A6.b("ERROR Invalid SVArtist", new SVMediaError(SVMediaError.a.InvalidEntity));
        }
        if (z10) {
            sVEntitySRef.get().persistentID();
            Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(800).get();
            if (dataNative != null) {
                dataNative.toString();
            }
            sVEntitySRef.get().get64BitNumericProperty(0);
            sVEntitySRef.get().get64BitNumericProperty(2);
            sVEntitySRef.get().get32BitNumericProperty(1);
            return cVar;
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(BR.isActionDisabled);
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        Data.DataNative dataNative2 = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative2 != null) {
            dataNative2.toString();
        }
        sVEntitySRef.get().persistentID();
        sVEntitySRef.get().isShareable();
        return cVar;
    }
}
