package com.apple.android.music.data.emoji.p584db.entities;

import bi.C10085x;
import com.apple.android.music.R;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p134G4.C1513I;
import p149Gj.C1708A;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "", "id", "", "name", "", "subGroups", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getSubGroups", "()Ljava/util/List;", "setSubGroups", "(Ljava/util/List;)V", "getIconDrawableID", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class EmojiGroup {
    public static final int $stable = 8;
    private final int id;
    private final String name;
    private List<EmojiSubGroup> subGroups;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiGroup(int i10, String name) {
        this(i10, name, null, 4, null);
        C19981l.m26525g(name, "name");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmojiGroup copy$default(EmojiGroup emojiGroup, int i10, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = emojiGroup.id;
        }
        if ((i11 & 2) != 0) {
            str = emojiGroup.name;
        }
        if ((i11 & 4) != 0) {
            list = emojiGroup.subGroups;
        }
        return emojiGroup.copy(i10, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<EmojiSubGroup> component3() {
        return this.subGroups;
    }

    public final EmojiGroup copy(int id2, String name, List<EmojiSubGroup> subGroups) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(subGroups, "subGroups");
        return new EmojiGroup(id2, name, subGroups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiGroup)) {
            return false;
        }
        EmojiGroup emojiGroup = (EmojiGroup) other;
        return this.id == emojiGroup.id && C19981l.m26521c(this.name, emojiGroup.name) && C19981l.m26521c(this.subGroups, emojiGroup.subGroups);
    }

    public final int getIconDrawableID() {
        String str = this.name;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        C19981l.m26524f(lowerCase, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase, "emotion", false)) {
            return R.drawable.ic_emoji_emotions_outline;
        }
        String lowerCase2 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase2, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase2, "people", false)) {
            return R.drawable.ic_emoji_people_outline;
        }
        String lowerCase3 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase3, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase3, "animal", false)) {
            return R.drawable.ic_emoji_nature_outline;
        }
        String lowerCase4 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase4, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase4, "food", false)) {
            return R.drawable.ic_emoji_food_beverage_outline;
        }
        String lowerCase5 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase5, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase5, "travel", false)) {
            return R.drawable.ic_emoji_transportation_outline;
        }
        String lowerCase6 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase6, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase6, "activities", false)) {
            return R.drawable.ic_emoji_events_outline;
        }
        String lowerCase7 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase7, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase7, "objects", false)) {
            return R.drawable.ic_emoji_objects_outline;
        }
        String lowerCase8 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase8, "toLowerCase(...)");
        if (C1708A.m2849F(lowerCase8, "symbols", false)) {
            return R.drawable.ic_emoji_symbols_outline;
        }
        String lowerCase9 = this.name.toLowerCase(locale);
        C19981l.m26524f(lowerCase9, "toLowerCase(...)");
        return C1708A.m2849F(lowerCase9, "flag", false) ? R.drawable.ic_emoji_flags_outline : R.drawable.ic_emoji_emotions_outline;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<EmojiSubGroup> getSubGroups() {
        return this.subGroups;
    }

    public int hashCode() {
        return this.subGroups.hashCode() + C2448C.m3853a(Integer.hashCode(this.id) * 31, 31, this.name);
    }

    public final void setSubGroups(List<EmojiSubGroup> list) {
        C19981l.m26525g(list, "<set-?>");
        this.subGroups = list;
    }

    public String toString() {
        int i10 = this.id;
        String str = this.name;
        List<EmojiSubGroup> list = this.subGroups;
        StringBuilder sb2 = new StringBuilder("EmojiGroup(id=");
        sb2.append(i10);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", subGroups=");
        return C1513I.m2608b(sb2, list, ")");
    }

    public EmojiGroup(int i10, String name, List<EmojiSubGroup> subGroups) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(subGroups, "subGroups");
        this.id = i10;
        this.name = name;
        this.subGroups = subGroups;
    }

    public /* synthetic */ EmojiGroup(int i10, String str, List list, int i11, C19976g c19976g) {
        this(i10, str, (i11 & 4) != 0 ? C10085x.f36819a : list);
    }
}
