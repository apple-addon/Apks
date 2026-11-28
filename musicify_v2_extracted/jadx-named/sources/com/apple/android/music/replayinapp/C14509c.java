package com.apple.android.music.replayinapp;

import android.graphics.Bitmap;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p408Ta.C6395Y;
import p477X.InterfaceC7523K;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14509c implements InterfaceC21239r<InterfaceC7523K, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Comparison> f49861a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<MediaEntity> f49862b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f49863c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<Bitmap> f49864d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<Bitmap> f49865e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f49866f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<EnumC14507a, Unit> f49867g;

    /* JADX WARN: Multi-variable type inference failed */
    public C14509c(List<Comparison> list, List<? extends MediaEntity> list2, int i10, List<Bitmap> list3, List<Bitmap> list4, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC21233l<? super EnumC14507a, Unit> interfaceC21233l2) {
        this.f49861a = list;
        this.f49862b = list2;
        this.f49863c = i10;
        this.f49864d = list3;
        this.f49865e = list4;
        this.f49866f = interfaceC21233l;
        this.f49867g = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC7523K interfaceC7523K, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        InterfaceC7523K HorizontalPager = interfaceC7523K;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num2.intValue();
        C19981l.m26525g(HorizontalPager, "$this$HorizontalPager");
        Comparison comparison = this.f49861a.get(iIntValue);
        List<MediaEntity> list = this.f49862b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MusicSummaries) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (C19981l.m26521c(((MusicSummaries) obj2).getType(), comparison.getType())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() == 2) {
            MusicSummaries musicSummaries = (MusicSummaries) arrayList2.get(0);
            MusicSummaries musicSummaries2 = (MusicSummaries) arrayList2.get(1);
            String title = comparison.getTitle();
            String type = comparison.getType();
            interfaceC25604n2.mo31810P(1871512681);
            boolean zMo31797C = interfaceC25604n2.mo31797C(comparison);
            InterfaceC21233l<EnumC14507a, Unit> interfaceC21233l = this.f49867g;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(interfaceC21233l);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6395Y(comparison, 3, interfaceC21233l);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            List<Bitmap> list2 = this.f49864d;
            List<Bitmap> list3 = this.f49865e;
            InterfaceC21233l<MediaEntity, Unit> interfaceC21233l2 = this.f49866f;
            C24637v.m30674c(title, type, musicSummaries, musicSummaries2, this.f49863c, list2, list3, interfaceC21233l2, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
