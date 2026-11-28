package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010%\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\"R\"\u0010&\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010\"R\"\u0010)\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\r\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\"R\"\u0010,\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\r\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\"R\"\u0010/\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\r\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\"R\"\u00102\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\r\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010\"R\"\u00105\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\r\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010\"R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\n\u001a\u0004\b9\u0010\f\"\u0004\b:\u0010\u001eR.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u00058\u0006X\u0086D¢\u0006\f\n\u0004\bB\u0010\r\u001a\u0004\bC\u0010\u000f¨\u0006D"}, d2 = {"Lcom/apple/android/music/common/EmojiModel;", "Landroidx/lifecycle/b0;", "", "", "emojiList", "", "posXDp", "posYDp", "<init>", "(Ljava/util/List;II)V", "Ljava/util/List;", "getEmojiList", "()Ljava/util/List;", "I", "getPosYDp", "()I", "numberOfEmojis", "getNumberOfEmojis", "Lz0/t0;", "", "action", "Lz0/t0;", "getAction", "()Lz0/t0;", "setAction", "(Lz0/t0;)V", "Lui/f;", "mRandomXList", "getMRandomXList", "setMRandomXList", "(Ljava/util/List;)V", "animationVerticalDistance", "getAnimationVerticalDistance", "setAnimationVerticalDistance", "(I)V", "mBoxSize", "getMBoxSize", "setMBoxSize", "mSize", "getMSize", "setMSize", "mTextHeight", "getMTextHeight", "setMTextHeight", "mCompleteDuration", "getMCompleteDuration", "setMCompleteDuration", "mDurationMillis", "getMDurationMillis", "setMDurationMillis", "mScaleDurationMillis", "getMScaleDurationMillis", "setMScaleDurationMillis", "mScaleInDurationMillis", "getMScaleInDurationMillis", "setMScaleInDurationMillis", "mDelayMillis", "getMDelayMillis", "setMDelayMillis", "", "emojiMap", "Ljava/util/Map;", "getEmojiMap", "()Ljava/util/Map;", "setEmojiMap", "(Ljava/util/Map;)V", "textSize", "getTextSize", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private p506z0.InterfaceC7000t0<java.lang.Boolean> action;
    private int animationVerticalDistance;
    private final java.util.List<java.lang.String> emojiList;
    private java.util.Map<java.lang.Integer, java.lang.String> emojiMap;
    private int mBoxSize;
    private int mCompleteDuration;
    private java.util.List<java.lang.Integer> mDelayMillis;
    private int mDurationMillis;
    private java.util.List<p425ui.f> mRandomXList;
    private int mScaleDurationMillis;
    private int mScaleInDurationMillis;
    private int mSize;
    private int mTextHeight;
    private final int numberOfEmojis;
    private final int posYDp;
    private final int textSize;

    public EmojiModel(java.util.List<java.lang.String> r9, int r10, int r11) {
            r8 = this;
            r0 = 1
            java.lang.String r1 = "emojiList"
            kotlin.jvm.internal.l.g(r9, r1)
            r8.<init>()
            r8.emojiList = r9
            r8.posYDp = r11
            r9 = 6
            r8.numberOfEmojis = r9
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            z0.C0 r11 = C4.f.h(r11)
            r8.action = r11
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r9)
            r1 = 0
            r2 = r1
        L1f:
            if (r2 >= r9) goto L2f
            ui.f r3 = new ui.f
            int r4 = r10 + (-15)
            int r5 = r10 + 15
            r3.<init>(r4, r5, r0)
            r11.add(r3)
            int r2 = r2 + r0
            goto L1f
        L2f:
            r8.mRandomXList = r11
            r9 = 150(0x96, float:2.1E-43)
            r8.animationVerticalDistance = r9
            com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r9 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131427449(0x7f0b0079, float:1.8476515E38)
            int r9 = r9.getInteger(r10)
            r8.mBoxSize = r9
            r9 = 70
            r8.mSize = r9
            r9 = 90
            r8.mTextHeight = r9
            r9 = 2500(0x9c4, float:3.503E-42)
            r8.mCompleteDuration = r9
            r9 = 950(0x3b6, float:1.331E-42)
            r8.mDurationMillis = r9
            r9 = 930(0x3a2, float:1.303E-42)
            r8.mScaleDurationMillis = r9
            r9 = 430(0x1ae, float:6.03E-43)
            r8.mScaleInDurationMillis = r9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r9 = 200(0xc8, float:2.8E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            r9 = 400(0x190, float:5.6E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            r9 = 600(0x258, float:8.41E-43)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)
            r9 = 800(0x320, float:1.121E-42)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            r9 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            java.lang.Integer[] r9 = new java.lang.Integer[]{r2, r3, r4, r5, r6, r7}
            java.util.List r9 = p042bi.o.t(r9)
            r8.mDelayMillis = r9
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r8.emojiMap = r9
            r9 = 30
            r8.textSize = r9
            return
    }

    public /* synthetic */ EmojiModel(java.util.List r1, int r2, int r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            r3 = 750(0x2ee, float:1.051E-42)
        Lb:
            r0.<init>(r1, r2, r3)
            return
    }

    public final p506z0.InterfaceC7000t0<java.lang.Boolean> getAction() {
            r0 = this;
            z0.t0<java.lang.Boolean> r0 = r0.action
            return r0
    }

    public final int getAnimationVerticalDistance() {
            r0 = this;
            int r0 = r0.animationVerticalDistance
            return r0
    }

    public final java.util.List<java.lang.String> getEmojiList() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.emojiList
            return r0
    }

    public final java.util.Map<java.lang.Integer, java.lang.String> getEmojiMap() {
            r0 = this;
            java.util.Map<java.lang.Integer, java.lang.String> r0 = r0.emojiMap
            return r0
    }

    public final int getMBoxSize() {
            r0 = this;
            int r0 = r0.mBoxSize
            return r0
    }

    public final int getMCompleteDuration() {
            r0 = this;
            int r0 = r0.mCompleteDuration
            return r0
    }

    public final java.util.List<java.lang.Integer> getMDelayMillis() {
            r0 = this;
            java.util.List<java.lang.Integer> r0 = r0.mDelayMillis
            return r0
    }

    public final int getMDurationMillis() {
            r0 = this;
            int r0 = r0.mDurationMillis
            return r0
    }

    public final java.util.List<p425ui.f> getMRandomXList() {
            r0 = this;
            java.util.List<ui.f> r0 = r0.mRandomXList
            return r0
    }

    public final int getMScaleDurationMillis() {
            r0 = this;
            int r0 = r0.mScaleDurationMillis
            return r0
    }

    public final int getMScaleInDurationMillis() {
            r0 = this;
            int r0 = r0.mScaleInDurationMillis
            return r0
    }

    public final int getMSize() {
            r0 = this;
            int r0 = r0.mSize
            return r0
    }

    public final int getMTextHeight() {
            r0 = this;
            int r0 = r0.mTextHeight
            return r0
    }

    public final int getNumberOfEmojis() {
            r0 = this;
            int r0 = r0.numberOfEmojis
            return r0
    }

    public final int getPosYDp() {
            r0 = this;
            int r0 = r0.posYDp
            return r0
    }

    public final int getTextSize() {
            r0 = this;
            int r0 = r0.textSize
            return r0
    }

    public final void setAction(p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.action = r2
            return
    }

    public final void setAnimationVerticalDistance(int r1) {
            r0 = this;
            r0.animationVerticalDistance = r1
            return
    }

    public final void setEmojiMap(java.util.Map<java.lang.Integer, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.emojiMap = r2
            return
    }

    public final void setMBoxSize(int r1) {
            r0 = this;
            r0.mBoxSize = r1
            return
    }

    public final void setMCompleteDuration(int r1) {
            r0 = this;
            r0.mCompleteDuration = r1
            return
    }

    public final void setMDelayMillis(java.util.List<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.mDelayMillis = r2
            return
    }

    public final void setMDurationMillis(int r1) {
            r0 = this;
            r0.mDurationMillis = r1
            return
    }

    public final void setMRandomXList(java.util.List<p425ui.f> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.mRandomXList = r2
            return
    }

    public final void setMScaleDurationMillis(int r1) {
            r0 = this;
            r0.mScaleDurationMillis = r1
            return
    }

    public final void setMScaleInDurationMillis(int r1) {
            r0 = this;
            r0.mScaleInDurationMillis = r1
            return
    }

    public final void setMSize(int r1) {
            r0 = this;
            r0.mSize = r1
            return
    }

    public final void setMTextHeight(int r1) {
            r0 = this;
            r0.mTextHeight = r1
            return
    }
}
