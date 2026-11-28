package com.apple.android.medialibrary.events.updateLibrary;

import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class UpdateLibraryEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SVMediaError f37762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f37763c;

    public UpdateLibraryEvent(int i10) {
        this.f37761a = i10;
        this.f37762b = new SVMediaError(SVMediaError.a.NoError);
        this.f37763c = new h(h.a.NoReason);
    }

    public final boolean a() {
        int i10 = this.f37761a;
        return i10 == 50 || i10 == 51 || i10 == 30 || i10 == 31;
    }

    public UpdateLibraryEvent(int i10, SVMediaError sVMediaError, h hVar) {
        this.f37761a = i10;
        this.f37762b = sVMediaError;
        this.f37763c = hVar;
    }
}
