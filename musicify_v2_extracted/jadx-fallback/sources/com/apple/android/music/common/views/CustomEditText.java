package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomEditText extends p330q.C5732k {
    public CustomEditText(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CustomEditText(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            boolean r1 = r0.isInEditMode()
            if (r1 != 0) goto Lc
            com.apple.android.music.utils.i1.p(r0, r2)
        Lc:
            return
    }

    public CustomEditText(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            boolean r1 = r0.isInEditMode()
            if (r1 != 0) goto Lc
            com.apple.android.music.utils.i1.p(r0, r2)
        Lc:
            return
    }
}
