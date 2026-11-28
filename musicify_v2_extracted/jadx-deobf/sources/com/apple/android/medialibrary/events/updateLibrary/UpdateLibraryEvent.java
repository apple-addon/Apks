package com.apple.android.medialibrary.events.updateLibrary;

import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class UpdateLibraryEvent {

    /* JADX INFO: renamed from: a */
    public int f38354a;

    /* JADX INFO: renamed from: b */
    public SVMediaError f38355b;

    /* JADX INFO: renamed from: c */
    public C10521h f38356c;

    public UpdateLibraryEvent(int i10) {
        this.f38354a = i10;
        this.f38355b = new SVMediaError(SVMediaError.EnumC10513a.NoError);
        this.f38356c = new C10521h(C10521h.a.NoReason);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m15051a() {
        int i10 = this.f38354a;
        return i10 == 50 || i10 == 51 || i10 == 30 || i10 == 31;
    }

    public UpdateLibraryEvent(int i10, SVMediaError sVMediaError, C10521h c10521h) {
        this.f38354a = i10;
        this.f38355b = sVMediaError;
        this.f38356c = c10521h;
    }
}
