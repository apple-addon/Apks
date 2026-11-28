package p200j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p200j8.w f60352a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uj.C2505d f60353b = null;

    static {
            j8.w r0 = new j8.w
            r0.<init>()
            p200j8.w.f60352a = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Uj.d r0 = Nj.H.a(r0)
            p200j8.w.f60353b = r0
            return
    }

    public static void a(android.content.Context r8, java.lang.String r9, java.time.LocalDateTime r10, java.time.LocalDateTime r11, java.time.ZoneId r12, java.lang.String r13) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "startDateTime"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "endDateTime"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "zoneId"
            kotlin.jvm.internal.l.g(r12, r0)
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            int r2 = r10.getYear()
            int r0 = r10.getMonthValue()
            int r3 = r0 + (-1)
            int r4 = r10.getDayOfMonth()
            int r5 = r10.getHour()
            int r6 = r10.getMinute()
            r1.set(r2, r3, r4, r5, r6)
            java.util.TimeZone r10 = java.util.TimeZone.getTimeZone(r12)
            r1.setTimeZone(r10)
            long r0 = r1.getTimeInMillis()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            int r3 = r11.getYear()
            int r10 = r11.getMonthValue()
            int r4 = r10 + (-1)
            int r5 = r11.getDayOfMonth()
            int r6 = r11.getHour()
            int r7 = r11.getMinute()
            r2.set(r3, r4, r5, r6, r7)
            java.util.TimeZone r10 = java.util.TimeZone.getTimeZone(r12)
            r2.setTimeZone(r10)
            long r10 = r2.getTimeInMillis()
            android.content.Intent r12 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.INSERT"
            r12.<init>(r2)
            android.net.Uri r2 = android.provider.CalendarContract.Events.CONTENT_URI
            android.content.Intent r12 = r12.setData(r2)
            java.lang.String r2 = "beginTime"
            android.content.Intent r12 = r12.putExtra(r2, r0)
            java.lang.String r0 = "endTime"
            android.content.Intent r10 = r12.putExtra(r0, r10)
            java.lang.String r11 = "title"
            android.content.Intent r9 = r10.putExtra(r11, r9)
            java.lang.String r10 = "eventLocation"
            android.content.Intent r9 = r9.putExtra(r10, r13)
            java.lang.String r10 = "putExtra(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            r8.startActivity(r9)
            return
    }

    public static final void b(android.view.View r7, java.lang.String r8) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r7, r0)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            if (r8 == 0) goto L11
            java.lang.String r0 = "url"
            r3.putString(r0, r8)
        L11:
            O4.w r1 = O4.Q.a(r7)
            r4 = 0
            r5 = 0
            r2 = 2131362458(0x7f0a029a, float:1.8344697E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final boolean c() {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = r0.isConcertsEnabled()
            if (r0 != r1) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            lb.b r3 = D1.v.e()
            java.lang.String r3 = r3.k()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r4 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA
            java.lang.String r4 = r4.getStoreFrontId()
            boolean r3 = Gj.A.F(r3, r4, r2)
            if (r0 == 0) goto L28
            if (r3 != 0) goto L28
            return r1
        L28:
            return r2
    }
}
