package com.apple.android.music.player;

import J4.C1483x;
import J4.r4;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.playback.MediaSessionConstants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class H0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45961a;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f45961a) {
            case 0:
                L0.f45981a.getClass();
                C1483x c1483x = p182ia.a.f59746f;
                if (c1483x != null) {
                    Bundle bundle = Bundle.EMPTY;
                    c1483x.q0(new r4(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION, bundle), bundle);
                }
                break;
        }
    }
}
