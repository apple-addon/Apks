package com.apple.android.music.common.views;

import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import bi.C10083v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroup;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p005A5.AbstractC0066b;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12122a0 extends AbstractC0066b {

    /* JADX INFO: renamed from: l */
    public final EmojiKeyboardViewModel f43756l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12122a0(AbstractC8989G abstractC8989G, AbstractC9187u abstractC9187u, EmojiKeyboardViewModel vm) {
        super(abstractC8989G, abstractC9187u);
        C19981l.m26525g(vm, "vm");
        this.f43756l = vm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        List<EmojiGroup> emojiGroups = this.f43756l.getEmojiGroups();
        return (emojiGroups != null ? emojiGroups.size() : -1) + 1;
    }

    @Override // p005A5.AbstractC0066b
    /* JADX INFO: renamed from: y */
    public final ComponentCallbacksC9028o mo203y(int i10) {
        EmojiGroup emojiGroup;
        C12101Q c12101q = new C12101Q();
        Bundle bundle = new Bundle();
        List<EmojiGroup> emojiGroups = this.f43756l.getEmojiGroups();
        bundle.putInt("groupId", (emojiGroups == null || (emojiGroup = (EmojiGroup) C10083v.m14449e0(i10 + (-1), emojiGroups)) == null) ? 0 : emojiGroup.getId());
        c12101q.setArguments(bundle);
        return c12101q;
    }
}
