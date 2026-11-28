package com.apple.android.music.player;

import android.os.Bundle;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.replay.ReplayFragment;
import java.util.Map;

/* JADX INFO: renamed from: com.apple.android.music.player.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3888d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46354d;

    public /* synthetic */ RunnableC3888d(Object obj, String str, Object obj2, int i10) {
        this.f46351a = i10;
        this.f46353c = obj;
        this.f46352b = str;
        this.f46354d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46351a) {
            case 0:
                Song song = (Song) this.f46353c;
                Map<String, Object> editorialVideos = song.getEditorialVideos();
                if (editorialVideos != null && (!editorialVideos.isEmpty())) {
                    C3890e.a aVar = C3890e.f46363e;
                    if (kotlin.jvm.internal.l.c(this.f46352b, aVar != null ? aVar.f46370a : null)) {
                        String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(song.getEditorialVideos());
                        p509z3.y yVar = (p509z3.y) this.f46354d;
                        z3.y.a aVarA = yVar.a();
                        Bundle bundle = new Bundle();
                        Bundle bundle2 = yVar.f87167J;
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle.putAll(bundle2);
                        bundle.putString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS, strSerializeStringObjectMap);
                        aVarA.f87201I = bundle;
                        C3890e.f46359a.D(new p509z3.y(aVarA));
                    } else if (C3890e.f46363e == null) {
                        song.getTitle();
                    } else {
                        song.getTitle();
                    }
                    break;
                }
                break;
            default:
                ((ReplayFragment) this.f46353c).d1().fetchPageData(this.f46352b, (String) this.f46354d);
                break;
        }
    }
}
