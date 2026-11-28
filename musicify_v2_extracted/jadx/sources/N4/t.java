package N4;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import com.apple.android.music.R;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class t extends i {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {
        @Override // N4.t.b
        @SuppressLint({"WrongConstant"})
        public final void n(b.C0124b c0124b, g.a aVar) {
            super.n(c0124b, aVar);
            aVar.f12788a.putInt("deviceType", c0124b.f12904a.getDeviceType());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends t {

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final ArrayList<IntentFilter> f12892U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final ArrayList<IntentFilter> f12893V;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f12894H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public boolean f12895L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public boolean f12896M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final ArrayList<C0124b> f12897Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final ArrayList<c> f12898T;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final N4.a f12899j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final MediaRouter f12900k;
        public final r l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final s f12901x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final MediaRouter.RouteCategory f12902y;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends i.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final MediaRouter.RouteInfo f12903a;

            public a(MediaRouter.RouteInfo routeInfo) {
                this.f12903a = routeInfo;
            }

            @Override // N4.i.e
            public final void f(int i10) {
                this.f12903a.requestSetVolume(i10);
            }

            @Override // N4.i.e
            public final void i(int i10) {
                this.f12903a.requestUpdateVolume(i10);
            }
        }

        /* JADX INFO: renamed from: N4.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0124b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final MediaRouter.RouteInfo f12904a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f12905b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public g f12906c;

            public C0124b(MediaRouter.RouteInfo routeInfo, String str) {
                this.f12904a = routeInfo;
                this.f12905b = str;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final m.g f12907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final MediaRouter.UserRouteInfo f12908b;

            public c(m.g gVar, MediaRouter.UserRouteInfo userRouteInfo) {
                this.f12907a = gVar;
                this.f12908b = userRouteInfo;
            }
        }

        static {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
            ArrayList<IntentFilter> arrayList = new ArrayList<>();
            f12892U = arrayList;
            arrayList.add(intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
            ArrayList<IntentFilter> arrayList2 = new ArrayList<>();
            f12893V = arrayList2;
            arrayList2.add(intentFilter2);
        }

        public b(Context context, N4.a aVar) {
            super(context, new i.d(new ComponentName("android", t.class.getName())));
            this.f12897Q = new ArrayList<>();
            this.f12898T = new ArrayList<>();
            this.f12899j = aVar;
            MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
            this.f12900k = mediaRouter;
            this.l = new r(this);
            this.f12901x = new s(this);
            this.f12902y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
            s();
        }

        public static c m(MediaRouter.RouteInfo routeInfo) {
            Object tag = routeInfo.getTag();
            if (tag instanceof c) {
                return (c) tag;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        public static void t(c cVar) {
            MediaRouter.UserRouteInfo userRouteInfo = cVar.f12908b;
            m.g gVar = cVar.f12907a;
            userRouteInfo.setName(gVar.f12854d);
            userRouteInfo.setPlaybackType(gVar.l);
            userRouteInfo.setPlaybackStream(gVar.f12862m);
            userRouteInfo.setVolume(gVar.f12865p);
            userRouteInfo.setVolumeMax(gVar.f12866q);
            userRouteInfo.setVolumeHandling((!gVar.e() || m.h()) ? gVar.f12864o : 0);
            userRouteInfo.setDescription(gVar.f12855e);
        }

        @Override // N4.i
        public final i.e b(String str) {
            int iJ = j(str);
            if (iJ >= 0) {
                return new a(this.f12897Q.get(iJ).f12904a);
            }
            return null;
        }

        @Override // N4.i
        public final void e(h hVar) {
            boolean zB;
            int i10 = 0;
            if (hVar != null) {
                hVar.a();
                ArrayList arrayListC = hVar.f12793b.c();
                int size = arrayListC.size();
                int i11 = 0;
                while (i10 < size) {
                    String str = (String) arrayListC.get(i10);
                    if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                        i11 |= 1;
                    } else {
                        i11 = str.equals("android.media.intent.category.LIVE_VIDEO") ? i11 | 2 : i11 | 8388608;
                    }
                    i10++;
                }
                zB = hVar.b();
                i10 = i11;
            } else {
                zB = false;
            }
            if (this.f12894H == i10 && this.f12895L == zB) {
                return;
            }
            this.f12894H = i10;
            this.f12895L = zB;
            s();
        }

        public final boolean h(MediaRouter.RouteInfo routeInfo) {
            String str;
            if (m(routeInfo) != null || i(routeInfo) >= 0) {
                return false;
            }
            String str2 = this.f12900k.getDefaultRoute() == routeInfo ? "DEFAULT_ROUTE" : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(l(routeInfo).hashCode()));
            if (j(str2) >= 0) {
                int i10 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    str = str2 + "_" + i10;
                    if (j(str) < 0) {
                        break;
                    }
                    i10++;
                }
                str2 = str;
            }
            C0124b c0124b = new C0124b(routeInfo, str2);
            g.a aVar = new g.a(str2, l(routeInfo));
            n(c0124b, aVar);
            c0124b.f12906c = aVar.c();
            this.f12897Q.add(c0124b);
            return true;
        }

        public final int i(MediaRouter.RouteInfo routeInfo) {
            ArrayList<C0124b> arrayList = this.f12897Q;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f12904a == routeInfo) {
                    return i10;
                }
            }
            return -1;
        }

        public final int j(String str) {
            ArrayList<C0124b> arrayList = this.f12897Q;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f12905b.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        public final int k(m.g gVar) {
            ArrayList<c> arrayList = this.f12898T;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f12907a == gVar) {
                    return i10;
                }
            }
            return -1;
        }

        public final String l(MediaRouter.RouteInfo routeInfo) {
            int i10;
            Context context = this.f12794a;
            CharSequence name = routeInfo.getName(context);
            if (!TextUtils.isEmpty(name)) {
                return name.toString();
            }
            if ((routeInfo.getSupportedTypes() & 8388608) != 0) {
                return "";
            }
            int deviceType = routeInfo.getDeviceType();
            if (deviceType == 1) {
                i10 = R.string.mr_route_name_tv;
            } else if (deviceType != 2) {
                i10 = deviceType != 3 ? R.string.mr_route_name_unknown : R.string.mr_route_name_bluetooth;
            } else {
                i10 = R.string.mr_route_name_speaker;
            }
            return context.getString(i10);
        }

        public void n(C0124b c0124b, g.a aVar) {
            int supportedTypes = c0124b.f12904a.getSupportedTypes();
            if ((supportedTypes & 1) != 0) {
                aVar.a(f12892U);
            }
            if ((supportedTypes & 2) != 0) {
                aVar.a(f12893V);
            }
            MediaRouter.RouteInfo routeInfo = c0124b.f12904a;
            int playbackType = routeInfo.getPlaybackType();
            Bundle bundle = aVar.f12788a;
            bundle.putInt("playbackType", playbackType);
            bundle.putInt("playbackStream", routeInfo.getPlaybackStream());
            bundle.putInt("volume", routeInfo.getVolume());
            bundle.putInt("volumeMax", routeInfo.getVolumeMax());
            bundle.putInt("volumeHandling", routeInfo.getVolumeHandling());
            bundle.putBoolean("isSystemRoute", (supportedTypes & 8388608) == 0);
            if (!routeInfo.isEnabled()) {
                bundle.putBoolean("enabled", false);
            }
            if (routeInfo.isConnecting()) {
                bundle.putInt("connectionState", 1);
            }
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                bundle.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
            }
            CharSequence description = routeInfo.getDescription();
            if (description != null) {
                bundle.putString(EmojiClass.COLUMN_EMOJI_STATUS, description.toString());
            }
        }

        public final void o(m.g gVar) {
            i iVarC = gVar.c();
            MediaRouter mediaRouter = this.f12900k;
            if (iVarC == this) {
                int i10 = i(mediaRouter.getSelectedRoute(8388611));
                if (i10 < 0 || !this.f12897Q.get(i10).f12905b.equals(gVar.f12852b)) {
                    return;
                }
                gVar.l(false);
                return;
            }
            MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.f12902y);
            c cVar = new c(gVar, userRouteInfoCreateUserRoute);
            userRouteInfoCreateUserRoute.setTag(cVar);
            userRouteInfoCreateUserRoute.setVolumeCallback(this.f12901x);
            t(cVar);
            this.f12898T.add(cVar);
            mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
        }

        public final void p(m.g gVar) {
            int iK;
            if (gVar.c() == this || (iK = k(gVar)) < 0) {
                return;
            }
            c cVarRemove = this.f12898T.remove(iK);
            cVarRemove.f12908b.setTag(null);
            MediaRouter.UserRouteInfo userRouteInfo = cVarRemove.f12908b;
            userRouteInfo.setVolumeCallback(null);
            try {
                this.f12900k.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException unused) {
            }
        }

        public final void q(m.g gVar) {
            if (gVar.g()) {
                i iVarC = gVar.c();
                MediaRouter mediaRouter = this.f12900k;
                if (iVarC != this) {
                    int iK = k(gVar);
                    if (iK >= 0) {
                        mediaRouter.selectRoute(8388611, this.f12898T.get(iK).f12908b);
                        return;
                    }
                    return;
                }
                int iJ = j(gVar.f12852b);
                if (iJ >= 0) {
                    mediaRouter.selectRoute(8388611, this.f12897Q.get(iJ).f12904a);
                }
            }
        }

        public final void r() {
            ArrayList arrayList = new ArrayList();
            ArrayList<C0124b> arrayList2 = this.f12897Q;
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = arrayList2.get(i10).f12906c;
                if (gVar == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList.contains(gVar)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList.add(gVar);
            }
            f(new k(arrayList, false));
        }

        public final void s() {
            boolean z10 = this.f12896M;
            MediaRouter mediaRouter = this.f12900k;
            r rVar = this.l;
            if (z10) {
                mediaRouter.removeCallback(rVar);
            }
            this.f12896M = true;
            mediaRouter.addCallback(this.f12894H, rVar, (this.f12895L ? 1 : 0) | 2);
            int routeCount = mediaRouter.getRouteCount();
            ArrayList arrayList = new ArrayList(routeCount);
            boolean zH = false;
            for (int i10 = 0; i10 < routeCount; i10++) {
                arrayList.add(mediaRouter.getRouteAt(i10));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                zH |= h((MediaRouter.RouteInfo) it.next());
            }
            if (zH) {
                r();
            }
        }
    }
}
