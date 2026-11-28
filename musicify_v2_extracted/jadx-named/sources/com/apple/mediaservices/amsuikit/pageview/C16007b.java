package com.apple.mediaservices.amsuikit.pageview;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p084Di.C0895r;
import p108F.C1185L;
import p151H0.C1852h;
import p389Sb.C5833B3;
import p418U.InterfaceC6502E;
import p731k8.C19841t1;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25536L;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16007b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53305c;

    public /* synthetic */ C16007b(Object obj, int i10, Object obj2) {
        this.f53303a = i10;
        this.f53304b = obj;
        this.f53305c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f53303a) {
            case 0:
                return PageViewKt.PageView$lambda$4$lambda$3((PageViewState) this.f53304b, (Context) this.f53305c, (C25549S) obj);
            case 1:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                C5833B3 c5833b3 = (C5833B3) this.f53304b;
                LazyColumn.mo8745b(c5833b3.f19609a.size(), null, new C0895r(c5833b3, 2), new C1852h(2039820996, new C19841t1(c5833b3, (InterfaceC21233l) this.f53305c, c5833b3), true));
                return Unit.f64582a;
            default:
                ((InterfaceC25536L) this.f53304b).mo31672v(obj);
                C1185L c1185l = (C1185L) this.f53305c;
                if (c1185l != null) {
                    c1185l.m2047d(obj);
                }
                return Unit.f64582a;
        }
    }
}
