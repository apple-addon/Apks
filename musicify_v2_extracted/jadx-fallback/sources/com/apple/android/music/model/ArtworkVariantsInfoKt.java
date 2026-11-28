package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toJsonString", "", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "SV_DataModel_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ArtworkVariantsInfoKt {
    public static final java.lang.String toJsonString(com.apple.android.music.model.ArtworkVariantsInfo r2) {
            if (r2 == 0) goto L16
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L12
            r0.getClass()     // Catch: java.lang.Exception -> L12
            com.apple.android.music.model.ArtworkVariantsInfo$Companion r1 = com.apple.android.music.model.ArtworkVariantsInfo.Companion     // Catch: java.lang.Exception -> L12
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L12
            java.lang.String r2 = r0.d(r1, r2)     // Catch: java.lang.Exception -> L12
            return r2
        L12:
            r2 = move-exception
            r2.toString()
        L16:
            r2 = 0
            return r2
    }
}
