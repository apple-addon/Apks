package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0246c extends C0249f {
    /* JADX INFO: renamed from: a */
    public static C0246c m510a(SVEntityNative.SVEntitySRef sVEntitySRef, boolean z10) throws C0076b {
        C0246c c0246c = new C0246c();
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVArtist", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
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
            return c0246c;
        }
        sVEntitySRef.get().get64BitNumericProperty(0);
        sVEntitySRef.get().get64BitNumericProperty(1);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionDisabled);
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
        return c0246c;
    }
}
