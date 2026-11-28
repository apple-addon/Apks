package com.apple.android.music.common;

import androidx.lifecycle.AbstractC9159b0;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.EnumC15503K;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p902ui.C23535f;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010%\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\"R\"\u0010&\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\"R\"\u0010)\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\"R\"\u0010,\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\"R\"\u0010/\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\r\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\"R\"\u00102\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\r\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\"R\"\u00105\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\r\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010\"R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b9\u0010\f\"\u0004\b:\u0010\u001eR.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\bB\u0010\r\u001a\u0004\bC\u0010\u000f¨\u0006D"}, m26487d2 = {"Lcom/apple/android/music/common/EmojiModel;", "Landroidx/lifecycle/b0;", "", "", "emojiList", "", "posXDp", "posYDp", "<init>", "(Ljava/util/List;II)V", "Ljava/util/List;", "getEmojiList", "()Ljava/util/List;", "I", "getPosYDp", "()I", "numberOfEmojis", "getNumberOfEmojis", "Lz0/t0;", "", "action", "Lz0/t0;", "getAction", "()Lz0/t0;", "setAction", "(Lz0/t0;)V", "Lui/f;", "mRandomXList", "getMRandomXList", "setMRandomXList", "(Ljava/util/List;)V", "animationVerticalDistance", "getAnimationVerticalDistance", "setAnimationVerticalDistance", "(I)V", "mBoxSize", "getMBoxSize", "setMBoxSize", "mSize", "getMSize", "setMSize", "mTextHeight", "getMTextHeight", "setMTextHeight", "mCompleteDuration", "getMCompleteDuration", "setMCompleteDuration", "mDurationMillis", "getMDurationMillis", "setMDurationMillis", "mScaleDurationMillis", "getMScaleDurationMillis", "setMScaleDurationMillis", "mScaleInDurationMillis", "getMScaleInDurationMillis", "setMScaleInDurationMillis", "mDelayMillis", "getMDelayMillis", "setMDelayMillis", "", "emojiMap", "Ljava/util/Map;", "getEmojiMap", "()Ljava/util/Map;", "setEmojiMap", "(Ljava/util/Map;)V", "textSize", "getTextSize", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private InterfaceC25623t0<Boolean> action;
    private int animationVerticalDistance;
    private final List<String> emojiList;
    private Map<Integer, String> emojiMap;
    private int mBoxSize;
    private int mCompleteDuration;
    private List<Integer> mDelayMillis;
    private int mDurationMillis;
    private List<C23535f> mRandomXList;
    private int mScaleDurationMillis;
    private int mScaleInDurationMillis;
    private int mSize;
    private int mTextHeight;
    private final int numberOfEmojis;
    private final int posYDp;
    private final int textSize;

    public EmojiModel(List<String> emojiList, int i10, int i11) {
        C19981l.m26525g(emojiList, "emojiList");
        this.emojiList = emojiList;
        this.posYDp = i11;
        this.numberOfEmojis = 6;
        this.action = C0558f.m1093h(Boolean.FALSE);
        ArrayList arrayList = new ArrayList(6);
        for (int i12 = 0; i12 < 6; i12++) {
            arrayList.add(new C23535f(i10 - 15, i10 + 15, 1));
        }
        this.mRandomXList = arrayList;
        this.animationVerticalDistance = C13449BR.friendsSetting;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.mBoxSize = AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.playlist_reactions_emojis_box_size);
        this.mSize = 70;
        this.mTextHeight = 90;
        this.mCompleteDuration = 2500;
        this.mDurationMillis = 950;
        this.mScaleDurationMillis = 930;
        this.mScaleInDurationMillis = C13449BR.text;
        this.mDelayMillis = C10076o.m14390t(0, 200, Integer.valueOf(C13449BR.sidePadding), Integer.valueOf(EnumC15503K.SMALLEST_WIDTH_TABLET), 800, Integer.valueOf(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        this.emojiMap = new LinkedHashMap();
        this.textSize = 30;
    }

    public final InterfaceC25623t0<Boolean> getAction() {
        return this.action;
    }

    public final int getAnimationVerticalDistance() {
        return this.animationVerticalDistance;
    }

    public final List<String> getEmojiList() {
        return this.emojiList;
    }

    public final Map<Integer, String> getEmojiMap() {
        return this.emojiMap;
    }

    public final int getMBoxSize() {
        return this.mBoxSize;
    }

    public final int getMCompleteDuration() {
        return this.mCompleteDuration;
    }

    public final List<Integer> getMDelayMillis() {
        return this.mDelayMillis;
    }

    public final int getMDurationMillis() {
        return this.mDurationMillis;
    }

    public final List<C23535f> getMRandomXList() {
        return this.mRandomXList;
    }

    public final int getMScaleDurationMillis() {
        return this.mScaleDurationMillis;
    }

    public final int getMScaleInDurationMillis() {
        return this.mScaleInDurationMillis;
    }

    public final int getMSize() {
        return this.mSize;
    }

    public final int getMTextHeight() {
        return this.mTextHeight;
    }

    public final int getNumberOfEmojis() {
        return this.numberOfEmojis;
    }

    public final int getPosYDp() {
        return this.posYDp;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final void setAction(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.action = interfaceC25623t0;
    }

    public final void setAnimationVerticalDistance(int i10) {
        this.animationVerticalDistance = i10;
    }

    public final void setEmojiMap(Map<Integer, String> map) {
        C19981l.m26525g(map, "<set-?>");
        this.emojiMap = map;
    }

    public final void setMBoxSize(int i10) {
        this.mBoxSize = i10;
    }

    public final void setMCompleteDuration(int i10) {
        this.mCompleteDuration = i10;
    }

    public final void setMDelayMillis(List<Integer> list) {
        C19981l.m26525g(list, "<set-?>");
        this.mDelayMillis = list;
    }

    public final void setMDurationMillis(int i10) {
        this.mDurationMillis = i10;
    }

    public final void setMRandomXList(List<C23535f> list) {
        C19981l.m26525g(list, "<set-?>");
        this.mRandomXList = list;
    }

    public final void setMScaleDurationMillis(int i10) {
        this.mScaleDurationMillis = i10;
    }

    public final void setMScaleInDurationMillis(int i10) {
        this.mScaleInDurationMillis = i10;
    }

    public final void setMSize(int i10) {
        this.mSize = i10;
    }

    public final void setMTextHeight(int i10) {
        this.mTextHeight = i10;
    }

    public /* synthetic */ EmojiModel(List list, int i10, int i11, int i12, C19976g c19976g) {
        this(list, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 750 : i11);
    }
}
