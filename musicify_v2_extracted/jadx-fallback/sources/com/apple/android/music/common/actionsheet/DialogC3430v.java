package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC3430v extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.Integer f41125Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.Integer f41126T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> f41127U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.DialogC3430v.b f41128V;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.DialogC3430v f41129a;

        public a(com.apple.android.music.common.actionsheet.DialogC3430v r1) {
                r0 = this;
                r0.<init>()
                r0.f41129a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.common.actionsheet.v r0 = r0.f41129a
                boolean r1 = r0.isShowing()
                if (r1 == 0) goto Lb
                r0.cancel()
            Lb:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.DialogC3430v f41130a;

        public b(com.apple.android.music.common.actionsheet.DialogC3430v r1) {
                r0 = this;
                r0.f41130a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(android.view.View r1, float r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(android.view.View r1, int r2) {
                r0 = this;
                r1 = 5
                if (r2 != r1) goto L8
                com.apple.android.music.common.actionsheet.v r0 = r0.f41130a
                r0.cancel()
            L8:
                return
        }
    }

    public DialogC3430v(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            com.apple.android.music.common.actionsheet.v$b r1 = new com.apple.android.music.common.actionsheet.v$b
            r1.<init>(r0)
            r0.f41128V = r1
            return
    }

    @Override // com.google.android.material.bottomsheet.b, p212k.r, p089e.m, android.app.Dialog
    public final void setContentView(android.view.View r5) {
            r4 = this;
            k.f r0 = r4.c()
            r0.p(r5)
            r0 = 2131361940(0x7f0a0094, float:1.8343647E38)
            android.view.View r1 = r5.findViewById(r0)
            if (r1 == 0) goto L61
            android.view.View r0 = r5.findViewById(r0)
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
            r4.f41127U = r0
            com.apple.android.music.common.actionsheet.v$b r1 = r4.f41128V
            r0.I(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            r0.x(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            r1 = 1
            r0.K(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            java.lang.Integer r2 = r4.f41125Q
            if (r2 != 0) goto L32
            r2 = -1
            goto L36
        L32:
            int r2 = r2.intValue()
        L36:
            r3 = 0
            r0.L(r2, r3)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            java.lang.Integer r2 = r4.f41126T
            if (r2 != 0) goto L42
            r2 = 3
            goto L46
        L42:
            int r2 = r2.intValue()
        L46:
            r0.M(r2)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            r0.J(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r4.f41127U
            r0.f54407l0 = r1
            r0 = 2131361941(0x7f0a0095, float:1.8343649E38)
            android.view.View r5 = r5.findViewById(r0)
            com.apple.android.music.common.actionsheet.v$a r0 = new com.apple.android.music.common.actionsheet.v$a
            r0.<init>(r4)
            r5.setOnClickListener(r0)
        L61:
            return
    }
}
