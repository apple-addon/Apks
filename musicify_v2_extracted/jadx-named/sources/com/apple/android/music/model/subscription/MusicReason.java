package com.apple.android.music.model.subscription;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/MusicReason;", "", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "INDIVIDUAL", "FAMILY", "MEMBER", "CARRIER", "NOT_LOGGED_IN", "INVALID_TOKEN", "STUDENT_INDIVIDUAL", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum MusicReason {
    INDIVIDUAL("Individual"),
    FAMILY("Family"),
    MEMBER("Member"),
    CARRIER("Carrier"),
    NOT_LOGGED_IN("NotLoggedIn"),
    INVALID_TOKEN("InvalidToken"),
    STUDENT_INDIVIDUAL("StudentIndividual");

    private final String displayName;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/subscription/MusicReason$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicReason;", "value", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final MusicReason fromString(String value) {
            if (value == null) {
                return null;
            }
            switch (value.hashCode()) {
                case -2075953448:
                    if (value.equals("Carrier")) {
                        return MusicReason.CARRIER;
                    }
                    return null;
                case -1993902406:
                    if (value.equals("Member")) {
                        return MusicReason.MEMBER;
                    }
                    return null;
                case -187442662:
                    if (value.equals("NotLoggedIn")) {
                        return MusicReason.NOT_LOGGED_IN;
                    }
                    return null;
                case -53677292:
                    if (value.equals("StudentIndividual")) {
                        return MusicReason.STUDENT_INDIVIDUAL;
                    }
                    return null;
                case 681234018:
                    if (value.equals("InvalidToken")) {
                        return MusicReason.INVALID_TOKEN;
                    }
                    return null;
                case 1947172537:
                    if (value.equals("Individual")) {
                        return MusicReason.INDIVIDUAL;
                    }
                    return null;
                case 2096973700:
                    if (value.equals("Family")) {
                        return MusicReason.FAMILY;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private Companion() {
        }
    }

    MusicReason(String str) {
        this.displayName = str;
    }

    public static InterfaceC18961a<MusicReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDisplayName() {
        return this.displayName;
    }
}
