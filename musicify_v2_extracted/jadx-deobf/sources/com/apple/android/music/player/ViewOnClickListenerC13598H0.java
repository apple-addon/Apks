package com.apple.android.music.player;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.playback.MediaSessionConstants;
import p196J4.C2775r4;
import p196J4.C2806x;
import p692ia.C19132a;

/* JADX INFO: renamed from: com.apple.android.music.player.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC13598H0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47226a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f47226a) {
            case 0:
                C13606L0.f47246a.getClass();
                C2806x c2806x = C19132a.f61314f;
                if (c2806x != null) {
                    Bundle bundle = Bundle.EMPTY;
                    c2806x.m4128q0(new C2775r4(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION, bundle), bundle);
                }
                break;
        }
    }
}
