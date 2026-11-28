package com.apple.android.music.player.fragment;

import ee.C18297r;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13772d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48015b;

    public /* synthetic */ RunnableC13772d(Object obj, int i10) {
        this.f48014a = i10;
        this.f48015b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f48015b;
        switch (this.f48014a) {
            case 0:
                AbstractC13774e abstractC13774e = (AbstractC13774e) obj;
                if (abstractC13774e.getContext() != null) {
                    int i10 = AbstractC13774e.f48017k0;
                    if (!abstractC13774e.f48026h0) {
                        abstractC13774e.f48026h0 = abstractC13774e.mo17334W1();
                    }
                }
                break;
            default:
                ((C18297r) obj).m24320i(false);
                break;
        }
    }
}
