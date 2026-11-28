package B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends f {
    public static l a(SVEntityNative.SVEntitySRef sVEntitySRef) throws A6.b {
        l lVar = new l();
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        sVEntitySRef.get().get64BitNumericProperty(3);
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(100);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(101);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        return lVar;
    }
}
