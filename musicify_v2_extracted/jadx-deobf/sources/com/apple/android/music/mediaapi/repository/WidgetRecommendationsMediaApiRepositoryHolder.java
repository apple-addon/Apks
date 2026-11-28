package com.apple.android.music.mediaapi.repository;

import ai.C8535l;
import ai.InterfaceC8534k;
import kotlin.Metadata;
import p087E.C0911a;
import p388Sa.C5809n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance$delegate", "Lai/k;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WidgetRecommendationsMediaApiRepositoryHolder {
    public static final WidgetRecommendationsMediaApiRepositoryHolder INSTANCE = new WidgetRecommendationsMediaApiRepositoryHolder();

    /* JADX INFO: renamed from: instance$delegate, reason: from kotlin metadata */
    private static final InterfaceC8534k instance = C8535l.m11031b(new C5809n(3));

    private WidgetRecommendationsMediaApiRepositoryHolder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WidgetRecommendationsRepositoryImpl instance_delegate$lambda$0() {
        return new WidgetRecommendationsRepositoryImpl(C0911a.m1577i());
    }

    public final WidgetRecommendationsRepository getInstance() {
        return (WidgetRecommendationsRepository) instance.getValue();
    }
}
