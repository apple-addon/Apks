package p098Ea;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.navigation.deeplink.C13397e;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.player.C13606L0;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p262M9.C3671p;
import p692ia.C19132a;
import p843r2.C22902c;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: Ea.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1042a {

    /* JADX INFO: renamed from: a */
    public static final C1042a f3296a = new C1042a();

    /* JADX INFO: renamed from: Ea.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C1043b.b, C19132a.a {

        /* JADX INFO: renamed from: a */
        public final WeakReference<ActivityC9033t> f3297a;

        /* JADX INFO: renamed from: Ea.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final class C25959a implements InterfaceC25705F.c {

            /* JADX INFO: renamed from: a */
            public final C2806x f3298a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ a f3299b;

            public C25959a(a aVar, C2806x mediaBrowser) {
                C19981l.m26525g(mediaBrowser, "mediaBrowser");
                this.f3299b = aVar;
                this.f3298a = mediaBrowser;
            }

            @Override // p987z3.InterfaceC25705F.c
            public final void onMediaMetadataChanged(C25746y metadata) {
                C19981l.m26525g(metadata, "metadata");
                Bundle bundle = metadata.f89108J;
                if (bundle == null) {
                    return;
                }
                boolean zContainsKey = bundle.containsKey(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_URL);
                C2806x c2806x = this.f3298a;
                a aVar = this.f3299b;
                if (!zContainsKey) {
                    if (bundle.containsKey(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_QUERY)) {
                        String string = bundle.getString(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_QUERY);
                        if (string != null) {
                            String str = string.length() > 0 ? string : null;
                            if (str != null) {
                                aVar.getClass();
                                a.m1760c(str);
                            }
                        }
                        c2806x.mo4120m(this);
                        return;
                    }
                    return;
                }
                String string2 = bundle.getString(MediaSessionConstants.EXTRA_PLAYBACK_FROM_SEARCH_URL);
                if (string2 != null) {
                    Uri uri = Uri.parse(string2);
                    ActivityC9033t activityC9033t = aVar.f3297a.get();
                    if (activityC9033t == null || activityC9033t.isDestroyed() || activityC9033t.isFinishing()) {
                        activityC9033t = null;
                    }
                    if (activityC9033t != null) {
                        C13397e.m16992c(uri, activityC9033t, null, 12);
                    }
                }
                c2806x.mo4120m(this);
            }
        }

        /* JADX INFO: renamed from: Ea.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements C1043b.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityC9033t f3300a;

            public b(ActivityC9033t activityC9033t) {
                this.f3300a = activityC9033t;
            }

            @Override // p098Ea.C1043b.a
            /* JADX INFO: renamed from: a */
            public final void mo1763a(PlaybackQueueItemProvider playbackQueueItemProvider) {
                if (playbackQueueItemProvider != null) {
                    C13606L0.m17210E(0, 24, this.f3300a, playbackQueueItemProvider, false);
                }
            }
        }

        public a(WeakReference<ActivityC9033t> weakReference) {
            this.f3297a = weakReference;
        }

        /* JADX INFO: renamed from: c */
        public static void m1760c(String str) {
            C3671p.f12515f.mo6950e(new C13394b(R.id.action_pop_to_root, C22902c.m29230a(new Pair("SEARCH_TERM", str)), EnumC12179z.SEARCH, null, false, 24));
        }

        @Override // p098Ea.C1043b.b
        /* JADX INFO: renamed from: a */
        public final void mo1761a(CollectionItemView collectionItemView) {
            String url;
            WeakReference<ActivityC9033t> weakReference = this.f3297a;
            ActivityC9033t activityC9033t = weakReference.get();
            if (activityC9033t == null || activityC9033t.isDestroyed() || activityC9033t.isFinishing()) {
                activityC9033t = null;
            }
            if (activityC9033t == null || collectionItemView == null || (url = collectionItemView.getUrl()) == null) {
                return;
            }
            Uri uri = Uri.parse(url);
            C1043b.m1772i(uri, new b(activityC9033t));
            ActivityC9033t activityC9033t2 = weakReference.get();
            if (activityC9033t2 == null || activityC9033t2.isDestroyed() || activityC9033t2.isFinishing()) {
                activityC9033t2 = null;
            }
            if (activityC9033t2 == null) {
                return;
            }
            C13397e.m16992c(uri, activityC9033t2, null, 12);
        }

        @Override // p098Ea.C1043b.b
        /* JADX INFO: renamed from: b */
        public final void mo1762b(String str) {
            if (str == null || str.length() == 0) {
                return;
            }
            m1760c(str);
        }

        @Override // p692ia.C19132a.a
        public final void onBrowserConnected(C2806x mediaBrowser) {
            C19981l.m26525g(mediaBrowser, "mediaBrowser");
            C25959a c25959a = new C25959a(this, mediaBrowser);
            mediaBrowser.mo4094Y(c25959a);
            C25746y c25746yMo4113i0 = mediaBrowser.mo4113i0();
            C19981l.m26524f(c25746yMo4113i0, "getMediaMetadata(...)");
            c25959a.onMediaMetadataChanged(c25746yMo4113i0);
        }
    }

    static {
        C19965G.f64588a.mo26494b(C1042a.class).mo26515i();
    }
}
