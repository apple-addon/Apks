package com.apple.android.music.player;

import H.C1151a;
import J4.C1483x;
import J4.r4;
import J4.v4;
import Nj.C1699g;
import Sa.C2147v;
import Uj.C2505d;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.util.SerializationUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import p202ja.C5143u0;

/* JADX INFO: renamed from: com.apple.android.music.player.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3890e implements z3.F.c, C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3890e f46359a = new C3890e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArraySet<z3.F.c> f46360b = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArraySet<J4.B.a> f46361c = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Handler f46362d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f46363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Qj.y0 f46364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Qj.l0 f46365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qj.y0 f46366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Qj.l0 f46367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Qj.y0 f46368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Qj.l0 f46369k;

    /* JADX INFO: renamed from: com.apple.android.music.player.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f46370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f46371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2505d f46372c;

        public a(String str, String str2, C2505d c2505d) {
            this.f46370a = str;
            this.f46371b = str2;
            this.f46372c = c2505d;
        }
    }

    static {
        Qj.y0 y0VarA = Qj.z0.a(C3882a.f46318g);
        f46364f = y0VarA;
        f46365g = com.apple.android.music.library3.Q0.f(y0VarA);
        Boolean bool = Boolean.FALSE;
        Qj.y0 y0VarA2 = Qj.z0.a(bool);
        f46366h = y0VarA2;
        f46367i = com.apple.android.music.library3.Q0.f(y0VarA2);
        Qj.y0 y0VarA3 = Qj.z0.a(bool);
        f46368j = y0VarA3;
        f46369k = com.apple.android.music.library3.Q0.f(y0VarA3);
    }

    public static final void E(z3.F.c playerListener) {
        kotlin.jvm.internal.l.g(playerListener, "playerListener");
        CopyOnWriteArraySet<z3.F.c> copyOnWriteArraySet = f46360b;
        copyOnWriteArraySet.add(playerListener);
        copyOnWriteArraySet.size();
    }

    public static final void F(J4.B.a mediaControllerListener) {
        kotlin.jvm.internal.l.g(mediaControllerListener, "mediaControllerListener");
        CopyOnWriteArraySet<J4.B.a> copyOnWriteArraySet = f46361c;
        if (copyOnWriteArraySet.add(mediaControllerListener)) {
            copyOnWriteArraySet.size();
        }
    }

    public static final void G(z3.F.c playerListener) {
        kotlin.jvm.internal.l.g(playerListener, "playerListener");
        f46360b.remove(playerListener);
    }

    public static final void H(J4.B.a mediaControllerListener) {
        kotlin.jvm.internal.l.g(mediaControllerListener, "mediaControllerListener");
        CopyOnWriteArraySet<J4.B.a> copyOnWriteArraySet = f46361c;
        if (copyOnWriteArraySet.remove(mediaControllerListener)) {
            copyOnWriteArraySet.size();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    public static C3882a I(C3882a c3882a, p509z3.y yVar) {
        Long l;
        Long l10;
        Long l11;
        String string;
        String string2;
        Bundle bundle = yVar != null ? yVar.f87167J : null;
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
        return C3882a.a(c3882a, str, false, str2, l11, l, l10, 2);
    }

    public static final void release() {
        a aVar = f46363e;
        if (aVar != null) {
            C2505d c2505d = aVar.f46372c;
            StringBuilder sbH = C1151a.h("from release(): Media session or main fragment is destroyed. Canceling: ", aVar.f46370a, " (");
            sbH.append(aVar.f46371b);
            sbH.append(")");
            Nj.H.c(c2505d, sbH.toString(), null);
        }
        f46363e = null;
    }

    public final void D(p509z3.y yVar) {
        Qj.y0 y0Var;
        Object value;
        do {
            y0Var = f46364f;
            value = y0Var.getValue();
            f46359a.getClass();
        } while (!y0Var.compareAndSet(value, I((C3882a) value, yVar)));
        if (yVar != null) {
            Iterator<z3.F.c> it = f46360b.iterator();
            while (it.hasNext()) {
                it.next().onMediaMetadataChanged(yVar);
            }
        }
    }

    @Override // J4.B.a
    public final Zf.q<v4> i(J4.B controller, r4 r4Var, Bundle args) {
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(args, "args");
        CopyOnWriteArraySet<J4.B.a> copyOnWriteArraySet = f46361c;
        copyOnWriteArraySet.size();
        Iterator<J4.B.a> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            it.next().i(controller, r4Var, args);
        }
        return F9.i.e(0);
    }

    @Override // J4.B.a
    public final void l(J4.B controller) {
        kotlin.jvm.internal.l.g(controller, "controller");
        CopyOnWriteArraySet<J4.B.a> copyOnWriteArraySet = f46361c;
        copyOnWriteArraySet.size();
        CopyOnWriteArraySet<z3.F.c> copyOnWriteArraySet2 = f46360b;
        copyOnWriteArraySet2.size();
        release();
        C3882a c3882a = C3882a.f46318g;
        Qj.y0 y0Var = f46364f;
        y0Var.getClass();
        y0Var.j(null, c3882a);
        Boolean bool = Boolean.FALSE;
        Qj.y0 y0Var2 = f46366h;
        y0Var2.getClass();
        y0Var2.j(null, bool);
        Qj.y0 y0Var3 = f46368j;
        y0Var3.getClass();
        y0Var3.j(null, bool);
        Iterator<J4.B.a> it = copyOnWriteArraySet.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            J4.B.a next = it.next();
            it.remove();
            next.l(controller);
        }
        copyOnWriteArraySet2.clear();
    }

    @Override // z3.F.c
    public final void onCues(B3.c cueGroup) {
        kotlin.jvm.internal.l.g(cueGroup, "cueGroup");
        Iterator<T> it = f46360b.iterator();
        while (it.hasNext()) {
            ((z3.F.c) it.next()).onCues(cueGroup);
        }
    }

    @Override // z3.F.c
    public final void onEvents(p509z3.F player, z3.F.b bVar) {
        kotlin.jvm.internal.l.g(player, "player");
        Iterator<z3.F.c> it = f46360b.iterator();
        while (it.hasNext()) {
            it.next().onEvents(player, bVar);
        }
    }

    @Override // z3.F.c
    public final void onMediaMetadataChanged(p509z3.y yVar) {
        Map<String, Object> editorialVideos;
        Song song;
        Map<String, Object> editorialVideos2;
        C2505d c2505dA;
        p509z3.y mediaMetadata = yVar;
        int i10 = 2;
        kotlin.jvm.internal.l.g(mediaMetadata, "mediaMetadata");
        PlaybackItem playbackItemB = P.b(mediaMetadata);
        String id2 = playbackItemB.getId();
        a aVar = f46363e;
        if (!kotlin.jvm.internal.l.c(id2, aVar != null ? aVar.f46370a : null)) {
            a aVar2 = f46363e;
            if (aVar2 != null) {
                C2505d c2505d = aVar2.f46372c;
                String str = aVar2.f46370a;
                String title = playbackItemB.getTitle();
                StringBuilder sbH = C1151a.h("from onMetadataChanged(): PlaybackItem changed. Canceling: ", str, " (");
                G4.A.c(sbH, aVar2.f46371b, ")   New: ", id2, " (");
                sbH.append(title);
                sbH.append(")");
                Nj.H.c(c2505d, sbH.toString(), null);
            }
            f46363e = null;
        }
        boolean z10 = false;
        Bundle bundle = mediaMetadata.f87167J;
        boolean z11 = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIBRARY_ITEM) : false;
        if (C5143u0.c() && z11 && (playbackItemB instanceof Song) && ((editorialVideos2 = (song = (Song) playbackItemB).getEditorialVideos()) == null || editorialVideos2.isEmpty())) {
            C3973w0 c3973w0 = C3973w0.f47153a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c();
            C2147v c2147v = new C2147v(id2, i10, mediaMetadata);
            c3973w0.getClass();
            String id3 = song.getId();
            LruCache<String, C3973w0.a> lruCache = C3973w0.f47155c;
            C3973w0.a aVar3 = lruCache.get(id3);
            if (aVar3 == null) {
                lruCache.put(id3, new C3973w0.a(true));
                Xj.c cVar = Nj.Y.f13596a;
                c2505dA = Nj.H.a(Xj.b.f26480b.plus(Gj.p.c()));
                C1699g.c(c2505dA, null, null, new C3977y0(c3973w0, id3, song, c2147v, null), 3).G(new Ba.W(id3, 6, song));
            } else if (aVar3.f47157b) {
                c2505dA = null;
            } else {
                StoreMediaItemConverter.applyEditorialVideo(song, aVar3.f47156a);
                song.getTitle();
                lruCache.size();
                Objects.toString(song.getEditorialVideos());
                c2505dA = null;
                z10 = true;
            }
            if (z10) {
                f46363e = null;
            } else if (c2505dA != null) {
                kotlin.jvm.internal.l.d(id2);
                f46363e = new a(id2, song.getTitle(), c2505dA);
            }
        }
        a aVar4 = f46363e;
        if (aVar4 != null) {
            if (id2 != null) {
                C3973w0 c3973w1 = C3973w0.f47153a;
                playbackItemB.getTitle();
                C3886c c3886c = new C3886c(id2, mediaMetadata, playbackItemB);
                c3973w1.getClass();
                C1699g.c(aVar4.f46372c, null, null, new C3975x0(c3886c, null), 3).G(new p024b0.A(i10));
                return;
            }
            return;
        }
        Song song2 = playbackItemB instanceof Song ? (Song) playbackItemB : null;
        if (song2 != null && (editorialVideos = song2.getEditorialVideos()) != null && (!editorialVideos.isEmpty())) {
            String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(((Song) playbackItemB).getEditorialVideos());
            z3.y.a aVarA = mediaMetadata.a();
            Bundle bundle2 = new Bundle();
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle2.putAll(bundle);
            bundle2.putString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS, strSerializeStringObjectMap);
            aVarA.f87201I = bundle2;
            mediaMetadata = new p509z3.y(aVarA);
        }
        D(mediaMetadata);
    }

    @Override // z3.F.c
    public final void onPlayWhenReadyChanged(boolean z10, int i10) {
        boolean z11;
        while (true) {
            Qj.y0 y0Var = f46364f;
            Object value = y0Var.getValue();
            C3882a c3882aA = (C3882a) value;
            if (c3882aA.f46320b != z10) {
                kotlin.jvm.internal.l.g(f46359a, "<this>");
                z11 = z10;
                c3882aA = C3882a.a(c3882aA, null, z11, null, null, null, null, 61);
            } else {
                z11 = z10;
            }
            if (y0Var.compareAndSet(value, c3882aA)) {
                break;
            } else {
                z10 = z11;
            }
        }
        Iterator<z3.F.c> it = f46360b.iterator();
        while (it.hasNext()) {
            it.next().onPlayWhenReadyChanged(z11, i10);
        }
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int i10) {
        Iterator<T> it = f46360b.iterator();
        while (it.hasNext()) {
            ((z3.F.c) it.next()).onPlaybackStateChanged(i10);
        }
    }

    @Override // z3.F.c
    public final void onPlayerError(p509z3.D error) {
        kotlin.jvm.internal.l.g(error, "error");
        Iterator<T> it = f46360b.iterator();
        while (it.hasNext()) {
            ((z3.F.c) it.next()).onPlayerError(error);
        }
    }

    @Override // z3.F.c
    public final void onRepeatModeChanged(int i10) {
        Iterator<z3.F.c> it = f46360b.iterator();
        while (it.hasNext()) {
            it.next().onRepeatModeChanged(i10);
        }
    }

    @Override // z3.F.c
    public final void onShuffleModeEnabledChanged(boolean z10) {
        Iterator<z3.F.c> it = f46360b.iterator();
        while (it.hasNext()) {
            it.next().onShuffleModeEnabledChanged(z10);
        }
    }

    @Override // z3.F.c
    public final void onTimelineChanged(p509z3.M timeline, int i10) {
        kotlin.jvm.internal.l.g(timeline, "timeline");
        Iterator<z3.F.c> it = f46360b.iterator();
        while (it.hasNext()) {
            it.next().onTimelineChanged(timeline, i10);
        }
    }

    @Override // z3.F.c
    public final void onVideoSizeChanged(p509z3.W videoSize) {
        kotlin.jvm.internal.l.g(videoSize, "videoSize");
        Iterator<T> it = f46360b.iterator();
        while (it.hasNext()) {
            ((z3.F.c) it.next()).onVideoSizeChanged(videoSize);
        }
    }

    @Override // J4.B.a
    public final void u(J4.B controller, Bundle extras) {
        kotlin.jvm.internal.l.g(controller, "controller");
        kotlin.jvm.internal.l.g(extras, "extras");
        Boolean boolValueOf = Boolean.valueOf(extras.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION, false));
        Qj.y0 y0Var = f46366h;
        y0Var.getClass();
        y0Var.j(null, boolValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(extras.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, false));
        Qj.y0 y0Var2 = f46368j;
        y0Var2.getClass();
        y0Var2.j(null, boolValueOf2);
        Iterator<J4.B.a> it = f46361c.iterator();
        while (it.hasNext()) {
            it.next().u(controller, extras);
        }
    }
}
