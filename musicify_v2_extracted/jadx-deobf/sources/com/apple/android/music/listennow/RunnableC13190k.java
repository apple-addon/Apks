package com.apple.android.music.listennow;

import android.view.Surface;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import p829q8.AbstractC22088Me;

/* JADX INFO: renamed from: com.apple.android.music.listennow.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC13190k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f46473a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f46474b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f46475c;

    public /* synthetic */ RunnableC13190k(Object obj, int i10, Object obj2) {
        this.f46473a = i10;
        this.f46474b = obj;
        this.f46475c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46473a) {
            case 0:
                AbstractC22088Me abstractC22088Me = (AbstractC22088Me) this.f46475c;
                Integer numValueOf = Integer.valueOf(abstractC22088Me.f72293b0.getLineCount());
                ListenNowEpoxyController.C13108m c13108m = (ListenNowEpoxyController.C13108m) this.f46474b;
                c13108m.f46248b = numValueOf;
                if (c13108m.f46247a != null) {
                    c13108m.m16818a(abstractC22088Me);
                }
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f46474b).lambda$renderedFirstFrame$5((Surface) this.f46475c);
                break;
        }
    }
}
