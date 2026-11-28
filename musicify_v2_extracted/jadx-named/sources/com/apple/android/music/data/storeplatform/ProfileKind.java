package com.apple.android.music.data.storeplatform;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.C17167h0;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p234L0.C3408a;
import p388Sa.C5769F;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind;", "", "<init>", "(Ljava/lang/String;I)V", "KIND_ALBUM", "KIND_ARTIST", "KIND_BRAND", "KIND_ITUNES_BRAND", "KIND_MUSICVIDEO", "KIND_PLAYLIST", "KIND_RADIO_STATION", "KIND_SONG", "KIND_UPLOADED_VIDEO", "KIND_UPLOADED_AUDIO", "KIND_STATION", "KIND_ML_GENRE", "KIND_ML_COMPOSER", "KIND_ML_COMPILATIONS", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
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

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C5769F(5));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/storeplatform/ProfileKind;", "serializer", "()Lbk/c;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
            return (InterfaceC10091c) ProfileKind.$cachedSerializer$delegate.getValue();
        }

        public final InterfaceC10091c<ProfileKind> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC10091c _init_$_anonymous_() {
        return C3408a.m5305j("com.apple.android.music.data.storeplatform.ProfileKind", values(), new String[]{Relationship.ALBUM_RELATIONSHIP_KEY, "artist", "brand", "iTunesBrand", "musicVideo", Relationship.PLAYLIST_RELATIONSHIP_KEY, "radioStation", Relationship.SONG_RELATIONSHIP_KEY, "uploadedVideo", "uploadedAudio", Relationship.STATION_RELATIONSHIP_KEY, null, null, null}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null, null, null, null});
    }

    public static InterfaceC18961a<ProfileKind> getEntries() {
        return $ENTRIES;
    }
}
