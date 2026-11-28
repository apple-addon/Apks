package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsMediaApiRepositoryHolder;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance$delegate", "Lai/k;", "getInstance", "()Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "instance", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetRecommendationsMediaApiRepositoryHolder {
    public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder INSTANCE = null;
    private static final p020ai.k instance$delegate = null;

    static {
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder
            r0.<init>()
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE = r0
            Sa.n r0 = new Sa.n
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.instance$delegate = r0
            return
    }

    private WidgetRecommendationsMediaApiRepositoryHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl a() {
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl r0 = instance_delegate$lambda$0()
            return r0
    }

    private static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl instance_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl
            w9.a r1 = E.a.i()
            r0.<init>(r1)
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository getInstance() {
            r0 = this;
            ai.k r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.instance$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository) r0
            return r0
    }
}
