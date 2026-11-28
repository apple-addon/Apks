package Ck;

/* JADX INFO: renamed from: Ck.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1030o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2385a;

    public /* synthetic */ C1030o(int r1) {
            r0 = this;
            r0.f2385a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f2385a
            switch(r4) {
                case 0: goto L59;
                case 1: goto L39;
                case 2: goto L2d;
                case 3: goto L22;
                case 4: goto L1b;
                case 5: goto L16;
                default: goto L5;
            }
        L5:
            K1.i r4 = new K1.i
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r5, r0)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r4.<init>(r5)
            return r4
        L16:
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.c(r5)
            return r4
        L1b:
            gk.g r5 = (gk.g) r5
            kotlin.Unit r4 = com.apple.android.music.library.model.LibrarySectionsSerializationUtils.a(r5)
            return r4
        L22:
            o5.a r5 = (p295o5.a) r5
            long r4 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.h(r5)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            return r4
        L2d:
            android.content.Context r5 = (android.content.Context) r5
            android.content.ContentResolver r4 = r5.getContentResolver()
            b0.s$a r5 = new b0.s$a
            r5.<init>(r4)
            return r5
        L39:
            I.p r5 = (I.C1257p) r5
            float r4 = r5.f6814a
            float r5 = r5.f6815b
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            O1.g r0 = new O1.g
            r0.<init>(r4)
            return r0
        L59:
            U0.c r5 = (U0.c) r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
