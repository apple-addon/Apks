package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import kotlin.Unit;
import p446w0.H1;
import p446w0.N1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52131a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f52132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f52133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f52135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f52136f;

    public /* synthetic */ M(UIKitView.Companion companion, UIKitView uIKitView, O0.i iVar, p308oi.p pVar, int i10) {
        this.f52133c = companion;
        this.f52134d = uIKitView;
        this.f52135e = iVar;
        this.f52136f = pVar;
        this.f52132b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f52131a) {
            case 0:
                return UIKitView.Companion.RenderFrame$lambda$0((UIKitView.Companion) this.f52133c, (UIKitView) this.f52134d, (O0.i) this.f52135e, this.f52136f, this.f52132b, interfaceC6988n, num.intValue());
            default:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f52132b | 1);
                N1.d((p308oi.a) this.f52133c, (V0.f0) this.f52134d, (H1) this.f52135e, (H0.h) this.f52136f, interfaceC6988n, iM);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ M(p308oi.a aVar, V0.f0 f0Var, H1 h3, H0.h hVar, int i10) {
        this.f52133c = aVar;
        this.f52134d = f0Var;
        this.f52135e = h3;
        this.f52136f = hVar;
        this.f52132b = i10;
    }
}
