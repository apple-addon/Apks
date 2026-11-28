package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Data;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0247d extends C0249f {
    /* JADX INFO: renamed from: a */
    public static C0247d m511a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0247d c0247d = new C0247d();
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get64BitNumericProperty(2);
        sVEntitySRef.get().get32BitNumericProperty(100);
        sVEntitySRef.get().getBooleanProperty(200);
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            dataProperty2.get().toString();
        }
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            dataProperty3.get().toString();
        }
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            dataProperty4.get().toString();
        }
        Data.DataPtr dataProperty5 = sVEntitySRef.get().getDataProperty(804);
        if (dataProperty5 != null && dataProperty5.get() != null) {
            dataProperty5.get().toString();
        }
        return c0247d;
    }
}
