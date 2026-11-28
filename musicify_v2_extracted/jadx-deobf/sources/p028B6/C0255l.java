package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Data;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0255l extends C0249f {
    /* JADX INFO: renamed from: a */
    public static C0255l m518a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0255l c0255l = new C0255l();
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
        return c0255l;
    }
}
