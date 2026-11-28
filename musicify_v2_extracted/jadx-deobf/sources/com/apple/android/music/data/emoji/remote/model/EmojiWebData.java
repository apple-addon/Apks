package com.apple.android.music.data.emoji.remote.model;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.data.emoji.util.EmojiFileParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "", "codePoint", "", EmojiClass.COLUMN_EMOJI_STATUS, "Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "name", "isVariation", "", "emojiVariations", "", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;Ljava/lang/String;ZLjava/util/List;)V", "getCodePoint", "()Ljava/lang/String;", "getStatus", "()Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "getName", "()Z", "getEmojiVariations", "()Ljava/util/List;", "isValid", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class EmojiWebData {
    public static final int $stable = 8;
    private final String codePoint;
    private final List<EmojiWebData> emojiVariations;
    private final boolean isVariation;
    private final String name;
    private final EmojiStatus status;

    public EmojiWebData(String codePoint, EmojiStatus status, String name, boolean z10, List<EmojiWebData> emojiVariations) {
        C19981l.m26525g(codePoint, "codePoint");
        C19981l.m26525g(status, "status");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(emojiVariations, "emojiVariations");
        this.codePoint = codePoint;
        this.status = status;
        this.name = name;
        this.isVariation = z10;
        this.emojiVariations = emojiVariations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmojiWebData copy$default(EmojiWebData emojiWebData, String str, EmojiStatus emojiStatus, String str2, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emojiWebData.codePoint;
        }
        if ((i10 & 2) != 0) {
            emojiStatus = emojiWebData.status;
        }
        if ((i10 & 4) != 0) {
            str2 = emojiWebData.name;
        }
        if ((i10 & 8) != 0) {
            z10 = emojiWebData.isVariation;
        }
        if ((i10 & 16) != 0) {
            list = emojiWebData.emojiVariations;
        }
        List list2 = list;
        String str3 = str2;
        return emojiWebData.copy(str, emojiStatus, str3, z10, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCodePoint() {
        return this.codePoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EmojiStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsVariation() {
        return this.isVariation;
    }

    public final List<EmojiWebData> component5() {
        return this.emojiVariations;
    }

    public final EmojiWebData copy(String codePoint, EmojiStatus status, String name, boolean isVariation, List<EmojiWebData> emojiVariations) {
        C19981l.m26525g(codePoint, "codePoint");
        C19981l.m26525g(status, "status");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(emojiVariations, "emojiVariations");
        return new EmojiWebData(codePoint, status, name, isVariation, emojiVariations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiWebData)) {
            return false;
        }
        EmojiWebData emojiWebData = (EmojiWebData) other;
        return C19981l.m26521c(this.codePoint, emojiWebData.codePoint) && this.status == emojiWebData.status && C19981l.m26521c(this.name, emojiWebData.name) && this.isVariation == emojiWebData.isVariation && C19981l.m26521c(this.emojiVariations, emojiWebData.emojiVariations);
    }

    public final String getCodePoint() {
        return this.codePoint;
    }

    public final List<EmojiWebData> getEmojiVariations() {
        return this.emojiVariations;
    }

    public final String getName() {
        return this.name;
    }

    public final EmojiStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.emojiVariations.hashCode() + C1364j.m2296b(C2448C.m3853a((this.status.hashCode() + (this.codePoint.hashCode() * 31)) * 31, 31, this.name), 31, this.isVariation);
    }

    public final boolean isValid() {
        return this.codePoint.length() > 0 && this.name.length() > 0 && this.status == EmojiFileParser.INSTANCE.getEmojiStatusValue("fully-qualified");
    }

    public final boolean isVariation() {
        return this.isVariation;
    }

    public String toString() {
        return "EmojiWebData(codePoint=" + this.codePoint + ", status=" + this.status + ", name=" + this.name + ", isVariation=" + this.isVariation + ", emojiVariations=" + this.emojiVariations + ")";
    }

    public /* synthetic */ EmojiWebData(String str, EmojiStatus emojiStatus, String str2, boolean z10, List list, int i10, C19976g c19976g) {
        this(str, emojiStatus, str2, z10, (i10 & 16) != 0 ? new ArrayList() : list);
    }
}
