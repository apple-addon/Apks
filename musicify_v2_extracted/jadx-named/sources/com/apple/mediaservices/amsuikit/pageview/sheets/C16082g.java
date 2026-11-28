package com.apple.mediaservices.amsuikit.pageview.sheets;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p379S1.C5684H;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24133l;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16082g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53433a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53434b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4280i f53435c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f53436d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f53437e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f53438f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f53439g;

    public /* synthetic */ C16082g(String str, String str2, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, int i10, int i11) {
        this.f53438f = str;
        this.f53439g = str2;
        this.f53435c = interfaceC4280i;
        this.f53434b = interfaceC21222a;
        this.f53436d = i10;
        this.f53437e = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53433a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return ErrorViewKt.ErrorViewContents$lambda$7((String) this.f53438f, (String) this.f53439g, this.f53435c, this.f53434b, this.f53436d, this.f53437e, interfaceC25604n, iIntValue);
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f53436d | 1);
                C1852h c1852h = (C1852h) this.f53439g;
                C24133l.m30392d(this.f53434b, this.f53435c, (C5684H) this.f53438f, c1852h, (InterfaceC25604n) obj, iM16738m, this.f53437e);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C16082g(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, C5684H c5684h, C1852h c1852h, int i10, int i11) {
        this.f53434b = interfaceC21222a;
        this.f53435c = interfaceC4280i;
        this.f53438f = c5684h;
        this.f53439g = c1852h;
        this.f53436d = i10;
        this.f53437e = i11;
    }
}
