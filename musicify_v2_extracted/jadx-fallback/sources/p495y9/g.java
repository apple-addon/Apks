package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface g {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static /* synthetic */ java.lang.Object a(p495y9.g r14, java.lang.Long r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, p064ci.c r19, jk.B r20, p150gi.i r21, int r22) {
                r0 = r22
                r1 = r0 & 16
                if (r1 == 0) goto L9
                r1 = 0
            L7:
                r7 = r1
                goto Lc
            L9:
                java.lang.String r1 = "songs"
                goto L7
            Lc:
                r1 = 0
                java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L19
                bi.y r0 = p042bi.y.f36259a
                r11 = r0
                goto L1b
            L19:
                r11 = r19
            L1b:
                java.lang.String r8 = "suggestedEdits"
                java.lang.String r10 = "android"
                r2 = r14
                r3 = r15
                r4 = r16
                r5 = r17
                r6 = r18
                r12 = r20
                r13 = r21
                java.lang.Object r14 = r2.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r14
        }
    }

    java.lang.Object a(java.lang.Long r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.LinkedHashMap r7, p150gi.c r8);

    java.lang.Object b(java.lang.Long r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Integer r7, java.lang.String r8, java.util.Map r9, jk.B r10, p150gi.c r11);
}
