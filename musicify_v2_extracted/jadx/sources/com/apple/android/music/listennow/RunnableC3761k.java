package com.apple.android.music.listennow;

import android.view.Surface;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import p338q8.Me;

/* JADX INFO: renamed from: com.apple.android.music.listennow.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3761k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f45241c;

    public /* synthetic */ RunnableC3761k(Object obj, int i10, Object obj2) {
        this.f45239a = i10;
        this.f45240b = obj;
        this.f45241c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45239a) {
            case 0:
                Me me2 = (Me) this.f45241c;
                Integer numValueOf = Integer.valueOf(me2.f70585b0.getLineCount());
                ListenNowEpoxyController.C3737m c3737m = (ListenNowEpoxyController.C3737m) this.f45240b;
                c3737m.f45016b = numValueOf;
                if (c3737m.f45015a != null) {
                    c3737m.a(me2);
                }
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f45240b).lambda$renderedFirstFrame$5((Surface) this.f45241c);
                break;
        }
    }
}
