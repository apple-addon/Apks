package com.apple.android.music.mediaapi.repository;

import Sa.C2140n;
import kotlin.Metadata;
import p020ai.k;
import p020ai.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance$delegate", "Lai/k;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetRecommendationsMediaApiRepositoryHolder {
    public static final WidgetRecommendationsMediaApiRepositoryHolder INSTANCE = new WidgetRecommendationsMediaApiRepositoryHolder();

    /* JADX INFO: renamed from: instance$delegate, reason: from kotlin metadata */
    private static final k instance = l.b(new C2140n(3));

    private WidgetRecommendationsMediaApiRepositoryHolder() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WidgetRecommendationsRepositoryImpl instance_delegate$lambda$0() {
        return new WidgetRecommendationsRepositoryImpl(E.a.i());
    }

    public final WidgetRecommendationsRepository getInstance() {
        return (WidgetRecommendationsRepository) instance.getValue();
    }
}
