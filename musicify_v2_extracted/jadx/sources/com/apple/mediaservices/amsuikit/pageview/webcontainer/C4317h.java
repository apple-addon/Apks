package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4317h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52180b;

    public /* synthetic */ C4317h(Object obj, int i10) {
        this.f52179a = i10;
        this.f52180b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = this.f52179a;
        Object obj2 = this.f52180b;
        switch (i10) {
            case 0:
                return UIKitActivityIndicatorView.AnonymousClass1.invoke$lambda$1$lambda$0((String) obj2, (p447w1.L) obj);
            default:
                return UIKitWebView.AnonymousClass2.invoke$lambda$3$lambda$2((Y0.e) obj2, (X0.c) obj);
        }
    }
}
