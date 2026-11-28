package com.apple.android.music.model.subscription;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/MusicStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "UNLINKED", "GLIDE", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum MusicStatus {
    ENABLED,
    DISABLED,
    UNLINKED,
    GLIDE;

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/MusicStatus$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicStatus;", "value", "", "default", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ MusicStatus fromString$default(Companion companion, String str, MusicStatus musicStatus, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                musicStatus = MusicStatus.DISABLED;
            }
            return companion.fromString(str, musicStatus);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final MusicStatus fromString(String value, MusicStatus musicStatus) {
            C19981l.m26525g(musicStatus, "default");
            if (value != null) {
                switch (value.hashCode()) {
                    case -151518702:
                        if (value.equals("Unlinked")) {
                            return MusicStatus.UNLINKED;
                        }
                        break;
                    case 55059233:
                        if (value.equals("Enabled")) {
                            return MusicStatus.ENABLED;
                        }
                        break;
                    case 68891525:
                        if (value.equals("Glide")) {
                            return MusicStatus.GLIDE;
                        }
                        break;
                    case 335584924:
                        if (value.equals("Disabled")) {
                            return MusicStatus.DISABLED;
                        }
                        break;
                }
            }
            return musicStatus;
        }

        private Companion() {
        }
    }

    public static InterfaceC18961a<MusicStatus> getEntries() {
        return $ENTRIES;
    }
}
