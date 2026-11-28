package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import p022B0.C0214e;
import p108F.AbstractC1196X;
import p253M0.AbstractC3591x;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15413a0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52217a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52218b;

    public /* synthetic */ C15413a0(C15419c0 c15419c0, int i10) {
        this.f52217a = 0;
        this.f52218b = c15419c0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063 A[LOOP:0: B:9:0x0024->B:23:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0098 A[SYNTHETIC] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52217a) {
            case 0:
                ((Integer) obj2).getClass();
                C15416b0.m19257b((C15419c0) this.f52218b, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                return UIKitNavigationBarKt.m19983x5219335b((AnimationSpec) this.f52218b, (Pair) obj, (Pair) obj2);
            default:
                Set set = (Set) obj;
                if (set instanceof C0214e) {
                    AbstractC1196X<T> abstractC1196X = ((C0214e) set).f741a;
                    Object[] objArr = abstractC1196X.f3565b;
                    long[] jArr = abstractC1196X.f3564a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                int i12 = 0;
                                while (true) {
                                    if (i12 < i11) {
                                        if ((255 & j10) < 128) {
                                            Object obj3 = objArr[(i10 << 3) + i12];
                                            if (!(obj3 instanceof AbstractC3591x) || ((AbstractC3591x) obj3).m5575h(4)) {
                                            }
                                        }
                                        j10 >>= 8;
                                        i12++;
                                    } else if (i11 == 8) {
                                        if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                            } else if (i10 != length) {
                                i10++;
                            }
                        }
                        ((C4677c) this.f52218b).mo6950e(set);
                    }
                } else {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (Object obj4 : set2) {
                            if (!(obj4 instanceof AbstractC3591x) || ((AbstractC3591x) obj4).m5575h(4)) {
                                ((C4677c) this.f52218b).mo6950e(set);
                            }
                        }
                    }
                }
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C15413a0(Object obj, int i10) {
        this.f52217a = i10;
        this.f52218b = obj;
    }
}
