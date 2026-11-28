package com.apple.android.music.library;

import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43744b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f43743a = i10;
        this.f43744b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f43743a) {
            case 0:
                return ((LibraryBaseViewModel) this.f43744b).lambda$getRefreshInstanceSingle$4();
            default:
                return Boolean.valueOf(((MediaLibrary) this.f43744b).isReady());
        }
    }
}
