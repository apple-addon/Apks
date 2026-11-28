package M7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.ActionSheetDialogFragment f12313T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.util.ArrayList f12314U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f12315V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f12316W;

    /* JADX INFO: renamed from: M7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0115a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12317a = null;

        static {
                com.apple.android.music.common.actionsheet.A[] r0 = com.apple.android.music.common.actionsheet.A.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                M7.a.C0115a.f12317a = r0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PLAY_LESS_LIKE_THIS     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = M7.a.C0115a.f12317a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PLAY_MORE_LIKE_THIS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    public a(com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r3, java.util.ArrayList r4, com.apple.android.music.model.CollectionItemView r5, com.apple.android.music.model.CollectionItemView r6) {
            r2 = this;
            android.content.Context r0 = r3.getContext()
            r1 = 0
            r2.<init>(r0, r1)
            r2.f12313T = r3
            r2.f12314U = r4
            r2.f12315V = r5
            r2.f12316W = r6
            return
    }

    public static int w0(J4.C1483x r2, int r3) {
            z3.w r2 = r2.c()
            r0 = 0
            if (r2 != 0) goto L8
            goto L27
        L8:
            z3.y r2 = r2.f86992d
            if (r2 == 0) goto Lf
            android.os.Bundle r2 = r2.f87167J
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L19
            java.lang.String r1 = "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"
            int r2 = r2.getInt(r1, r0)
            goto L1a
        L19:
            r2 = r0
        L1a:
            r1 = 1
            if (r3 == r1) goto L24
            r1 = 2
            if (r3 == r1) goto L21
            goto L27
        L21:
            if (r2 != 0) goto L27
            return r1
        L24:
            if (r2 != 0) goto L27
            return r1
        L27:
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r5, android.view.View r6, com.apple.android.music.model.CollectionItemView r7) {
            r4 = this;
            java.util.ArrayList r6 = r4.f12314U
            java.lang.Object r5 = r6.get(r5)
            com.apple.android.music.common.actionsheet.A r5 = (com.apple.android.music.common.actionsheet.A) r5
            J4.x r6 = p182ia.a.f59746f
            if (r6 == 0) goto L47
            android.os.Bundle r7 = new android.os.Bundle
            r0 = 1
            r7.<init>(r0)
            int[] r1 = M7.a.C0115a.f12317a
            int r5 = r5.ordinal()
            r5 = r1[r5]
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_SET_RADIO_LIKE_STATE"
            java.lang.String r2 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_RADIO_LIKE_STATE"
            r3 = 2
            if (r5 == r0) goto L36
            if (r5 == r3) goto L24
            goto L47
        L24:
            int r5 = w0(r6, r0)
            r7.putInt(r2, r5)
            J4.r4 r5 = new J4.r4
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r5.<init>(r1, r0)
            r6.q0(r5, r7)
            goto L47
        L36:
            int r5 = w0(r6, r3)
            r7.putInt(r2, r5)
            J4.r4 r5 = new J4.r4
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            r5.<init>(r1, r0)
            r6.q0(r5, r7)
        L47:
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = r4.f12313T
            com.apple.android.music.utils.ExtensionsKt.w(r4)
            return
    }
}
