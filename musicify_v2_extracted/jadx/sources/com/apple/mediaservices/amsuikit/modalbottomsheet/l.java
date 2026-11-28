package com.apple.mediaservices.amsuikit.modalbottomsheet;

import java.util.List;
import kotlin.Unit;
import p453w7.Z;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51871d;

    public /* synthetic */ l(int i10, int i11, Object obj, Object obj2) {
        this.f51868a = i11;
        this.f51870c = obj;
        this.f51871d = obj2;
        this.f51869b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f51868a) {
            case 0:
                return NavigableModalBottomSheetKt.NavigationSheet$lambda$7((Comparable) this.f51870c, (p308oi.q) this.f51871d, this.f51869b, interfaceC6988n, num.intValue());
            default:
                num.intValue();
                Z.b(com.apple.android.music.library3.librarypin.o.m(this.f51869b | 1), (O0.i) this.f51870c, (List) this.f51871d, interfaceC6988n);
                return Unit.f62964a;
        }
    }
}
