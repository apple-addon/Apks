package com.apple.android.music.common.views;

import com.google.android.gms.internal.cast.C16708b0;
import com.google.android.gms.internal.cast.C16726d0;
import ne.C20856m;
import p582ce.C10312e;
import p582ce.C10317j;

/* JADX INFO: renamed from: com.apple.android.music.common.views.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC12123b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f43758b;

    public /* synthetic */ RunnableC12123b(Object obj, int i10) {
        this.f43757a = i10;
        this.f43758b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43757a) {
            case 0:
                AutosizeTextView autosizeTextView = (AutosizeTextView) this.f43758b;
                autosizeTextView.setText(autosizeTextView.f43394W);
                break;
            default:
                C16726d0 c16726d0 = (C16726d0) this.f43758b;
                c16726d0.getClass();
                C16708b0 c16708b0 = new C16708b0(c16726d0);
                C10317j c10317j = c16726d0.f54546g;
                C20856m.m27427h(c10317j);
                c10317j.m14802a(c16708b0, C10312e.class);
                break;
        }
    }
}
