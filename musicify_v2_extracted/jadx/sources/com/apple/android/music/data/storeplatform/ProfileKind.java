package com.apple.android.music.data.storeplatform;

import Sa.F;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p044bk.c;
import p044bk.h;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind;", "", "<init>", "(Ljava/lang/String;I)V", "KIND_ALBUM", "KIND_ARTIST", "KIND_BRAND", "KIND_ITUNES_BRAND", "KIND_MUSICVIDEO", "KIND_PLAYLIST", "KIND_RADIO_STATION", "KIND_SONG", "KIND_UPLOADED_VIDEO", "KIND_UPLOADED_AUDIO", "KIND_STATION", "KIND_ML_GENRE", "KIND_ML_COMPOSER", "KIND_ML_COMPILATIONS", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public enum ProfileKind {
    KIND_ALBUM,
    KIND_ARTIST,
    KIND_BRAND,
    KIND_ITUNES_BRAND,
    KIND_MUSICVIDEO,
    KIND_PLAYLIST,
    KIND_RADIO_STATION,
    KIND_SONG,
    KIND_UPLOADED_VIDEO,
    KIND_UPLOADED_AUDIO,
    KIND_STATION,
    KIND_ML_GENRE,
    KIND_ML_COMPOSER,
    KIND_ML_COMPILATIONS;

    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k<c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new F(5));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/storeplatform/ProfileKind;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ c get$cachedSerializer() {
            return (c) ProfileKind.$cachedSerializer$delegate.getValue();
        }

        public final c<ProfileKind> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ c _init_$_anonymous_() {
        return L0.a.j("com.apple.android.music.data.storeplatform.ProfileKind", values(), new String[]{Relationship.ALBUM_RELATIONSHIP_KEY, "artist", "brand", "iTunesBrand", "musicVideo", Relationship.PLAYLIST_RELATIONSHIP_KEY, "radioStation", Relationship.SONG_RELATIONSHIP_KEY, "uploadedVideo", "uploadedAudio", Relationship.STATION_RELATIONSHIP_KEY, null, null, null}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public static a<ProfileKind> getEntries() {
        return $ENTRIES;
    }
}
