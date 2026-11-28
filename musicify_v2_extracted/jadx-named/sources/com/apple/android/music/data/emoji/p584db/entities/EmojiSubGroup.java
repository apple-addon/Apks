package com.apple.android.music.data.emoji.p584db.entities;

import bi.C10085x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "", "id", "", "emojiGroupId", "", "name", "", "emojis", "", "Lcom/apple/android/music/data/emoji/db/entities/Emoji;", "<init>", "(IJLjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getEmojiGroupId", "()J", "setEmojiGroupId", "(J)V", "getName", "()Ljava/lang/String;", "getEmojis", "()Ljava/util/List;", "setEmojis", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class EmojiSubGroup {
    public static final int $stable = 8;
    private long emojiGroupId;
    private List<Emoji> emojis;
    private final int id;
    private final String name;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiSubGroup(int i10, long j10, String name) {
        this(i10, j10, name, null, 8, null);
        C19981l.m26525g(name, "name");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmojiSubGroup copy$default(EmojiSubGroup emojiSubGroup, int i10, long j10, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = emojiSubGroup.id;
        }
        if ((i11 & 2) != 0) {
            j10 = emojiSubGroup.emojiGroupId;
        }
        if ((i11 & 4) != 0) {
            str = emojiSubGroup.name;
        }
        if ((i11 & 8) != 0) {
            list = emojiSubGroup.emojis;
        }
        return emojiSubGroup.copy(i10, j10, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEmojiGroupId() {
        return this.emojiGroupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<Emoji> component4() {
        return this.emojis;
    }

    public final EmojiSubGroup copy(int id2, long emojiGroupId, String name, List<Emoji> emojis) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(emojis, "emojis");
        return new EmojiSubGroup(id2, emojiGroupId, name, emojis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiSubGroup)) {
            return false;
        }
        EmojiSubGroup emojiSubGroup = (EmojiSubGroup) other;
        return this.id == emojiSubGroup.id && this.emojiGroupId == emojiSubGroup.emojiGroupId && C19981l.m26521c(this.name, emojiSubGroup.name) && C19981l.m26521c(this.emojis, emojiSubGroup.emojis);
    }

    public final long getEmojiGroupId() {
        return this.emojiGroupId;
    }

    public final List<Emoji> getEmojis() {
        return this.emojis;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.emojis.hashCode() + C2448C.m3853a(C1362h.m2292b(Integer.hashCode(this.id) * 31, 31, this.emojiGroupId), 31, this.name);
    }

    public final void setEmojiGroupId(long j10) {
        this.emojiGroupId = j10;
    }

    public final void setEmojis(List<Emoji> list) {
        C19981l.m26525g(list, "<set-?>");
        this.emojis = list;
    }

    public String toString() {
        return "EmojiSubGroup(id=" + this.id + ", emojiGroupId=" + this.emojiGroupId + ", name=" + this.name + ", emojis=" + this.emojis + ")";
    }

    public EmojiSubGroup(int i10, long j10, String name, List<Emoji> emojis) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(emojis, "emojis");
        this.id = i10;
        this.emojiGroupId = j10;
        this.name = name;
        this.emojis = emojis;
    }

    public /* synthetic */ EmojiSubGroup(int i10, long j10, String str, List list, int i11, C19976g c19976g) {
        this(i10, j10, str, (i11 & 8) != 0 ? C10085x.f36819a : list);
    }
}
