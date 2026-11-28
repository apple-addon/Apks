package Ea;

import J4.C1483x;
import M9.p;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.navigation.deeplink.C3836e;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.L0;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.G;
import p509z3.F;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3290a = new a();

    /* JADX INFO: renamed from: Ea.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0036a implements Ea.b.InterfaceC0038b, p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ActivityC2871t> f3291a;

        /* JADX INFO: renamed from: Ea.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C0037a implements F.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C1483x f3292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0036a f3293b;

            public C0037a(C0036a c0036a, C1483x mediaBrowser) {
                kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
                this.f3293b = c0036a;
                this.f3292a = mediaBrowser;
            }

            @Override // z3.F.c
            public final void onMediaMetadataChanged(y metadata) {
                kotlin.jvm.internal.l.g(metadata, "metadata");
                Bundle bundle = metadata.f87167J;
                if (bundle == null) {
                    return;
                }
                boolean zContainsKey = bundle.containsKey(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_URL);
                C1483x c1483x = this.f3292a;
                C0036a c0036a = this.f3293b;
                if (!zContainsKey) {
                    if (bundle.containsKey(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_QUERY)) {
                        String string = bundle.getString(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_QUERY);
                        if (string != null) {
                            String str = string.length() > 0 ? string : null;
                            if (str != null) {
                                c0036a.getClass();
                                C0036a.c(str);
                            }
                        }
                        c1483x.m(this);
                        return;
                    }
                    return;
                }
                String string2 = bundle.getString(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_URL);
                if (string2 != null) {
                    Uri uri = Uri.parse(string2);
                    ActivityC2871t activityC2871t = c0036a.f3291a.get();
                    if (activityC2871t == null || activityC2871t.isDestroyed() || activityC2871t.isFinishing()) {
                        activityC2871t = null;
                    }
                    if (activityC2871t != null) {
                        C3836e.c(uri, activityC2871t, null, 12);
                    }
                }
                c1483x.m(this);
            }
        }

        /* JADX INFO: renamed from: Ea.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Ea.b.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ActivityC2871t f3294a;

            public b(ActivityC2871t activityC2871t) {
                this.f3294a = activityC2871t;
            }

            @Override // Ea.b.a
            public final void a(PlaybackQueueItemProvider playbackQueueItemProvider) {
                if (playbackQueueItemProvider != null) {
                    L0.E(0, 24, this.f3294a, playbackQueueItemProvider, false);
                }
            }
        }

        public C0036a(WeakReference<ActivityC2871t> weakReference) {
            this.f3291a = weakReference;
        }

        public static void c(String str) {
            p.f12363f.e(new C3833b(R.id.action_pop_to_root, p352r2.c.a(new Pair("SEARCH_TERM", str)), EnumC3570z.SEARCH, null, false, 24));
        }

        @Override // Ea.b.InterfaceC0038b
        public final void a(CollectionItemView collectionItemView) {
            String url;
            WeakReference<ActivityC2871t> weakReference = this.f3291a;
            ActivityC2871t activityC2871t = weakReference.get();
            if (activityC2871t == null || activityC2871t.isDestroyed() || activityC2871t.isFinishing()) {
                activityC2871t = null;
            }
            if (activityC2871t == null || collectionItemView == null || (url = collectionItemView.getUrl()) == null) {
                return;
            }
            Uri uri = Uri.parse(url);
            Ea.b.i(uri, new b(activityC2871t));
            ActivityC2871t activityC2871t2 = weakReference.get();
            if (activityC2871t2 == null || activityC2871t2.isDestroyed() || activityC2871t2.isFinishing()) {
                activityC2871t2 = null;
            }
            if (activityC2871t2 == null) {
                return;
            }
            C3836e.c(uri, activityC2871t2, null, 12);
        }

        @Override // Ea.b.InterfaceC0038b
        public final void b(String str) {
            if (str == null || str.length() == 0) {
                return;
            }
            c(str);
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(C1483x mediaBrowser) {
            kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
            C0037a c0037a = new C0037a(this, mediaBrowser);
            mediaBrowser.Y(c0037a);
            y yVarI0 = mediaBrowser.i0();
            kotlin.jvm.internal.l.f(yVarI0, "getMediaMetadata(...)");
            c0037a.onMediaMetadataChanged(yVarI0);
        }
    }

    static {
        G.f62970a.b(a.class).i();
    }
}
