package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends A5.b {
    public final com.apple.android.music.common.actionsheet.ReactionsViewModel l;

    public z0(com.apple.android.music.common.ReactionsFragment r2, com.apple.android.music.common.actionsheet.ReactionsViewModel r3) {
            r1 = this;
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2)
            r1.l = r3
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r0.l
            java.util.List r0 = r0.getReactionList()
            int r0 = r0.size()
            int r0 = r0 + 1
            return r0
    }

    @Override // A5.b
    public final androidx.fragment.app.ComponentCallbacksC2867o y(int r3) {
            r2 = this;
            com.apple.android.music.common.I r2 = new com.apple.android.music.common.I
            r2.<init>()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "position"
            r0.putInt(r1, r3)
            r2.setArguments(r0)
            return r2
    }
}
