package com.apple.android.music.mediaapi.models.mli;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\n\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;", "Ljava/io/Serializable;", "<init>", "()V", "selected", "", "Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "getSelected$annotations", "getSelected", "()[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "Selections", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReviewedSelectionsRequestBody implements Serializable {
    private final Selections[] selected = new Selections[0];

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "", "<init>", "()V", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Selections {
    }

    public final Selections[] getSelected() {
        return this.selected;
    }

    public static /* synthetic */ void getSelected$annotations() {
    }
}
