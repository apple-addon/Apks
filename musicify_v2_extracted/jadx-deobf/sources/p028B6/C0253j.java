package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.mediaservices.javanative.common.Data;

/* JADX INFO: renamed from: B6.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0253j extends C0249f {
    public C0253j(SVEntityNative.SVEntitySRef sVEntitySRef) {
        if (sVEntitySRef.get() != null) {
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
            if (dataProperty5 == null || dataProperty5.get() == null) {
                return;
            }
            dataProperty5.get().toString();
        }
    }
}
