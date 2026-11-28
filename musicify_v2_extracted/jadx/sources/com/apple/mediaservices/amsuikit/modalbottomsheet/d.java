package com.apple.mediaservices.amsuikit.modalbottomsheet;

import I.C1230b0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p456wa.C6693n0;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f51835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f51837d;

    public /* synthetic */ d(int i10, p308oi.a aVar, p308oi.a aVar2, int i11) {
        this.f51834a = 1;
        this.f51835b = i10;
        this.f51836c = aVar;
        this.f51837d = aVar2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f51834a) {
            case 0:
                return ModalDialogForBottomSheetKt.ModalDialogForBottomSheet$lambda$3((C1230b0) this.f51836c, (p308oi.p) this.f51837d, this.f51835b, interfaceC6988n, num.intValue());
            case 1:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(BR.thumbnailBGColor);
                C6693n0.b(this.f51835b, (p308oi.a) this.f51836c, (p308oi.a) this.f51837d, interfaceC6988n, iM);
                return Unit.f62964a;
            default:
                num.intValue();
                F.b((P0[]) this.f51836c, (p308oi.p) this.f51837d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f51835b | 1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ d(Object obj, p308oi.p pVar, int i10, int i11) {
        this.f51834a = i11;
        this.f51836c = obj;
        this.f51837d = pVar;
        this.f51835b = i10;
    }
}
