package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51917b;

    public /* synthetic */ g(int i10, p308oi.a aVar) {
        this.f51916a = i10;
        this.f51917b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f51916a) {
            case 0:
                return SMSScaffoldKt.SMSScaffold$lambda$5$lambda$4$lambda$3(this.f51917b);
            case 1:
                return VerifySMSViewKt.VerifyView$lambda$14$lambda$13(this.f51917b);
            default:
                this.f51917b.invoke();
                return Unit.f62964a;
        }
    }
}
