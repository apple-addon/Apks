package com.apple.android.music.player;

import android.os.Bundle;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.replay.ReplayFragment;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p987z3.C25746y;

/* JADX INFO: renamed from: com.apple.android.music.player.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC13650d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47622a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f47623b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f47624c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f47625d;

    public /* synthetic */ RunnableC13650d(Object obj, String str, Object obj2, int i10) {
        this.f47622a = i10;
        this.f47624c = obj;
        this.f47623b = str;
        this.f47625d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47622a) {
            case 0:
                Song song = (Song) this.f47624c;
                Map<String, Object> editorialVideos = song.getEditorialVideos();
                if (editorialVideos != null && (!editorialVideos.isEmpty())) {
                    C13653e.a aVar = C13653e.f47634e;
                    if (C19981l.m26521c(this.f47623b, aVar != null ? aVar.f47641a : null)) {
                        String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(song.getEditorialVideos());
                        C25746y c25746y = (C25746y) this.f47625d;
                        C25746y.a aVarM32171a = c25746y.m32171a();
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = c25746y.f89108J;
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle.putAll(bundle2);
                        bundle.putString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS, strSerializeStringObjectMap);
                        aVarM32171a.f89144I = bundle;
                        C13653e.f47630a.m17287D(new C25746y(aVarM32171a));
                    } else if (C13653e.f47634e == null) {
                        song.getTitle();
                    } else {
                        song.getTitle();
                    }
                    break;
                }
                break;
            default:
                ((ReplayFragment) this.f47624c).m18791d1().fetchPageData(this.f47623b, (String) this.f47625d);
                break;
        }
    }
}
