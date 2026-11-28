package com.apple.mediaservices.amsuikit.pageview.controls;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51915b;

    public /* synthetic */ f(int i10, p308oi.a aVar) {
        this.f51914a = i10;
        this.f51915b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f51914a) {
            case 0:
                return SMSScaffoldKt.SMSScaffold$lambda$5$lambda$1$lambda$0(this.f51915b);
            default:
                this.f51915b.invoke();
                return Unit.f62964a;
        }
    }
}
