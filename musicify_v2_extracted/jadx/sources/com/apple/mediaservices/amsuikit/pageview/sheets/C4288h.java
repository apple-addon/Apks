package com.apple.mediaservices.amsuikit.pageview.sheets;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p446w0.i6;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4288h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52027a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f52031e;

    public /* synthetic */ C4288h(String str, p308oi.a aVar, p308oi.a aVar2, int i10) {
        this.f52029c = str;
        this.f52030d = aVar;
        this.f52031e = aVar2;
        this.f52028b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52027a) {
            case 0:
                return ErrorViewKt.ErrorView$lambda$3((String) this.f52029c, (p308oi.a) this.f52030d, (p308oi.a) this.f52031e, this.f52028b, (InterfaceC6988n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f52028b | 1);
                H0.h hVar = (H0.h) this.f52031e;
                p466x0.K.c((i6) this.f52029c, (InterfaceC7000t0) this.f52030d, hVar, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C4288h(i6 i6Var, InterfaceC7000t0 interfaceC7000t0, H0.h hVar, int i10) {
        this.f52029c = i6Var;
        this.f52030d = interfaceC7000t0;
        this.f52031e = hVar;
        this.f52028b = i10;
    }
}
