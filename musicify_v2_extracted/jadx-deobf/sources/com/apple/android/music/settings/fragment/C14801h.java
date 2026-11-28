package com.apple.android.music.settings.fragment;

import com.apple.android.medialibrary.results.SVMediaError;
import p083Dh.InterfaceC0873e;
import p223Ka.C3256c;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14801h implements InterfaceC0873e<SVMediaError> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14798e f50567a;

    public C14801h(C14798e c14798e) {
        this.f50567a = c14798e;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(SVMediaError sVMediaError) throws Throwable {
        int i10 = C14798e.f50542Q;
        sVMediaError.code().toString();
        C14798e c14798e = this.f50567a;
        c14798e.f50552g.release();
        c14798e.f50552g = new C3256c(c14798e.getContext(), c14798e.f50546a);
        c14798e.m18974v1();
    }
}
