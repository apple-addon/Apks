package com.apple.android.music.common.views;

import androidx.databinding.InterfaceC8879h;
import kotlin.Unit;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12165w extends InterfaceC8879h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC8879h f43879a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43880b;

    public C12165w(InterfaceC8879h interfaceC8879h, C4111l c4111l) {
        this.f43879a = interfaceC8879h;
        this.f43880b = c4111l;
    }

    @Override // androidx.databinding.InterfaceC8879h.a
    /* JADX INFO: renamed from: a */
    public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
        if (i10 == 363) {
            this.f43879a.removeOnPropertyChangedCallback(this);
            this.f43880b.resumeWith(Unit.f64582a);
        }
    }
}
