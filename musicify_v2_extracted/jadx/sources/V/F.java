package V;

import Ba.f0;
import Ta.C2381f;
import android.os.Bundle;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22985c;

    public /* synthetic */ F(Object obj, int i10, Object obj2) {
        this.f22983a = i10;
        this.f22984b = obj;
        this.f22985c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.apple.android.music.collection2.fragment.k] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.apple.android.music.collection2.fragment.l] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f22985c;
        Object obj3 = this.f22984b;
        switch (this.f22983a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                B b10 = (B) obj3;
                int iE = b10.f23041e.e(iIntValue);
                A a10 = (A) obj2;
                return a10.C(iIntValue, 0, iE, a10.f22968d, b10.a(0, iE));
            case 1:
                X0.g colorBlob = (X0.g) obj;
                kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                colorBlob.a(((Number) pair.getFirst()).floatValue() * (-0.225f), (((Number) pair.getSecond()).floatValue() * (-((C2381f) obj2).f21290c.b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.35f)));
                colorBlob.b(1.25f, 0.7f, colorBlob.t());
                return Unit.f62964a;
            case 2:
                U.E AlbumPageContent = (U.E) obj;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(AlbumPageContent, "$this$AlbumPageContent");
                final AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                f0 f0Var = new f0(albumPageFragment, 3);
                ?? r10 = new p308oi.q() { // from class: com.apple.android.music.collection2.fragment.k
                    @Override // p308oi.q
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        int iIntValue2 = ((Integer) obj4).intValue();
                        List<? extends MediaEntity> entities = (List) obj5;
                        ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj6;
                        int i11 = AlbumPageFragment.f39671k;
                        kotlin.jvm.internal.l.g(entities, "entities");
                        kotlin.jvm.internal.l.g(targetType, "targetType");
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                        albumPageFragment.onLockupClicked(iIntValue2, entities, bundle);
                        return Unit.f62964a;
                    }
                };
                ?? r11 = new p308oi.p() { // from class: com.apple.android.music.collection2.fragment.l
                    @Override // p308oi.p
                    public final Object invoke(Object obj4, Object obj5) {
                        int iIntValue2 = ((Integer) obj4).intValue();
                        List<? extends MediaEntity> entities = (List) obj5;
                        int i11 = AlbumPageFragment.f39671k;
                        kotlin.jvm.internal.l.g(entities, "entities");
                        albumPageFragment.onLockupLongClicked(iIntValue2, entities, null);
                        return Unit.f62964a;
                    }
                };
                List sortedViews = (List) obj3;
                kotlin.jvm.internal.l.g(sortedViews, "sortedViews");
                if (!sortedViews.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : sortedViews) {
                        if (!((C7.a) obj4).f1917c.isEmpty()) {
                            arrayList.add(obj4);
                        }
                    }
                    int i11 = 0;
                    for (Object obj5 : arrayList) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        C7.a aVar = (C7.a) obj5;
                        U.E.f(AlbumPageContent, A.b.e("related:", aVar.f1915a), new H0.h(505757050, new x7.b(aVar, i11, arrayList, f0Var, r10, r11), true), 2);
                        i11 = i12;
                    }
                }
                return Unit.f62964a;
            case 3:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                N8.q qVar = (N8.q) obj2;
                if (((Boolean) ((InterfaceC7000t0) obj3).getValue()).booleanValue()) {
                    com.apple.android.music.metrics.c.i(qVar, p042bi.G.o(new Pair(Event.PAGE_DISPLAY_TYPE, "cardView")));
                } else {
                    com.apple.android.music.metrics.c.i(qVar, null);
                }
                return new p221k8.W();
            default:
                ((ConcertHubLocationPickerFragment.b) obj3).invoke((p200j8.C) obj, (p308oi.a) obj2);
                return Unit.f62964a;
        }
    }
}
