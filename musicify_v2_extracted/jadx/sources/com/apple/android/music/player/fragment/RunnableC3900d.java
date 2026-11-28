package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3900d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46743b;

    public /* synthetic */ RunnableC3900d(Object obj, int i10) {
        this.f46742a = i10;
        this.f46743b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f46743b;
        switch (this.f46742a) {
            case 0:
                AbstractC3902e abstractC3902e = (AbstractC3902e) obj;
                if (abstractC3902e.getContext() != null) {
                    int i10 = AbstractC3902e.f46745k0;
                    if (!abstractC3902e.f46754h0) {
                        abstractC3902e.f46754h0 = abstractC3902e.W1();
                    }
                }
                break;
            default:
                ((p104ee.r) obj).i(false);
                break;
        }
    }
}
