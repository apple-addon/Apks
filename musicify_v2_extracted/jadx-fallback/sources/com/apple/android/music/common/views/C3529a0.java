package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3529a0 extends A5.b {
    public final com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel l;

    public C3529a0(androidx.fragment.app.G r2, androidx.lifecycle.AbstractC2922u r3, com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r4) {
            r1 = this;
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r3)
            r1.l = r4
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.l
            java.util.List r0 = r0.getEmojiGroups()
            if (r0 == 0) goto Ld
            int r0 = r0.size()
            goto Le
        Ld:
            r0 = -1
        Le:
            int r0 = r0 + 1
            return r0
    }

    @Override // A5.b
    public final androidx.fragment.app.ComponentCallbacksC2867o y(int r3) {
            r2 = this;
            com.apple.android.music.common.views.Q r0 = new com.apple.android.music.common.views.Q
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2 = r2.l
            java.util.List r2 = r2.getEmojiGroups()
            if (r2 == 0) goto L21
            int r3 = r3 + (-1)
            java.lang.Object r2 = p042bi.v.e0(r3, r2)
            com.apple.android.music.data.emoji.db.entities.EmojiGroup r2 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup) r2
            if (r2 == 0) goto L21
            int r2 = r2.getId()
            goto L22
        L21:
            r2 = 0
        L22:
            java.lang.String r3 = "groupId"
            r1.putInt(r3, r2)
            r0.setArguments(r1)
            return r0
    }
}
