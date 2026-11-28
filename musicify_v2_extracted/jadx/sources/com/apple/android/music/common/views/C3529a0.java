package com.apple.android.music.common.views;

import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import java.util.List;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3529a0 extends A5.b {
    public final EmojiKeyboardViewModel l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3529a0(androidx.fragment.app.G g10, AbstractC2922u abstractC2922u, EmojiKeyboardViewModel vm) {
        super(g10, abstractC2922u);
        kotlin.jvm.internal.l.g(vm, "vm");
        this.l = vm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        List<EmojiGroup> emojiGroups = this.l.getEmojiGroups();
        return (emojiGroups != null ? emojiGroups.size() : -1) + 1;
    }

    @Override // A5.b
    public final ComponentCallbacksC2867o y(int i10) {
        EmojiGroup emojiGroup;
        Q q2 = new Q();
        Bundle bundle = new Bundle();
        List<EmojiGroup> emojiGroups = this.l.getEmojiGroups();
        bundle.putInt("groupId", (emojiGroups == null || (emojiGroup = (EmojiGroup) p042bi.v.e0(i10 + (-1), emojiGroups)) == null) ? 0 : emojiGroup.getId());
        q2.setArguments(bundle);
        return q2;
    }
}
