package com.apple.android.music.utils;

import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import java.text.DateFormat;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    public enum b {
        ACTIVE("Active"),
        EXPIRED("Expired"),
        UPCOMING("Upcoming"),
        CANCELLED("Cancelled"),
        DISCONTINUED("Discontinued"),
        SERVICE_ACTIVE("ServiceActive"),
        ENABLED("Enabled"),
        DISABLED("Disabled");

        private String statusString;

        b(String str) {
            this.statusString = str;
        }

        public final String a() {
            return this.statusString;
        }
    }

    public static int a(long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        double dConvert = TimeUnit.MILLISECONDS.convert(1L, TimeUnit.DAYS);
        return (int) (j10 > jCurrentTimeMillis ? Math.round((j10 - jCurrentTimeMillis) / dConvert) : Math.round((jCurrentTimeMillis - j10) / dConvert));
    }

    public static a b(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a();
        aVar.f51157a = 0L;
        aVar.f51158b = 0L;
        aVar.f51159c = 0L;
        aVar.f51160d = 0L;
        Matcher matcher = Pattern.compile("P(?:([0-9]+)Y)?(?:([0-9]+)M)?(?:([0-9]+)W)?(?:([0-9]+)D)?", 2).matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        if (matcher.group(1) != null) {
            aVar.f51157a = Long.valueOf(matcher.group(1)).longValue();
        }
        if (matcher.group(2) != null) {
            aVar.f51158b = Long.valueOf(matcher.group(2)).longValue();
        }
        if (matcher.group(3) != null) {
            aVar.f51159c = Long.valueOf(matcher.group(3)).longValue();
        }
        if (matcher.group(4) != null) {
            aVar.f51160d = Long.valueOf(matcher.group(4)).longValue();
        }
        return aVar;
    }

    public static String c(SubscriptionDetail subscriptionDetail) {
        String str;
        String agreedToPrice;
        String dayBefore;
        if (subscriptionDetail.isEligibleForTrialCancellation()) {
            str = "Finance.Subscriptions.HardCancelSubscriptionDetail";
        } else {
            Plan latestPlan = subscriptionDetail.getLatestPlan();
            boolean z10 = false;
            boolean zEquals = (latestPlan.getTrialPeriod() == null || latestPlan.getTrialOfferPeriod() == null) ? false : latestPlan.getTrialPeriod().equals(latestPlan.getTrialOfferPeriod());
            if (subscriptionDetail.getLatestPlan() != null && subscriptionDetail.getLatestPlan().getTrialOfferPeriod() != null && !zEquals) {
                z10 = true;
            }
            if (subscriptionDetail.isInFreeTrialPeriod()) {
                str = latestPlan.isDiscounted() ? "Finance.Subscriptions.CancelSubscriptionDetail.FreePromotion" : "Finance.Subscriptions.CancelSubscriptionDetail.FreeTrial";
            } else if (z10) {
                str = latestPlan.isDiscounted() ? "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidDiscount" : "Finance.Subscriptions.CancelSubscriptionDetail.PeriodicallyPaidTrial";
            } else if (zEquals) {
                str = latestPlan.isDiscounted() ? "Finance.Subscriptions.CancelSubscriptionDetail.PaidDiscount" : "Finance.Subscriptions.CancelSubscriptionDetail.PaidTrial";
            } else {
                str = "Finance.Subscriptions.CancelSubscriptionDetail";
            }
        }
        if (subscriptionDetail.getLatestPlan() == null || subscriptionDetail.getNextPlan() == null) {
            agreedToPrice = "";
        } else {
            agreedToPrice = (subscriptionDetail.isInFreeTrialPeriod() || subscriptionDetail.getLatestPlan().getTrialPeriod() != null) ? subscriptionDetail.getNextPlan().getAgreedToPrice() : subscriptionDetail.getLatestPlan().getPaidPrice();
        }
        HashMap map = new HashMap();
        map.put("date", subscriptionDetail.getExpirationDateValue());
        map.put("price", agreedToPrice);
        if (subscriptionDetail.getDayBefore() != null) {
            dayBefore = subscriptionDetail.getDayBefore();
        } else {
            dayBefore = DateFormat.getDateInstance(2).format(Long.valueOf(subscriptionDetail.getExpirationTimestamp() - 86400000));
        }
        map.put("dateMinusOne", dayBefore);
        return I0.f(str, map);
    }
}
