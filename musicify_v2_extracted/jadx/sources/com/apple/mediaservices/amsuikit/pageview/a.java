package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f51886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f51888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f51889f;

    public /* synthetic */ a(Object obj, p308oi.a aVar, O0.i iVar, int i10, int i11, int i12) {
        this.f51884a = i12;
        this.f51889f = obj;
        this.f51885b = aVar;
        this.f51886c = iVar;
        this.f51887d = i10;
        this.f51888e = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51884a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return PageViewKt.PageView$lambda$0((PageViewState) this.f51889f, this.f51885b, this.f51886c, this.f51887d, this.f51888e, interfaceC6988n, iIntValue);
            default:
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                return AppleDialogKt.AppleDialog$lambda$2((String) this.f51889f, this.f51885b, this.f51886c, this.f51887d, this.f51888e, interfaceC6988n2, iIntValue2);
        }
    }
}
