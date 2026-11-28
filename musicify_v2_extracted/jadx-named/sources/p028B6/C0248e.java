package p028B6;

import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.playback.C13449BR;
import p006A6.C0076b;

/* JADX INFO: renamed from: B6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0248e extends C0249f {
    /* JADX INFO: renamed from: a */
    public static C0248e m512a(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        C0248e c0248e = new C0248e();
        C0249f.a aVar = C0249f.a.NONE;
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVComposer", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            dataProperty.get().toString();
        }
        sVEntitySRef.get().persistentID();
        sVEntitySRef.get().get64BitNumericProperty(0);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().get32BitNumericProperty(200);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        sVEntitySRef.get().isShareable();
        sVEntitySRef.get().get64BitNumericProperty(1);
        return c0248e;
    }
}
