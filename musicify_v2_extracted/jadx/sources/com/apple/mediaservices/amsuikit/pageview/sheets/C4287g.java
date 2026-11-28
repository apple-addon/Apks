package com.apple.mediaservices.amsuikit.pageview.sheets;

import kotlin.Unit;
import p446w0.C6442l;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4287g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52020a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f52021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O0.i f52022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f52023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f52024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f52025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f52026g;

    public /* synthetic */ C4287g(String str, String str2, O0.i iVar, p308oi.a aVar, int i10, int i11) {
        this.f52025f = str;
        this.f52026g = str2;
        this.f52022c = iVar;
        this.f52021b = aVar;
        this.f52023d = i10;
        this.f52024e = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52020a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return ErrorViewKt.ErrorViewContents$lambda$7((String) this.f52025f, (String) this.f52026g, this.f52022c, this.f52021b, this.f52023d, this.f52024e, interfaceC6988n, iIntValue);
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f52023d | 1);
                H0.h hVar = (H0.h) this.f52026g;
                C6442l.d(this.f52021b, this.f52022c, (S1.H) this.f52025f, hVar, (InterfaceC6988n) obj, iM, this.f52024e);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C4287g(p308oi.a aVar, O0.i iVar, S1.H h3, H0.h hVar, int i10, int i11) {
        this.f52021b = aVar;
        this.f52022c = iVar;
        this.f52025f = h3;
        this.f52026g = hVar;
        this.f52023d = i10;
        this.f52024e = i11;
    }
}
