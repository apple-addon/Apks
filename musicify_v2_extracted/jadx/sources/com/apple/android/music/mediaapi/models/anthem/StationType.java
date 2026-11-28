package com.apple.android.music.mediaapi.models.anthem;

import Rb.C1877f;
import com.google.android.gms.internal.measurement.C4609h0;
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
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/StationType;", "", "typeId", "", "<init>", "(Ljava/lang/String;II)V", "getTypeId", "()I", "SongSeeded", "ArtistSeeded", "Format", "Editorial", "Streaming", "GracenoteGenre", "Siri", "User", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public enum StationType {
    SongSeeded(1),
    ArtistSeeded(2),
    Format(3),
    Editorial(4),
    Streaming(5),
    GracenoteGenre(6),
    Siri(7),
    User(8);

    private final int typeId;
    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k<c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new C1877f(5));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/StationType;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ c get$cachedSerializer() {
            return (c) StationType.$cachedSerializer$delegate.getValue();
        }

        public final c<StationType> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    StationType(int i10) {
        this.typeId = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ c _init_$_anonymous_() {
        return L0.a.k("com.apple.android.music.mediaapi.models.anthem.StationType", values());
    }

    public static a<StationType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeId() {
        return this.typeId;
    }
}
