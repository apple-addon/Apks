package com.apple.android.music.download.events;

import java.lang.ref.WeakReference;
import p083Dh.InterfaceC0870b;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DownloadServiceProgressAvailableEvent {

    /* JADX INFO: renamed from: a */
    public WeakReference<InterfaceC0870b<InterfaceC23302c, Boolean>> f44258a;

    public DownloadServiceProgressAvailableEvent() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0870b<InterfaceC23302c, Boolean> m16328a() {
        return this.f44258a.get();
    }
}
