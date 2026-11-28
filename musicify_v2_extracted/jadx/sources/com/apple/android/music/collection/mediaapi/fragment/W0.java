package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class W0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39048b;

    public /* synthetic */ W0(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f39047a = i10;
        this.f39048b = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f39047a) {
            case 0:
                this.f39048b.setValue(Boolean.FALSE);
                return Unit.f62964a;
            default:
                return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$6$lambda$5(this.f39048b);
        }
    }
}
