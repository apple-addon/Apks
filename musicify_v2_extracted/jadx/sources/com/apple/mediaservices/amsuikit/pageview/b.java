package com.apple.mediaservices.amsuikit.pageview;

import Sb.B3;
import U.E;
import android.content.Context;
import kotlin.Unit;
import p221k8.C5228t1;
import p506z0.L;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51892c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f51890a = i10;
        this.f51891b = obj;
        this.f51892c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f51890a) {
            case 0:
                return PageViewKt.PageView$lambda$4$lambda$3((PageViewState) this.f51891b, (Context) this.f51892c, (S) obj);
            case 1:
                E LazyColumn = (E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                B3 b10 = (B3) this.f51891b;
                LazyColumn.b(b10.f19361a.size(), null, new Di.r(b10, 2), new H0.h(2039820996, new C5228t1(b10, (p308oi.l) this.f51892c, b10), true));
                return Unit.f62964a;
            default:
                ((L) this.f51891b).v(obj);
                F.L l = (F.L) this.f51892c;
                if (l != null) {
                    l.d(obj);
                }
                return Unit.f62964a;
        }
    }
}
