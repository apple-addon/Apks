package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p170I.C2096b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p930wa.C24622n0;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C15968d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53247b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53248c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8529f f53249d;

    public /* synthetic */ C15968d(int i10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i11) {
        this.f53246a = 1;
        this.f53247b = i10;
        this.f53248c = interfaceC21222a;
        this.f53249d = interfaceC21222a2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f53246a) {
            case 0:
                return ModalDialogForBottomSheetKt.ModalDialogForBottomSheet$lambda$3((C2096b0) this.f53248c, (InterfaceC21237p) this.f53249d, this.f53247b, interfaceC25604n, num.intValue());
            case 1:
                num.getClass();
                int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                C24622n0.m30667b(this.f53247b, (InterfaceC21222a) this.f53248c, (InterfaceC21222a) this.f53249d, interfaceC25604n, iM16738m);
                return Unit.f64582a;
            default:
                num.intValue();
                C25520F.m31682b((C25545P0[]) this.f53248c, (InterfaceC21237p) this.f53249d, interfaceC25604n, C13017o.m16738m(this.f53247b | 1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C15968d(Object obj, InterfaceC21237p interfaceC21237p, int i10, int i11) {
        this.f53246a = i11;
        this.f53248c = obj;
        this.f53249d = interfaceC21237p;
        this.f53247b = i10;
    }
}
