package com.apple.android.music.data.emoji.remote.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1363i;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "", "emojiWebGroupName", "", "emojiWebSubGroupName", "emojiWebEmojiList", "", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebData;", "isEOF", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getEmojiWebGroupName", "()Ljava/lang/String;", "setEmojiWebGroupName", "(Ljava/lang/String;)V", "getEmojiWebSubGroupName", "setEmojiWebSubGroupName", "getEmojiWebEmojiList", "()Ljava/util/List;", "setEmojiWebEmojiList", "(Ljava/util/List;)V", "()Z", "setEOF", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class EmojiWebResult {
    public static final int $stable = 8;
    private List<EmojiWebData> emojiWebEmojiList;
    private String emojiWebGroupName;
    private String emojiWebSubGroupName;
    private boolean isEOF;

    public EmojiWebResult(String emojiWebGroupName, String emojiWebSubGroupName, List<EmojiWebData> emojiWebEmojiList, boolean z10) {
        C19981l.m26525g(emojiWebGroupName, "emojiWebGroupName");
        C19981l.m26525g(emojiWebSubGroupName, "emojiWebSubGroupName");
        C19981l.m26525g(emojiWebEmojiList, "emojiWebEmojiList");
        this.emojiWebGroupName = emojiWebGroupName;
        this.emojiWebSubGroupName = emojiWebSubGroupName;
        this.emojiWebEmojiList = emojiWebEmojiList;
        this.isEOF = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmojiWebResult copy$default(EmojiWebResult emojiWebResult, String str, String str2, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emojiWebResult.emojiWebGroupName;
        }
        if ((i10 & 2) != 0) {
            str2 = emojiWebResult.emojiWebSubGroupName;
        }
        if ((i10 & 4) != 0) {
            list = emojiWebResult.emojiWebEmojiList;
        }
        if ((i10 & 8) != 0) {
            z10 = emojiWebResult.isEOF;
        }
        return emojiWebResult.copy(str, str2, list, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmojiWebGroupName() {
        return this.emojiWebGroupName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmojiWebSubGroupName() {
        return this.emojiWebSubGroupName;
    }

    public final List<EmojiWebData> component3() {
        return this.emojiWebEmojiList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEOF() {
        return this.isEOF;
    }

    public final EmojiWebResult copy(String emojiWebGroupName, String emojiWebSubGroupName, List<EmojiWebData> emojiWebEmojiList, boolean isEOF) {
        C19981l.m26525g(emojiWebGroupName, "emojiWebGroupName");
        C19981l.m26525g(emojiWebSubGroupName, "emojiWebSubGroupName");
        C19981l.m26525g(emojiWebEmojiList, "emojiWebEmojiList");
        return new EmojiWebResult(emojiWebGroupName, emojiWebSubGroupName, emojiWebEmojiList, isEOF);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiWebResult)) {
            return false;
        }
        EmojiWebResult emojiWebResult = (EmojiWebResult) other;
        return C19981l.m26521c(this.emojiWebGroupName, emojiWebResult.emojiWebGroupName) && C19981l.m26521c(this.emojiWebSubGroupName, emojiWebResult.emojiWebSubGroupName) && C19981l.m26521c(this.emojiWebEmojiList, emojiWebResult.emojiWebEmojiList) && this.isEOF == emojiWebResult.isEOF;
    }

    public final List<EmojiWebData> getEmojiWebEmojiList() {
        return this.emojiWebEmojiList;
    }

    public final String getEmojiWebGroupName() {
        return this.emojiWebGroupName;
    }

    public final String getEmojiWebSubGroupName() {
        return this.emojiWebSubGroupName;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isEOF) + C1363i.m2293d(C2448C.m3853a(this.emojiWebGroupName.hashCode() * 31, 31, this.emojiWebSubGroupName), 31, this.emojiWebEmojiList);
    }

    public final boolean isEOF() {
        return this.isEOF;
    }

    public final void setEOF(boolean z10) {
        this.isEOF = z10;
    }

    public final void setEmojiWebEmojiList(List<EmojiWebData> list) {
        C19981l.m26525g(list, "<set-?>");
        this.emojiWebEmojiList = list;
    }

    public final void setEmojiWebGroupName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.emojiWebGroupName = str;
    }

    public final void setEmojiWebSubGroupName(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.emojiWebSubGroupName = str;
    }

    public String toString() {
        String str = this.emojiWebGroupName;
        String str2 = this.emojiWebSubGroupName;
        List<EmojiWebData> list = this.emojiWebEmojiList;
        boolean z10 = this.isEOF;
        StringBuilder sbM226b = C0087m.m226b("EmojiWebResult(emojiWebGroupName=", str, ", emojiWebSubGroupName=", str2, ", emojiWebEmojiList=");
        sbM226b.append(list);
        sbM226b.append(", isEOF=");
        sbM226b.append(z10);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ EmojiWebResult(String str, String str2, List list, boolean z10, int i10, C19976g c19976g) {
        this(str, str2, list, (i10 & 8) != 0 ? false : z10);
    }
}
