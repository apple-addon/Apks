package com.apple.android.music.library3;

import androidx.lifecycle.InterfaceC9131C;
import p087E.C0911a;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: com.apple.android.music.library3.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13046z extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC9131C f46050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryComposeContentFragment f46051b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C13046z(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC9131C interfaceC9131C) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f46050a = interfaceC9131C;
        this.f46051b = libraryComposeContentFragment;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        C4101g.m6221c(C0911a.m1575g(this.f46050a), null, null, new C13042x(this.f46051b, th2, null), 3);
    }
}
