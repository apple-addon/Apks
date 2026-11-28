package com.apple.mediaservices.amsuikit.modalbottomsheet;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p927w7.C24345Z;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C15976l implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53282c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53283d;

    public /* synthetic */ C15976l(int i10, int i11, Object obj, Object obj2) {
        this.f53280a = i11;
        this.f53282c = obj;
        this.f53283d = obj2;
        this.f53281b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f53280a) {
            case 0:
                return NavigableModalBottomSheetKt.NavigationSheet$lambda$7((Comparable) this.f53282c, (InterfaceC21238q) this.f53283d, this.f53281b, interfaceC25604n, num.intValue());
            default:
                num.intValue();
                C24345Z.m30546b(C13017o.m16738m(this.f53281b | 1), (InterfaceC4280i) this.f53282c, (List) this.f53283d, interfaceC25604n);
                return Unit.f64582a;
        }
    }
}
