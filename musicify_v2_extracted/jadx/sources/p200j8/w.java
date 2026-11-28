package p200j8;

import D1.v;
import Gj.A;
import Gj.p;
import H.C1151a;
import Nj.H;
import Nj.L0;
import Nj.Y;
import O4.Q;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.jvm.internal.l;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f60352a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2505d f60353b;

    static {
        L0 l0C = p.c();
        c cVar = Y.f13596a;
        f60353b = H.a(e.a.C0675a.c(l0C, b.f26480b));
    }

    public static void a(Context context, String str, LocalDateTime startDateTime, LocalDateTime endDateTime, ZoneId zoneId, String str2) {
        l.g(context, "context");
        l.g(startDateTime, "startDateTime");
        l.g(endDateTime, "endDateTime");
        l.g(zoneId, "zoneId");
        Calendar calendar = Calendar.getInstance();
        calendar.set(startDateTime.getYear(), startDateTime.getMonthValue() - 1, startDateTime.getDayOfMonth(), startDateTime.getHour(), startDateTime.getMinute());
        calendar.setTimeZone(TimeZone.getTimeZone(zoneId));
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(endDateTime.getYear(), endDateTime.getMonthValue() - 1, endDateTime.getDayOfMonth(), endDateTime.getHour(), endDateTime.getMinute());
        calendar2.setTimeZone(TimeZone.getTimeZone(zoneId));
        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", timeInMillis).putExtra("endTime", calendar2.getTimeInMillis()).putExtra("title", str).putExtra("eventLocation", str2);
        l.f(intentPutExtra, "putExtra(...)");
        context.startActivity(intentPutExtra);
    }

    public static final void b(View view, String str) {
        l.g(view, "view");
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("url", str);
        }
        M9.p.p(Q.a(view), R.id.concert_hub, bundle, null, null, 12);
    }

    public static final boolean c() {
        BagConfig bagConfigB = C1151a.b();
        return (bagConfigB != null && bagConfigB.getIsConcertsEnabled()) && !A.F(v.e().k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
    }
}
