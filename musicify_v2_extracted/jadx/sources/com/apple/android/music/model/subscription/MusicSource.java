package com.apple.android.music.model.subscription;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicSource;", "", "<init>", "(Ljava/lang/String;I)V", "CARRIER", "APPLE", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MusicSource {
    CARRIER,
    APPLE;

    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicSource$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicSource;", "value", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final MusicSource fromString(String value) {
            if (l.c(value, "Carrier")) {
                return MusicSource.CARRIER;
            }
            if (l.c(value, "Apple")) {
                return MusicSource.APPLE;
            }
            return null;
        }

        private Companion() {
        }
    }

    public static a<MusicSource> getEntries() {
        return $ENTRIES;
    }
}
