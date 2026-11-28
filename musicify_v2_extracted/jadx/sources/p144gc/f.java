package p144gc;

import Nj.C1699g;
import Nj.Y;
import Xj.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.apple.android.music.R;
import com.apple.android.music.download.b;
import com.apple.android.music.download.events.ExternalSDCardMountedEvent;
import com.apple.android.music.download.events.ExternalSDCardUnmountedEvent;
import com.apple.android.music.download.g;
import kotlin.jvm.internal.l;
import p202ja.E;
import p202ja.G;
import p202ja.J;
import p379s8.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends BroadcastReceiver {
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
                        String strA = J.a();
                        String strE = J.e();
                        l.c(strA, (context == null || (resources = context.getResources()) == null || (stringArray = resources.getStringArray(R.array.download_locations_values)) == null) ? null : stringArray[1]);
                        b bVar = new b();
                        j.h();
                        if (j.h() && strE != null && ((Integer) bVar.e(true).second).intValue() > 0) {
                            g gVar = g.SDCARD;
                            c cVar = Y.f13596a;
                            Xj.b bVar2 = Xj.b.f26480b;
                            C1699g.d(bVar2, new G(gVar, null));
                            String string = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_SD_CARD.toString();
                            l.f(string, "toString(...)");
                            C1699g.d(bVar2, new E(string, null));
                        }
                        p248lh.b.b().f(new ExternalSDCardMountedEvent());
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
            J.a();
            boolean zC = l.c(J.a(), (context == null || (resources2 = context.getResources()) == null || (stringArray2 = resources2.getStringArray(R.array.download_locations_values)) == null) ? null : stringArray2[1]);
            if (zC) {
                g gVar2 = g.APPSPACE;
                c cVar2 = Y.f13596a;
                Xj.b bVar3 = Xj.b.f26480b;
                C1699g.d(bVar3, new G(gVar2, null));
                String string2 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE.toString();
                l.f(string2, "toString(...)");
                C1699g.d(bVar3, new E(string2, null));
            }
            p248lh.b.b().f(new ExternalSDCardUnmountedEvent(zC));
        }
    }
}
