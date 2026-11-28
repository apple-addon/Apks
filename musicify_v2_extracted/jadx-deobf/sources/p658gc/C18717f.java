package p658gc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.download.C12349b;
import com.apple.android.music.download.EnumC12368g;
import com.apple.android.music.download.events.ExternalSDCardMountedEvent;
import com.apple.android.music.download.events.ExternalSDCardUnmountedEvent;
import kotlin.jvm.internal.C19981l;
import p263Ma.C3677b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19373E;
import p712ja.C19377G;
import p712ja.C19383J;
import p753lh.C20390b;
import p870s8.C23128j;

/* JADX INFO: renamed from: gc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18717f extends BroadcastReceiver {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        Resources resources;
        String[] stringArray;
        Resources resources2;
        String[] stringArray2;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1823790459:
                    if (!action.equals("android.intent.action.MEDIA_SHARED")) {
                        return;
                    }
                    break;
                case -1665311200:
                    if (!action.equals("android.intent.action.MEDIA_REMOVED")) {
                        return;
                    }
                    break;
                case -1514214344:
                    if (action.equals("android.intent.action.MEDIA_MOUNTED")) {
                        String strM25686a = C19383J.m25686a();
                        String strM25689e = C19383J.m25689e();
                        C19981l.m26521c(strM25686a, (context == null || (resources = context.getResources()) == null || (stringArray = resources.getStringArray(R.array.download_locations_values)) == null) ? null : stringArray[1]);
                        C12349b c12349b = new C12349b();
                        C23128j.m29427h();
                        if (C23128j.m29427h() && strM25689e != null && ((Integer) c12349b.m16292e(true).second).intValue() > 0) {
                            EnumC12368g enumC12368g = EnumC12368g.SDCARD;
                            C7858c c7858c = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                            C4101g.m6222d(executorC7857b, new C19377G(enumC12368g, null));
                            String string = C3677b.b.DOWNLOAD_LOCATION_SD_CARD.toString();
                            C19981l.m26524f(string, "toString(...)");
                            C4101g.m6222d(executorC7857b, new C19373E(string, null));
                        }
                        C20390b.m26863b().m26867f(new ExternalSDCardMountedEvent());
                        return;
                    }
                    return;
                case -963871873:
                    if (!action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                        return;
                    }
                    break;
                case -625887599:
                    if (!action.equals("android.intent.action.MEDIA_EJECT")) {
                        return;
                    }
                    break;
                case 257177710:
                    if (!action.equals("android.intent.action.MEDIA_NOFS")) {
                        return;
                    }
                    break;
                case 2045140818:
                    if (!action.equals("android.intent.action.MEDIA_BAD_REMOVAL")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            C19383J.m25686a();
            boolean zM26521c = C19981l.m26521c(C19383J.m25686a(), (context == null || (resources2 = context.getResources()) == null || (stringArray2 = resources2.getStringArray(R.array.download_locations_values)) == null) ? null : stringArray2[1]);
            if (zM26521c) {
                EnumC12368g enumC12368g2 = EnumC12368g.APPSPACE;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C4101g.m6222d(executorC7857b2, new C19377G(enumC12368g2, null));
                String string2 = C3677b.b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                C19981l.m26524f(string2, "toString(...)");
                C4101g.m6222d(executorC7857b2, new C19373E(string2, null));
            }
            C20390b.m26863b().m26867f(new ExternalSDCardUnmountedEvent(zM26521c));
        }
    }
}
