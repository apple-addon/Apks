package p437V;

import android.os.Bundle;
import bi.C10055G;
import bi.C10076o;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0314f0;
import p051C7.C0564a;
import p151H0.C1852h;
import p282N8.InterfaceC3945q;
import p408Ta.C6407f;
import p418U.InterfaceC6502E;
import p478X0.InterfaceC7570g;
import p710j8.C19329C;
import p731k8.C19757W;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p948x7.C24917b;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: V.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6905F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23275a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23276b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23277c;

    public /* synthetic */ C6905F(Object obj, int i10, Object obj2) {
        this.f23275a = i10;
        this.f23276b = obj;
        this.f23277c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.apple.android.music.collection2.fragment.k] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.apple.android.music.collection2.fragment.l] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f23277c;
        Object obj3 = this.f23276b;
        switch (this.f23275a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                C6901B c6901b = (C6901B) obj3;
                int iM9312e = c6901b.f23336e.m9312e(iIntValue);
                C6900A c6900a = (C6900A) obj2;
                return c6900a.m9277C(iIntValue, 0, iM9312e, c6900a.f23260d, c6901b.m9299a(0, iM9312e));
            case 1:
                InterfaceC7570g colorBlob = (InterfaceC7570g) obj;
                C19981l.m26525g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                colorBlob.mo10027a(((Number) pair.getFirst()).floatValue() * (-0.225f), (((Number) pair.getSecond()).floatValue() * (-((C6407f) obj2).f21555c.m8661b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.35f)));
                colorBlob.mo10028b(1.25f, 0.7f, colorBlob.mo10034t());
                return Unit.f64582a;
            case 2:
                InterfaceC6502E AlbumPageContent = (InterfaceC6502E) obj;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(AlbumPageContent, "$this$AlbumPageContent");
                final AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                C0314f0 c0314f0 = new C0314f0(albumPageFragment, 3);
                ?? r10 = new InterfaceC21238q() { // from class: com.apple.android.music.collection2.fragment.k
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        int iIntValue2 = ((Integer) obj4).intValue();
                        List<? extends MediaEntity> entities = (List) obj5;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj6;
                        int i11 = AlbumPageFragment.f40849k;
                        C19981l.m26525g(entities, "entities");
                        C19981l.m26525g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        albumPageFragment.onLockupClicked(iIntValue2, entities, bundle);
                        return Unit.f64582a;
                    }
                };
                ?? r11 = new InterfaceC21237p() { // from class: com.apple.android.music.collection2.fragment.l
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj4, Object obj5) {
                        int iIntValue2 = ((Integer) obj4).intValue();
                        List<? extends MediaEntity> entities = (List) obj5;
                        int i11 = AlbumPageFragment.f40849k;
                        C19981l.m26525g(entities, "entities");
                        albumPageFragment.onLockupLongClicked(iIntValue2, entities, null);
                        return Unit.f64582a;
                    }
                };
                List sortedViews = (List) obj3;
                C19981l.m26525g(sortedViews, "sortedViews");
                if (!sortedViews.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : sortedViews) {
                        if (!((C0564a) obj4).f1913c.isEmpty()) {
                            arrayList.add(obj4);
                        }
                    }
                    int i11 = 0;
                    for (Object obj5 : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        C0564a c0564a = (C0564a) obj5;
                        InterfaceC6502E.m8744f(AlbumPageContent, C0001b.m5e("related:", c0564a.f1911a), new C1852h(505757050, new C24917b(c0564a, i11, arrayList, c0314f0, r10, r11), true), 2);
                        i11 = i12;
                    }
                }
                return Unit.f64582a;
            case 3:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) obj2;
                if (((Boolean) ((InterfaceC25623t0) obj3).getValue()).booleanValue()) {
                    C13332c.m16938i(interfaceC3945q, C10055G.m14318o(new Pair(Event.PAGE_DISPLAY_TYPE, "cardView")));
                } else {
                    C13332c.m16938i(interfaceC3945q, null);
                }
                return new C19757W();
            default:
                ((ConcertHubLocationPickerFragment.C12210b) obj3).invoke((C19329C) obj, (InterfaceC21222a) obj2);
                return Unit.f64582a;
        }
    }
}
