package com.apple.android.music.mediaapi.models.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\n\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;", "Ljava/io/Serializable;", "<init>", "()V", "selected", "", "Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "getSelected$annotations", "getSelected", "()[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "Selections", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReviewedSelectionsRequestBody implements java.io.Serializable {
    private final com.apple.android.music.mediaapi.models.mli.ReviewedSelectionsRequestBody.Selections[] selected;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;", "", "<init>", "()V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Selections {
        public Selections() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public ReviewedSelectionsRequestBody() {
            r1 = this;
            r1.<init>()
            r0 = 0
            com.apple.android.music.mediaapi.models.mli.ReviewedSelectionsRequestBody$Selections[] r0 = new com.apple.android.music.mediaapi.models.mli.ReviewedSelectionsRequestBody.Selections[r0]
            r1.selected = r0
            return
    }

    public static /* synthetic */ void getSelected$annotations() {
            return
    }

    public final com.apple.android.music.mediaapi.models.mli.ReviewedSelectionsRequestBody.Selections[] getSelected() {
            r0 = this;
            com.apple.android.music.mediaapi.models.mli.ReviewedSelectionsRequestBody$Selections[] r0 = r0.selected
            return r0
    }
}
