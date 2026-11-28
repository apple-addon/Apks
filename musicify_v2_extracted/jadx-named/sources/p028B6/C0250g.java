package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0250g extends C0249f {
    /* JADX INFO: renamed from: a */
    public static C0250g m515a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0250g c0250g = new C0250g();
        C0249f.a aVar = C0249f.a.NONE;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVGenre", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative != null) {
            dataNative.toString();
        }
        sVEntitySRef.get().persistentID();
        sVEntitySRef.get().get64BitNumericProperty(0);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().getStringProperty(EnumC15503K.SMALLEST_WIDTH_TABLET);
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(1);
        return c0250g;
    }
}
