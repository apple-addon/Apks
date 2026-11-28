package p278N4;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import com.apple.android.music.R;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: N4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3839t extends AbstractC3828i {

    /* JADX INFO: renamed from: N4.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {
        @Override // p278N4.AbstractC3839t.b
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: n */
        public final void mo5915n(b.C25986b c25986b, C3826g.a aVar) {
            super.mo5915n(c25986b, aVar);
            aVar.f12946a.putInt("deviceType", c25986b.f13065a.getDeviceType());
        }
    }

    /* JADX INFO: renamed from: N4.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC3839t {

        /* JADX INFO: renamed from: U */
        public static final ArrayList<IntentFilter> f13052U;

        /* JADX INFO: renamed from: V */
        public static final ArrayList<IntentFilter> f13053V;

        /* JADX INFO: renamed from: H */
        public int f13054H;

        /* JADX INFO: renamed from: L */
        public boolean f13055L;

        /* JADX INFO: renamed from: M */
        public boolean f13056M;

        /* JADX INFO: renamed from: Q */
        public final ArrayList<C25986b> f13057Q;

        /* JADX INFO: renamed from: T */
        public final ArrayList<c> f13058T;

        /* JADX INFO: renamed from: j */
        public final C3820a f13059j;

        /* JADX INFO: renamed from: k */
        public final MediaRouter f13060k;

        /* JADX INFO: renamed from: l */
        public final C3837r f13061l;

        /* JADX INFO: renamed from: x */
        public final C3838s f13062x;

        /* JADX INFO: renamed from: y */
        public final MediaRouter.RouteCategory f13063y;

        /* JADX INFO: renamed from: N4.t$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC3828i.e {

            /* JADX INFO: renamed from: a */
            public final MediaRouter.RouteInfo f13064a;

            public a(MediaRouter.RouteInfo routeInfo) {
                this.f13064a = routeInfo;
            }

            @Override // p278N4.AbstractC3828i.e
            /* JADX INFO: renamed from: f */
            public final void mo5848f(int i10) {
                this.f13064a.requestSetVolume(i10);
            }

            @Override // p278N4.AbstractC3828i.e
            /* JADX INFO: renamed from: i */
            public final void mo5849i(int i10) {
                this.f13064a.requestUpdateVolume(i10);
            }
        }

        /* JADX INFO: renamed from: N4.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25986b {

            /* JADX INFO: renamed from: a */
            public final MediaRouter.RouteInfo f13065a;

            /* JADX INFO: renamed from: b */
            public final String f13066b;

            /* JADX INFO: renamed from: c */
            public C3826g f13067c;

            public C25986b(MediaRouter.RouteInfo routeInfo, String str) {
                this.f13065a = routeInfo;
                this.f13066b = str;
            }
        }

        /* JADX INFO: renamed from: N4.t$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c {

            /* JADX INFO: renamed from: a */
            public final C3832m.g f13068a;

            /* JADX INFO: renamed from: b */
            public final MediaRouter.UserRouteInfo f13069b;

            public c(C3832m.g gVar, MediaRouter.UserRouteInfo userRouteInfo) {
                this.f13068a = gVar;
                this.f13069b = userRouteInfo;
            }
        }

        static {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
            ArrayList<IntentFilter> arrayList = new ArrayList<>();
            f13052U = arrayList;
            arrayList.add(intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
            ArrayList<IntentFilter> arrayList2 = new ArrayList<>();
            f13053V = arrayList2;
            arrayList2.add(intentFilter2);
        }

        public b(Context context, C3820a c3820a) {
            super(context, new AbstractC3828i.d(new ComponentName("android", AbstractC3839t.class.getName())));
            this.f13057Q = new ArrayList<>();
            this.f13058T = new ArrayList<>();
            this.f13059j = c3820a;
            MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
            this.f13060k = mediaRouter;
            this.f13061l = new C3837r(this);
            this.f13062x = new C3838s(this);
            this.f13063y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
            m5927s();
        }

        /* JADX INFO: renamed from: m */
        public static c m5916m(MediaRouter.RouteInfo routeInfo) {
            Object tag = routeInfo.getTag();
            if (tag instanceof c) {
                return (c) tag;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: t */
        public static void m5917t(c cVar) {
            MediaRouter.UserRouteInfo userRouteInfo = cVar.f13069b;
            C3832m.g gVar = cVar.f13068a;
            userRouteInfo.setName(gVar.f13013d);
            userRouteInfo.setPlaybackType(gVar.f13021l);
            userRouteInfo.setPlaybackStream(gVar.f13022m);
            userRouteInfo.setVolume(gVar.f13025p);
            userRouteInfo.setVolumeMax(gVar.f13026q);
            userRouteInfo.setVolumeHandling((!gVar.m5902e() || C3832m.m5884h()) ? gVar.f13024o : 0);
            userRouteInfo.setDescription(gVar.f13014e);
        }

        @Override // p278N4.AbstractC3828i
        /* JADX INFO: renamed from: b */
        public final AbstractC3828i.e mo5840b(String str) {
            int iM5920j = m5920j(str);
            if (iM5920j >= 0) {
                return new a(this.f13057Q.get(iM5920j).f13065a);
            }
            return null;
        }

        @Override // p278N4.AbstractC3828i
        /* JADX INFO: renamed from: e */
        public final void mo5842e(C3827h c3827h) {
            boolean zM5862b;
            int i10 = 0;
            if (c3827h != null) {
                c3827h.m5861a();
                ArrayList arrayListM5875c = c3827h.f12951b.m5875c();
                int size = arrayListM5875c.size();
                int i11 = 0;
                while (i10 < size) {
                    String str = (String) arrayListM5875c.get(i10);
                    if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                        i11 |= 1;
                    } else {
                        i11 = str.equals("android.media.intent.category.LIVE_VIDEO") ? i11 | 2 : i11 | 8388608;
                    }
                    i10++;
                }
                zM5862b = c3827h.m5862b();
                i10 = i11;
            } else {
                zM5862b = false;
            }
            if (this.f13054H == i10 && this.f13055L == zM5862b) {
                return;
            }
            this.f13054H = i10;
            this.f13055L = zM5862b;
            m5927s();
        }

        /* JADX INFO: renamed from: h */
        public final boolean m5918h(MediaRouter.RouteInfo routeInfo) {
            String str;
            if (m5916m(routeInfo) != null || m5919i(routeInfo) >= 0) {
                return false;
            }
            String str2 = this.f13060k.getDefaultRoute() == routeInfo ? "DEFAULT_ROUTE" : String.format(Locale.US, "ROUTE_%08x", Integer.valueOf(m5922l(routeInfo).hashCode()));
            if (m5920j(str2) >= 0) {
                int i10 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    str = str2 + "_" + i10;
                    if (m5920j(str) < 0) {
                        break;
                    }
                    i10++;
                }
                str2 = str;
            }
            C25986b c25986b = new C25986b(routeInfo, str2);
            C3826g.a aVar = new C3826g.a(str2, m5922l(routeInfo));
            mo5915n(c25986b, aVar);
            c25986b.f13067c = aVar.m5860c();
            this.f13057Q.add(c25986b);
            return true;
        }

        /* JADX INFO: renamed from: i */
        public final int m5919i(MediaRouter.RouteInfo routeInfo) {
            ArrayList<C25986b> arrayList = this.f13057Q;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f13065a == routeInfo) {
                    return i10;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: j */
        public final int m5920j(String str) {
            ArrayList<C25986b> arrayList = this.f13057Q;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f13066b.equals(str)) {
                    return i10;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: k */
        public final int m5921k(C3832m.g gVar) {
            ArrayList<c> arrayList = this.f13058T;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10).f13068a == gVar) {
                    return i10;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: l */
        public final String m5922l(MediaRouter.RouteInfo routeInfo) {
            int i10;
            Context context = this.f12952a;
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

        /* JADX INFO: renamed from: n */
        public void mo5915n(C25986b c25986b, C3826g.a aVar) {
            int supportedTypes = c25986b.f13065a.getSupportedTypes();
            if ((supportedTypes & 1) != 0) {
                aVar.m5858a(f13052U);
            }
            if ((supportedTypes & 2) != 0) {
                aVar.m5858a(f13053V);
            }
            MediaRouter.RouteInfo routeInfo = c25986b.f13065a;
            int playbackType = routeInfo.getPlaybackType();
            Bundle bundle = aVar.f12946a;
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

        /* JADX INFO: renamed from: o */
        public final void m5923o(C3832m.g gVar) {
            AbstractC3828i abstractC3828iM5900c = gVar.m5900c();
            MediaRouter mediaRouter = this.f13060k;
            if (abstractC3828iM5900c == this) {
                int iM5919i = m5919i(mediaRouter.getSelectedRoute(8388611));
                if (iM5919i < 0 || !this.f13057Q.get(iM5919i).f13066b.equals(gVar.f13011b)) {
                    return;
                }
                gVar.m5909l(false);
                return;
            }
            MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.f13063y);
            c cVar = new c(gVar, userRouteInfoCreateUserRoute);
            userRouteInfoCreateUserRoute.setTag(cVar);
            userRouteInfoCreateUserRoute.setVolumeCallback(this.f13062x);
            m5917t(cVar);
            this.f13058T.add(cVar);
            mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
        }

        /* JADX INFO: renamed from: p */
        public final void m5924p(C3832m.g gVar) {
            int iM5921k;
            if (gVar.m5900c() == this || (iM5921k = m5921k(gVar)) < 0) {
                return;
            }
            c cVarRemove = this.f13058T.remove(iM5921k);
            cVarRemove.f13069b.setTag(null);
            MediaRouter.UserRouteInfo userRouteInfo = cVarRemove.f13069b;
            userRouteInfo.setVolumeCallback(null);
            try {
                this.f13060k.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException unused) {
            }
        }

        /* JADX INFO: renamed from: q */
        public final void m5925q(C3832m.g gVar) {
            if (gVar.m5904g()) {
                AbstractC3828i abstractC3828iM5900c = gVar.m5900c();
                MediaRouter mediaRouter = this.f13060k;
                if (abstractC3828iM5900c != this) {
                    int iM5921k = m5921k(gVar);
                    if (iM5921k >= 0) {
                        mediaRouter.selectRoute(8388611, this.f13058T.get(iM5921k).f13069b);
                        return;
                    }
                    return;
                }
                int iM5920j = m5920j(gVar.f13011b);
                if (iM5920j >= 0) {
                    mediaRouter.selectRoute(8388611, this.f13057Q.get(iM5920j).f13065a);
                }
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m5926r() {
            ArrayList arrayList = new ArrayList();
            ArrayList<C25986b> arrayList2 = this.f13057Q;
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3826g c3826g = arrayList2.get(i10).f13067c;
                if (c3826g == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList.contains(c3826g)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList.add(c3826g);
            }
            m5864f(new C3830k(arrayList, false));
        }

        /* JADX INFO: renamed from: s */
        public final void m5927s() {
            boolean z10 = this.f13056M;
            MediaRouter mediaRouter = this.f13060k;
            C3837r c3837r = this.f13061l;
            if (z10) {
                mediaRouter.removeCallback(c3837r);
            }
            this.f13056M = true;
            mediaRouter.addCallback(this.f13054H, c3837r, (this.f13055L ? 1 : 0) | 2);
            int routeCount = mediaRouter.getRouteCount();
            ArrayList arrayList = new ArrayList(routeCount);
            boolean zM5918h = false;
            for (int i10 = 0; i10 < routeCount; i10++) {
                arrayList.add(mediaRouter.getRouteAt(i10));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                zM5918h |= m5918h((MediaRouter.RouteInfo) it.next());
            }
            if (zM5918h) {
                m5926r();
            }
        }
    }
}
