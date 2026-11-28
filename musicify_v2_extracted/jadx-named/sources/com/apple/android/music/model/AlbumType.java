package com.apple.android.music.model;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/model/AlbumType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "STANDARD", "DELUXE", "COMPILATION", "EP", "SINGLE", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum AlbumType {
    UNKNOWN(0),
    STANDARD(1),
    DELUXE(2),
    COMPILATION(3),
    EP(4),
    SINGLE(5);

    private final int value;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/AlbumType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/apple/android/music/model/AlbumType;", "value", "", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AlbumType fromInt(int value) {
            AlbumType next;
            Iterator<AlbumType> it = AlbumType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getValue() != value);
            AlbumType albumType = next;
            return albumType == null ? AlbumType.UNKNOWN : albumType;
        }

        private Companion() {
        }
    }

    AlbumType(int i10) {
        this.value = i10;
    }

    public static final AlbumType fromInt(int i10) {
        return INSTANCE.fromInt(i10);
    }

    public static InterfaceC18961a<AlbumType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
