package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O0 {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f51157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f51158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f51159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f51160d;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.utils.O0.b> {
        private static final /* synthetic */ com.apple.android.music.utils.O0.b[] $VALUES = null;
        public static final com.apple.android.music.utils.O0.b ACTIVE = null;
        public static final com.apple.android.music.utils.O0.b CANCELLED = null;
        public static final com.apple.android.music.utils.O0.b DISABLED = null;
        public static final com.apple.android.music.utils.O0.b DISCONTINUED = null;
        public static final com.apple.android.music.utils.O0.b ENABLED = null;
        public static final com.apple.android.music.utils.O0.b EXPIRED = null;
        public static final com.apple.android.music.utils.O0.b SERVICE_ACTIVE = null;
        public static final com.apple.android.music.utils.O0.b UPCOMING = null;
        private java.lang.String statusString;

        static {
                com.apple.android.music.utils.O0$b r0 = new com.apple.android.music.utils.O0$b
                java.lang.String r1 = "Active"
                java.lang.String r2 = "ACTIVE"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.utils.O0.b.ACTIVE = r0
                com.apple.android.music.utils.O0$b r1 = new com.apple.android.music.utils.O0$b
                java.lang.String r2 = "Expired"
                java.lang.String r3 = "EXPIRED"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.music.utils.O0.b.EXPIRED = r1
                com.apple.android.music.utils.O0$b r2 = new com.apple.android.music.utils.O0$b
                java.lang.String r3 = "Upcoming"
                java.lang.String r4 = "UPCOMING"
                r5 = 2
                r2.<init>(r4, r5, r3)
                com.apple.android.music.utils.O0.b.UPCOMING = r2
                com.apple.android.music.utils.O0$b r3 = new com.apple.android.music.utils.O0$b
                java.lang.String r4 = "Cancelled"
                java.lang.String r5 = "CANCELLED"
                r6 = 3
                r3.<init>(r5, r6, r4)
                com.apple.android.music.utils.O0.b.CANCELLED = r3
                com.apple.android.music.utils.O0$b r4 = new com.apple.android.music.utils.O0$b
                java.lang.String r5 = "Discontinued"
                java.lang.String r6 = "DISCONTINUED"
                r7 = 4
                r4.<init>(r6, r7, r5)
                com.apple.android.music.utils.O0.b.DISCONTINUED = r4
                com.apple.android.music.utils.O0$b r5 = new com.apple.android.music.utils.O0$b
                java.lang.String r6 = "ServiceActive"
                java.lang.String r7 = "SERVICE_ACTIVE"
                r8 = 5
                r5.<init>(r7, r8, r6)
                com.apple.android.music.utils.O0.b.SERVICE_ACTIVE = r5
                com.apple.android.music.utils.O0$b r6 = new com.apple.android.music.utils.O0$b
                java.lang.String r7 = "Enabled"
                java.lang.String r8 = "ENABLED"
                r9 = 6
                r6.<init>(r8, r9, r7)
                com.apple.android.music.utils.O0.b.ENABLED = r6
                com.apple.android.music.utils.O0$b r7 = new com.apple.android.music.utils.O0$b
                java.lang.String r8 = "Disabled"
                java.lang.String r9 = "DISABLED"
                r10 = 7
                r7.<init>(r9, r10, r8)
                com.apple.android.music.utils.O0.b.DISABLED = r7
                com.apple.android.music.utils.O0$b[] r0 = new com.apple.android.music.utils.O0.b[]{r0, r1, r2, r3, r4, r5, r6, r7}
                com.apple.android.music.utils.O0.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.statusString = r3
                return
        }

        public static com.apple.android.music.utils.O0.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.O0$b> r0 = com.apple.android.music.utils.O0.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.O0$b r1 = (com.apple.android.music.utils.O0.b) r1
                return r1
        }

        public static com.apple.android.music.utils.O0.b[] values() {
                com.apple.android.music.utils.O0$b[] r0 = com.apple.android.music.utils.O0.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.O0$b[] r0 = (com.apple.android.music.utils.O0.b[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0.statusString
                return r0
        }
    }

    public static int a(long r6) {
            long r0 = java.lang.System.currentTimeMillis()
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r3 = 1
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.DAYS
            long r2 = r2.convert(r3, r5)
            double r2 = (double) r2
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 <= 0) goto L1c
            long r6 = r6 - r0
            double r6 = (double) r6
            double r6 = r6 / r2
            long r6 = java.lang.Math.round(r6)
        L1a:
            int r6 = (int) r6
            return r6
        L1c:
            long r0 = r0 - r6
            double r6 = (double) r0
            double r6 = r6 / r2
            long r6 = java.lang.Math.round(r6)
            goto L1a
    }

    public static com.apple.android.music.utils.O0.a b(java.lang.String r6) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            com.apple.android.music.utils.O0$a r1 = new com.apple.android.music.utils.O0$a
            r1.<init>()
            r2 = 0
            r1.f51157a = r2
            r1.f51158b = r2
            r1.f51159c = r2
            r1.f51160d = r2
            java.lang.String r2 = "P(?:([0-9]+)Y)?(?:([0-9]+)M)?(?:([0-9]+)W)?(?:([0-9]+)D)?"
            r3 = 2
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2, r3)
            java.util.regex.Matcher r6 = r2.matcher(r6)
            boolean r2 = r6.matches()
            if (r2 == 0) goto L78
            r0 = 1
            java.lang.String r2 = r6.group(r0)
            if (r2 == 0) goto L39
            java.lang.String r0 = r6.group(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r4 = r0.longValue()
            r1.f51157a = r4
        L39:
            java.lang.String r0 = r6.group(r3)
            if (r0 == 0) goto L4d
            java.lang.String r0 = r6.group(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r2 = r0.longValue()
            r1.f51158b = r2
        L4d:
            r0 = 3
            java.lang.String r2 = r6.group(r0)
            if (r2 == 0) goto L62
            java.lang.String r0 = r6.group(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r2 = r0.longValue()
            r1.f51159c = r2
        L62:
            r0 = 4
            java.lang.String r2 = r6.group(r0)
            if (r2 == 0) goto L77
            java.lang.String r6 = r6.group(r0)
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            long r2 = r6.longValue()
            r1.f51160d = r2
        L77:
            return r1
        L78:
            return r0
    }

    public static java.lang.String c(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r7) {
            boolean r0 = r7.isEligibleForTrialCancellation()
            if (r0 == 0) goto La
            java.lang.String r0 = "Finance.Subscriptions.HardCancelSubscriptionDetail"
            goto L6c
        La:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r0 = r7.getLatestPlan()
            java.lang.String r1 = r0.getTrialPeriod()
            r2 = 0
            if (r1 == 0) goto L28
            java.lang.String r1 = r0.getTrialOfferPeriod()
            if (r1 == 0) goto L28
            java.lang.String r1 = r0.getTrialPeriod()
            java.lang.String r3 = r0.getTrialOfferPeriod()
            boolean r1 = r1.equals(r3)
            goto L29
        L28:
            r1 = r2
        L29:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r7.getLatestPlan()
            if (r3 == 0) goto L3c
            com.apple.android.music.storeapi.model.responses.subscription.Plan r3 = r7.getLatestPlan()
            java.lang.String r3 = r3.getTrialOfferPeriod()
            if (r3 == 0) goto L3c
            if (r1 != 0) goto L3c
            r2 = 1
        L3c:
            boolean r3 = r7.isInFreeTrialPeriod()
            if (r3 == 0) goto L4e
            boolean r0 = r0.isDiscounted()
            if (r0 == 0) goto L4b
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.FreePromotion"
            goto L6c
        L4b:
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.FreeTrial"
            goto L6c
        L4e:
            if (r2 == 0) goto L5c
            boolean r0 = r0.isDiscounted()
            if (r0 == 0) goto L59
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidDiscount"
            goto L6c
        L59:
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidTrial"
            goto L6c
        L5c:
            if (r1 == 0) goto L6a
            boolean r0 = r0.isDiscounted()
            if (r0 == 0) goto L67
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.PaidDiscount"
            goto L6c
        L67:
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail.PaidTrial"
            goto L6c
        L6a:
            java.lang.String r0 = "Finance.Subscriptions.CancelSubscriptionDetail"
        L6c:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r7.getLatestPlan()
            if (r1 == 0) goto L9b
            com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r7.getNextPlan()
            if (r1 == 0) goto L9b
            boolean r1 = r7.isInFreeTrialPeriod()
            if (r1 != 0) goto L92
            com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r7.getLatestPlan()
            java.lang.String r1 = r1.getTrialPeriod()
            if (r1 == 0) goto L89
            goto L92
        L89:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r7.getLatestPlan()
            java.lang.String r1 = r1.getPaidPrice()
            goto L9d
        L92:
            com.apple.android.music.storeapi.model.responses.subscription.Plan r1 = r7.getNextPlan()
            java.lang.String r1 = r1.getAgreedToPrice()
            goto L9d
        L9b:
            java.lang.String r1 = ""
        L9d:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "date"
            java.lang.String r4 = r7.getExpirationDateValue()
            r2.put(r3, r4)
            java.lang.String r3 = "price"
            r2.put(r3, r1)
            java.lang.String r1 = r7.getDayBefore()
            if (r1 == 0) goto Lbb
            java.lang.String r7 = r7.getDayBefore()
            goto Ld0
        Lbb:
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r5 = r7.getExpirationTimestamp()
            long r5 = r5 - r3
            r7 = 2
            java.text.DateFormat r7 = java.text.DateFormat.getDateInstance(r7)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.String r7 = r7.format(r1)
        Ld0:
            java.lang.String r1 = "dateMinusOne"
            r2.put(r1, r7)
            java.lang.String r7 = com.apple.android.music.utils.I0.f(r0, r2)
            return r7
    }
}
