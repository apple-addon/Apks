package com.apple.mediaservices.amsuikit.ui.components;

import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4346c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f52272b;

    public /* synthetic */ C4346c(int i10, p308oi.a aVar) {
        this.f52271a = i10;
        this.f52272b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f52271a) {
            case 0:
                return AppleDialogKt.AppleDialog$lambda$1$lambda$0(this.f52272b);
            default:
                this.f52272b.invoke();
                return Unit.f62964a;
        }
    }
}
