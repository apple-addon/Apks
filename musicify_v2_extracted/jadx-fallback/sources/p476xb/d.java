package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface d {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<xb.d.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ xb.d.a[] $VALUES = null;
        public static final xb.d.a Failure = null;
        public static final xb.d.a ReExecute = null;
        public static final xb.d.a Success = null;

        static {
                xb.d$a r0 = new xb.d$a
                java.lang.String r1 = "Success"
                r2 = 0
                r0.<init>(r1, r2)
                xb.d.a.Success = r0
                xb.d$a r1 = new xb.d$a
                java.lang.String r2 = "ReExecute"
                r3 = 1
                r1.<init>(r2, r3)
                xb.d.a.ReExecute = r1
                xb.d$a r2 = new xb.d$a
                java.lang.String r3 = "Failure"
                r4 = 2
                r2.<init>(r3, r4)
                xb.d.a.Failure = r2
                xb.d$a[] r0 = new xb.d.a[]{r0, r1, r2}
                xb.d.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                xb.d.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static xb.d.a valueOf(java.lang.String r1) {
                java.lang.Class<xb.d$a> r0 = xb.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                xb.d$a r1 = (xb.d.a) r1
                return r1
        }

        public static xb.d.a[] values() {
                xb.d$a[] r0 = xb.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                xb.d$a[] r0 = (xb.d.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<xb.d.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ xb.d.c[] $VALUES = null;
        public static final xb.d.c Anisette = null;
        public static final xb.d.c AskPermission = null;
        public static final xb.d.c Authenticate = null;
        public static final xb.d.c CreateAccount = null;
        public static final xb.d.c DelayedGoto = null;
        public static final xb.d.c DeviceLinkCreateAccount = null;
        public static final xb.d.c FpdiExpiredSession = null;
        public static final xb.d.c GoTo = null;
        public static final xb.d.c GoToButton = null;
        public static final xb.d.c InvalidateURLBags = null;
        public static final xb.d.c OpenCommerceURL = null;
        public static final xb.d.c OpenURL = null;
        public static final xb.d.c PingURL = null;
        public static final xb.d.c Purchase = null;
        public static final xb.d.c Redeem = null;
        public static final xb.d.c Reset = null;
        public static final xb.d.c SetCookies = null;
        public static final xb.d.c SetStoreFront = null;
        public static final xb.d.c SetXToken = null;
        public static final xb.d.c ShowDialog = null;
        public static final xb.d.c Unknown = null;

        static {
                xb.d$c r1 = new xb.d$c
                java.lang.String r0 = "Anisette"
                r2 = 0
                r1.<init>(r0, r2)
                xb.d.c.Anisette = r1
                xb.d$c r2 = new xb.d$c
                java.lang.String r0 = "AskPermission"
                r3 = 1
                r2.<init>(r0, r3)
                xb.d.c.AskPermission = r2
                xb.d$c r3 = new xb.d$c
                java.lang.String r0 = "Authenticate"
                r4 = 2
                r3.<init>(r0, r4)
                xb.d.c.Authenticate = r3
                xb.d$c r4 = new xb.d$c
                java.lang.String r0 = "CreateAccount"
                r5 = 3
                r4.<init>(r0, r5)
                xb.d.c.CreateAccount = r4
                xb.d$c r5 = new xb.d$c
                java.lang.String r0 = "DeviceLinkCreateAccount"
                r6 = 4
                r5.<init>(r0, r6)
                xb.d.c.DeviceLinkCreateAccount = r5
                xb.d$c r6 = new xb.d$c
                java.lang.String r0 = "GoTo"
                r7 = 5
                r6.<init>(r0, r7)
                xb.d.c.GoTo = r6
                xb.d$c r7 = new xb.d$c
                java.lang.String r0 = "GoToButton"
                r8 = 6
                r7.<init>(r0, r8)
                xb.d.c.GoToButton = r7
                xb.d$c r8 = new xb.d$c
                java.lang.String r0 = "DelayedGoto"
                r9 = 7
                r8.<init>(r0, r9)
                xb.d.c.DelayedGoto = r8
                xb.d$c r9 = new xb.d$c
                java.lang.String r0 = "InvalidateURLBags"
                r10 = 8
                r9.<init>(r0, r10)
                xb.d.c.InvalidateURLBags = r9
                xb.d$c r10 = new xb.d$c
                java.lang.String r0 = "OpenURL"
                r11 = 9
                r10.<init>(r0, r11)
                xb.d.c.OpenURL = r10
                xb.d$c r11 = new xb.d$c
                java.lang.String r0 = "OpenCommerceURL"
                r12 = 10
                r11.<init>(r0, r12)
                xb.d.c.OpenCommerceURL = r11
                xb.d$c r12 = new xb.d$c
                java.lang.String r0 = "PingURL"
                r13 = 11
                r12.<init>(r0, r13)
                xb.d.c.PingURL = r12
                xb.d$c r13 = new xb.d$c
                java.lang.String r0 = "Redeem"
                r14 = 12
                r13.<init>(r0, r14)
                xb.d.c.Redeem = r13
                xb.d$c r14 = new xb.d$c
                java.lang.String r0 = "Reset"
                r15 = 13
                r14.<init>(r0, r15)
                xb.d.c.Reset = r14
                xb.d$c r15 = new xb.d$c
                java.lang.String r0 = "Purchase"
                r16 = r1
                r1 = 14
                r15.<init>(r0, r1)
                xb.d.c.Purchase = r15
                xb.d$c r0 = new xb.d$c
                java.lang.String r1 = "SetCookies"
                r17 = r2
                r2 = 15
                r0.<init>(r1, r2)
                xb.d.c.SetCookies = r0
                xb.d$c r1 = new xb.d$c
                java.lang.String r2 = "SetStoreFront"
                r18 = r0
                r0 = 16
                r1.<init>(r2, r0)
                xb.d.c.SetStoreFront = r1
                xb.d$c r0 = new xb.d$c
                java.lang.String r2 = "SetXToken"
                r19 = r1
                r1 = 17
                r0.<init>(r2, r1)
                xb.d.c.SetXToken = r0
                xb.d$c r1 = new xb.d$c
                java.lang.String r2 = "ShowDialog"
                r20 = r0
                r0 = 18
                r1.<init>(r2, r0)
                xb.d.c.ShowDialog = r1
                xb.d$c r0 = new xb.d$c
                java.lang.String r2 = "FpdiExpiredSession"
                r21 = r1
                r1 = 19
                r0.<init>(r2, r1)
                xb.d.c.FpdiExpiredSession = r0
                xb.d$c r1 = new xb.d$c
                java.lang.String r2 = "Unknown"
                r22 = r0
                r0 = 20
                r1.<init>(r2, r0)
                xb.d.c.Unknown = r1
                r2 = r17
                r17 = r19
                r19 = r21
                r21 = r1
                r1 = r16
                r16 = r18
                r18 = r20
                r20 = r22
                xb.d$c[] r0 = new xb.d.c[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
                xb.d.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                xb.d.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static xb.d.c valueOf(java.lang.String r1) {
                java.lang.Class<xb.d$c> r0 = xb.d.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                xb.d$c r1 = (xb.d.c) r1
                return r1
        }

        public static xb.d.c[] values() {
                xb.d$c[] r0 = xb.d.c.$VALUES
                java.lang.Object r0 = r0.clone()
                xb.d$c[] r0 = (xb.d.c[]) r0
                return r0
        }
    }

    java.lang.Object a(p476xb.a r1, p150gi.c r2);

    xb.d.c type();
}
