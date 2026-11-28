package com.apple.android.music.player;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.util.SerializationUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.C19981l;
import p025B3.C0231c;
import p032Ba.C0299W;
import p118F9.C1363i;
import p134G4.C1505A;
import p149Gj.C1725p;
import p150H.C1787a;
import p196J4.C2544B;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p388Sa.C5817v;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p533Zf.InterfaceFutureC8297q;
import p558b0.C9581A;
import p712ja.C19465u0;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25721W;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.player.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13653e implements InterfaceC25705F.c, C2806x.a {

    /* JADX INFO: renamed from: a */
    public static final C13653e f47630a = new C13653e();

    /* JADX INFO: renamed from: b */
    public static final CopyOnWriteArraySet<InterfaceC25705F.c> f47631b = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: c */
    public static final CopyOnWriteArraySet<C2544B.a> f47632c = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: d */
    public static final Handler f47633d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public static a f47634e;

    /* JADX INFO: renamed from: f */
    public static final C4901y0 f47635f;

    /* JADX INFO: renamed from: g */
    public static final C4875l0 f47636g;

    /* JADX INFO: renamed from: h */
    public static final C4901y0 f47637h;

    /* JADX INFO: renamed from: i */
    public static final C4875l0 f47638i;

    /* JADX INFO: renamed from: j */
    public static final C4901y0 f47639j;

    /* JADX INFO: renamed from: k */
    public static final C4875l0 f47640k;

    /* JADX INFO: renamed from: com.apple.android.music.player.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f47641a;

        /* JADX INFO: renamed from: b */
        public final String f47642b;

        /* JADX INFO: renamed from: c */
        public final C6877d f47643c;

        public a(String str, String str2, C6877d c6877d) {
            this.f47641a = str;
            this.f47642b = str2;
            this.f47643c = c6877d;
        }
    }

    static {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(C13641a.f47589g);
        f47635f = c4901y0M7132a;
        f47636g = C12947Q0.m16676f(c4901y0M7132a);
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(bool);
        f47637h = c4901y0M7132a2;
        f47638i = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(bool);
        f47639j = c4901y0M7132a3;
        f47640k = C12947Q0.m16676f(c4901y0M7132a3);
    }

    /* JADX INFO: renamed from: E */
    public static final void m17282E(InterfaceC25705F.c playerListener) {
        C19981l.m26525g(playerListener, "playerListener");
        CopyOnWriteArraySet<InterfaceC25705F.c> copyOnWriteArraySet = f47631b;
        copyOnWriteArraySet.add(playerListener);
        copyOnWriteArraySet.size();
    }

    /* JADX INFO: renamed from: F */
    public static final void m17283F(C2544B.a mediaControllerListener) {
        C19981l.m26525g(mediaControllerListener, "mediaControllerListener");
        CopyOnWriteArraySet<C2544B.a> copyOnWriteArraySet = f47632c;
        if (copyOnWriteArraySet.add(mediaControllerListener)) {
            copyOnWriteArraySet.size();
        }
    }

    /* JADX INFO: renamed from: G */
    public static final void m17284G(InterfaceC25705F.c playerListener) {
        C19981l.m26525g(playerListener, "playerListener");
        f47631b.remove(playerListener);
    }

    /* JADX INFO: renamed from: H */
    public static final void m17285H(C2544B.a mediaControllerListener) {
        C19981l.m26525g(mediaControllerListener, "mediaControllerListener");
        CopyOnWriteArraySet<C2544B.a> copyOnWriteArraySet = f47632c;
        if (copyOnWriteArraySet.remove(mediaControllerListener)) {
            copyOnWriteArraySet.size();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX INFO: renamed from: I */
    public static C13641a m17286I(C13641a c13641a, C25746y c25746y) {
        Long l;
        Long l10;
        Long l11;
        String string;
        String string2;
        Bundle bundle = c25746y != null ? c25746y.f89108J : null;
        String str = (bundle == null || (string2 = bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) == null || string2.length() <= 0) ? null : string2;
        if (bundle != null) {
            long j10 = bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID);
            Long lValueOf = Long.valueOf(j10);
            if (j10 != 0) {
                l = lValueOf;
            } else {
                l = null;
            }
        } else {
            l = null;
        }
        if (bundle != null) {
            long j11 = bundle.getLong(MediaSessionConstants.METADATA_KEY_PLAYLIST_ITEM_PERSISTENT_ID);
            Long lValueOf2 = Long.valueOf(j11);
            if (j11 != 0) {
                l10 = lValueOf2;
            } else {
                l10 = null;
            }
        } else {
            l10 = null;
        }
        String str2 = (bundle == null || (string = bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID)) == null || string.length() <= 0) ? null : string;
        if (bundle != null) {
            long j12 = bundle.getLong(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_PERSISTENT_ID);
            Long lValueOf3 = Long.valueOf(j12);
            if (j12 != 0) {
                l11 = lValueOf3;
            } else {
                l11 = null;
            }
        } else {
            l11 = null;
        }
        return C13641a.m17277a(c13641a, str, false, str2, l11, l, l10, 2);
    }

    public static final void release() {
        a aVar = f47634e;
        if (aVar != null) {
            C6877d c6877d = aVar.f47643c;
            StringBuilder sbM3022h = C1787a.m3022h("from release(): Media session or main fragment is destroyed. Canceling: ", aVar.f47641a, " (");
            sbM3022h.append(aVar.f47642b);
            sbM3022h.append(")");
            C4054H.m6144c(c6877d, sbM3022h.toString(), null);
        }
        f47634e = null;
    }

    /* JADX INFO: renamed from: D */
    public final void m17287D(C25746y c25746y) {
        C4901y0 c4901y0;
        Object value;
        do {
            c4901y0 = f47635f;
            value = c4901y0.getValue();
            f47630a.getClass();
        } while (!c4901y0.compareAndSet(value, m17286I((C13641a) value, c25746y)));
        if (c25746y != null) {
            Iterator<InterfaceC25705F.c> it = f47631b.iterator();
            while (it.hasNext()) {
                it.next().onMediaMetadataChanged(c25746y);
            }
        }
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B controller, C2775r4 c2775r4, Bundle args) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(args, "args");
        CopyOnWriteArraySet<C2544B.a> copyOnWriteArraySet = f47632c;
        copyOnWriteArraySet.size();
        Iterator<C2544B.a> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().mo4140i(controller, c2775r4, args);
        }
        return C1363i.m2294e(0);
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: l */
    public final void mo4142l(C2544B controller) {
        C19981l.m26525g(controller, "controller");
        CopyOnWriteArraySet<C2544B.a> copyOnWriteArraySet = f47632c;
        copyOnWriteArraySet.size();
        CopyOnWriteArraySet<InterfaceC25705F.c> copyOnWriteArraySet2 = f47631b;
        copyOnWriteArraySet2.size();
        release();
        C13641a c13641a = C13641a.f47589g;
        C4901y0 c4901y0 = f47635f;
        c4901y0.getClass();
        c4901y0.m7131j(null, c13641a);
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y1 = f47637h;
        c4901y1.getClass();
        c4901y1.m7131j(null, bool);
        C4901y0 c4901y2 = f47639j;
        c4901y2.getClass();
        c4901y2.m7131j(null, bool);
        Iterator<C2544B.a> it = copyOnWriteArraySet.iterator();
        C19981l.m26524f(it, "iterator(...)");
        while (it.hasNext()) {
            C2544B.a next = it.next();
            it.remove();
            next.mo4142l(controller);
        }
        copyOnWriteArraySet2.clear();
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onCues(C0231c cueGroup) {
        C19981l.m26525g(cueGroup, "cueGroup");
        Iterator<T> it = f47631b.iterator();
        while (it.hasNext()) {
            ((InterfaceC25705F.c) it.next()).onCues(cueGroup);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onEvents(InterfaceC25705F player, InterfaceC25705F.b bVar) {
        C19981l.m26525g(player, "player");
        Iterator<InterfaceC25705F.c> it = f47631b.iterator();
        while (it.hasNext()) {
            it.next().onEvents(player, bVar);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onMediaMetadataChanged(C25746y c25746y) {
        Map<String, Object> editorialVideos;
        Song song;
        Map<String, Object> editorialVideos2;
        C6877d c6877dM6142a;
        C25746y mediaMetadata = c25746y;
        int i10 = 2;
        C19981l.m26525g(mediaMetadata, "mediaMetadata");
        PlaybackItem playbackItemM17259b = C13616P.m17259b(mediaMetadata);
        String id2 = playbackItemM17259b.getId();
        a aVar = f47634e;
        if (!C19981l.m26521c(id2, aVar != null ? aVar.f47641a : null)) {
            a aVar2 = f47634e;
            if (aVar2 != null) {
                C6877d c6877d = aVar2.f47643c;
                String str = aVar2.f47641a;
                String title = playbackItemM17259b.getTitle();
                StringBuilder sbM3022h = C1787a.m3022h("from onMetadataChanged(): PlaybackItem changed. Canceling: ", str, " (");
                C1505A.m2596c(sbM3022h, aVar2.f47642b, ")   New: ", id2, " (");
                sbM3022h.append(title);
                sbM3022h.append(")");
                C4054H.m6144c(c6877d, sbM3022h.toString(), null);
            }
            f47634e = null;
        }
        boolean z10 = false;
        Bundle bundle = mediaMetadata.f89108J;
        boolean z11 = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIBRARY_ITEM) : false;
        if (C19465u0.m25821c() && z11 && (playbackItemM17259b instanceof Song) && ((editorialVideos2 = (song = (Song) playbackItemM17259b).getEditorialVideos()) == null || editorialVideos2.isEmpty())) {
            C13900w0 c13900w0 = C13900w0.f48432a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c();
            C5817v c5817v = new C5817v(id2, i10, mediaMetadata);
            c13900w0.getClass();
            String id3 = song.getId();
            LruCache<String, C13900w0.a> lruCache = C13900w0.f48434c;
            C13900w0.a aVar3 = lruCache.get(id3);
            if (aVar3 == null) {
                lruCache.put(id3, new C13900w0.a(true));
                C7858c c7858c = C4087Y.f13770a;
                c6877dM6142a = C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c()));
                C4101g.m6221c(c6877dM6142a, null, null, new C13904y0(c13900w0, id3, song, c5817v, null), 3).mo6129G(new C0299W(id3, 6, song));
            } else if (aVar3.f48436b) {
                c6877dM6142a = null;
            } else {
                StoreMediaItemConverter.applyEditorialVideo(song, aVar3.f48435a);
                song.getTitle();
                lruCache.size();
                Objects.toString(song.getEditorialVideos());
                c6877dM6142a = null;
                z10 = true;
            }
            if (z10) {
                f47634e = null;
            } else if (c6877dM6142a != null) {
                C19981l.m26522d(id2);
                f47634e = new a(id2, song.getTitle(), c6877dM6142a);
            }
        }
        a aVar4 = f47634e;
        if (aVar4 != null) {
            if (id2 != null) {
                C13900w0 c13900w1 = C13900w0.f48432a;
                playbackItemM17259b.getTitle();
                C13647c c13647c = new C13647c(id2, mediaMetadata, playbackItemM17259b);
                c13900w1.getClass();
                C4101g.m6221c(aVar4.f47643c, null, null, new C13902x0(c13647c, null), 3).mo6129G(new C9581A(i10));
                return;
            }
            return;
        }
        Song song2 = playbackItemM17259b instanceof Song ? (Song) playbackItemM17259b : null;
        if (song2 != null && (editorialVideos = song2.getEditorialVideos()) != null && (!editorialVideos.isEmpty())) {
            String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(((Song) playbackItemM17259b).getEditorialVideos());
            C25746y.a aVarM32171a = mediaMetadata.m32171a();
            Bundle bundle2 = new Bundle();
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle2.putAll(bundle);
            bundle2.putString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS, strSerializeStringObjectMap);
            aVarM32171a.f89144I = bundle2;
            mediaMetadata = new C25746y(aVarM32171a);
        }
        m17287D(mediaMetadata);
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayWhenReadyChanged(boolean z10, int i10) {
        boolean z11;
        while (true) {
            C4901y0 c4901y0 = f47635f;
            Object value = c4901y0.getValue();
            C13641a c13641aM17277a = (C13641a) value;
            if (c13641aM17277a.f47591b != z10) {
                C19981l.m26525g(f47630a, "<this>");
                z11 = z10;
                c13641aM17277a = C13641a.m17277a(c13641aM17277a, null, z11, null, null, null, null, 61);
            } else {
                z11 = z10;
            }
            if (c4901y0.compareAndSet(value, c13641aM17277a)) {
                break;
            } else {
                z10 = z11;
            }
        }
        Iterator<InterfaceC25705F.c> it = f47631b.iterator();
        while (it.hasNext()) {
            it.next().onPlayWhenReadyChanged(z11, i10);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlaybackStateChanged(int i10) {
        Iterator<T> it = f47631b.iterator();
        while (it.hasNext()) {
            ((InterfaceC25705F.c) it.next()).onPlaybackStateChanged(i10);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onPlayerError(C25703D error) {
        C19981l.m26525g(error, "error");
        Iterator<T> it = f47631b.iterator();
        while (it.hasNext()) {
            ((InterfaceC25705F.c) it.next()).onPlayerError(error);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onRepeatModeChanged(int i10) {
        Iterator<InterfaceC25705F.c> it = f47631b.iterator();
        while (it.hasNext()) {
            it.next().onRepeatModeChanged(i10);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onShuffleModeEnabledChanged(boolean z10) {
        Iterator<InterfaceC25705F.c> it = f47631b.iterator();
        while (it.hasNext()) {
            it.next().onShuffleModeEnabledChanged(z10);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onTimelineChanged(AbstractC25712M timeline, int i10) {
        C19981l.m26525g(timeline, "timeline");
        Iterator<InterfaceC25705F.c> it = f47631b.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(timeline, i10);
        }
    }

    @Override // p987z3.InterfaceC25705F.c
    public final void onVideoSizeChanged(C25721W videoSize) {
        C19981l.m26525g(videoSize, "videoSize");
        Iterator<T> it = f47631b.iterator();
        while (it.hasNext()) {
            ((InterfaceC25705F.c) it.next()).onVideoSizeChanged(videoSize);
        }
    }

    @Override // p196J4.C2544B.a
    /* JADX INFO: renamed from: u */
    public final void mo4143u(C2544B controller, Bundle extras) {
        C19981l.m26525g(controller, "controller");
        C19981l.m26525g(extras, "extras");
        Boolean boolValueOf = Boolean.valueOf(extras.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION, false));
        C4901y0 c4901y0 = f47637h;
        c4901y0.getClass();
        c4901y0.m7131j(null, boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(extras.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, false));
        C4901y0 c4901y1 = f47639j;
        c4901y1.getClass();
        c4901y1.m7131j(null, boolValueOf2);
        Iterator<C2544B.a> it = f47632c.iterator();
        while (it.hasNext()) {
            it.next().mo4143u(controller, extras);
        }
    }
}
