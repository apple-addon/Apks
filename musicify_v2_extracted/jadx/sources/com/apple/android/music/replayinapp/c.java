package com.apple.android.music.replayinapp;

import Ta.Y;
import X.K;
import android.graphics.Bitmap;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements p308oi.r<K, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Comparison> f48503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f48504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f48506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f48507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<MediaEntity, Unit> f48508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<a, Unit> f48509g;

    /* JADX WARN: Multi-variable type inference failed */
    public c(List<Comparison> list, List<? extends MediaEntity> list2, int i10, List<Bitmap> list3, List<Bitmap> list4, p308oi.l<? super MediaEntity, Unit> lVar, p308oi.l<? super a, Unit> lVar2) {
        this.f48503a = list;
        this.f48504b = list2;
        this.f48505c = i10;
        this.f48506d = list3;
        this.f48507e = list4;
        this.f48508f = lVar;
        this.f48509g = lVar2;
    }

    @Override // p308oi.r
    public final Unit invoke(K k10, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        K HorizontalPager = k10;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num2.intValue();
        kotlin.jvm.internal.l.g(HorizontalPager, "$this$HorizontalPager");
        Comparison comparison = this.f48503a.get(iIntValue);
        List<MediaEntity> list = this.f48504b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof MusicSummaries) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (kotlin.jvm.internal.l.c(((MusicSummaries) obj2).getType(), comparison.getType())) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.size() == 2) {
            MusicSummaries musicSummaries = (MusicSummaries) arrayList2.get(0);
            MusicSummaries musicSummaries2 = (MusicSummaries) arrayList2.get(1);
            String title = comparison.getTitle();
            String type = comparison.getType();
            interfaceC6988n2.P(1871512681);
            boolean zC = interfaceC6988n2.C(comparison);
            p308oi.l<a, Unit> lVar = this.f48509g;
            boolean zO = zC | interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new Y(comparison, 3, lVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            List<Bitmap> list2 = this.f48506d;
            List<Bitmap> list3 = this.f48507e;
            p308oi.l<MediaEntity, Unit> lVar2 = this.f48508f;
            C6703v.c(title, type, musicSummaries, musicSummaries2, this.f48505c, list2, list3, lVar2, (p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
