package com.apple.android.music.library;

import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.apple.android.music.library.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC12614a implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f44970b;

    public /* synthetic */ CallableC12614a(Object obj, int i10) {
        this.f44969a = i10;
        this.f44970b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f44969a) {
            case 0:
                return ((LibraryBaseViewModel) this.f44970b).lambda$getRefreshInstanceSingle$4();
            default:
                return Boolean.valueOf(((MediaLibrary) this.f44970b).isReady());
        }
    }
}
