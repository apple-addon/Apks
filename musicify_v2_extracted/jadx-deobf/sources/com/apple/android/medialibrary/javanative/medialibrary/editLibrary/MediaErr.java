package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import com.apple.android.mediaservices.javanative.common.MediaPlatformError;
import com.apple.android.music.playback.C13449BR;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"Error.h"}, link = {"medialibrarycore"})
public class MediaErr {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::MediaError"})
    public class MediaError extends Pointer {
        public MediaError() {
        }

        @Cast({"mlcore::MediaErrorCode"})
        public native int errorCode();

        public EnumC10490a getMediaErrorCode() {
            int iErrorCode = errorCode();
            for (EnumC10490a enumC10490a : EnumC10490a.values()) {
                if (enumC10490a.errorType == iErrorCode) {
                    return enumC10490a;
                }
            }
            return EnumC10490a.Unknown;
        }

        @ByRef
        @Const
        public native MediaPlatformError.ErrorCondition platformErrorCondition();
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10490a {
        NoError(0),
        Unknown(1),
        Unimplemented(2),
        Platform(3),
        ParseError(4),
        FairPlayError(5),
        OutOfBounds(6),
        ImportCancelled(100),
        ImportParsingFailure(101),
        ImportFileError(102),
        ImportTrackNonexistent(103),
        InvalidEntityRevision(200),
        InvalidEntity(C13449BR.inviter_email_id),
        CloudServiceClientError(C13449BR.negativeOptionDrawable),
        CloudServiceServerError(C13449BR.networkBadgeUrl),
        CloudServiceHTTPRedirection(C13449BR.networkBadgeVisible),
        CloudServiceDSIDInvalid(C13449BR.nonProfileFollowButtonText),
        CloudServiceItemIDInvalid(C13449BR.normalScale),
        CloudServiceSessionNotInitialized(C13449BR.notes),
        CloudServiceSessionAlreadyInitialized(C13449BR.nrPlayShareParticipants),
        CloudServiceMultipleDatabasesFoundError(C13449BR.nrPlayShareParticipantsText),
        CloudServiceNoPlaylistsFoundError(C13449BR.numOfItems),
        CloudServiceSagaAddComputerError(C13449BR.numberSongs),
        CloudServicePinsFull(961);

        private final int errorType;

        EnumC10490a(int i10) {
            this.errorType = i10;
        }

        /* JADX INFO: renamed from: e */
        public final int m15053e() {
            return this.errorType;
        }
    }

    static {
        Loader.load();
    }
}
