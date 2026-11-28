package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class OnDuplicatesDialogEvent extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f37807d;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(boolean z10);
    }

    public OnDuplicatesDialogEvent(int i10, int i11, a aVar) {
        super(f.a.DUPLICATES_DIALOG);
        this.f37805b = i10;
        this.f37806c = i11;
        this.f37807d = aVar;
    }
}
