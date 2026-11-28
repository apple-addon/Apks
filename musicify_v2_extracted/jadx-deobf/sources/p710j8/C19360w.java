package p710j8;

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
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1725p;
import p150H.C1787a;
import p262M9.C3671p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p298O4.C4360Q;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: j8.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19360w {

    /* JADX INFO: renamed from: a */
    public static final C19360w f61923a = new C19360w();

    /* JADX INFO: renamed from: b */
    public static final C6877d f61924b;

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        f61924b = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
    }

    /* JADX INFO: renamed from: a */
    public static void m25661a(Context context, String str, LocalDateTime startDateTime, LocalDateTime endDateTime, ZoneId zoneId, String str2) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(startDateTime, "startDateTime");
        C19981l.m26525g(endDateTime, "endDateTime");
        C19981l.m26525g(zoneId, "zoneId");
        Calendar calendar = Calendar.getInstance();
        calendar.set(startDateTime.getYear(), startDateTime.getMonthValue() - 1, startDateTime.getDayOfMonth(), startDateTime.getHour(), startDateTime.getMinute());
        calendar.setTimeZone(TimeZone.getTimeZone(zoneId));
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(endDateTime.getYear(), endDateTime.getMonthValue() - 1, endDateTime.getDayOfMonth(), endDateTime.getHour(), endDateTime.getMinute());
        calendar2.setTimeZone(TimeZone.getTimeZone(zoneId));
        Intent intentPutExtra = new Intent("android.intent.action.INSERT").setData(CalendarContract.Events.CONTENT_URI).putExtra("beginTime", timeInMillis).putExtra("endTime", calendar2.getTimeInMillis()).putExtra("title", str).putExtra("eventLocation", str2);
        C19981l.m26524f(intentPutExtra, "putExtra(...)");
        context.startActivity(intentPutExtra);
    }

    /* JADX INFO: renamed from: b */
    public static final void m25662b(View view, String str) {
        C19981l.m26525g(view, "view");
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("url", str);
        }
        C3671p.m5699p(C4360Q.m6690a(view), R.id.concert_hub, bundle, null, null, 12);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25663c() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return (bagConfigM3016b != null && bagConfigM3016b.getIsConcertsEnabled()) && !C1708A.m2849F(C0767v.m1394e().m26799k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId(), false);
    }
}
