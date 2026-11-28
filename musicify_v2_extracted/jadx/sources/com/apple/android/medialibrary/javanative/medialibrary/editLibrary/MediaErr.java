package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import com.apple.android.mediaservices.javanative.common.MediaPlatformError;
import com.apple.android.music.playback.BR;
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

        public a getMediaErrorCode() {
            int iErrorCode = errorCode();
            for (a aVar : a.values()) {
                if (aVar.errorType == iErrorCode) {
                    return aVar;
                }
            }
            return a.Unknown;
        }

        @ByRef
        @Const
        public native MediaPlatformError.ErrorCondition platformErrorCondition();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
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
        InvalidEntity(BR.inviter_email_id),
        CloudServiceClientError(BR.negativeOptionDrawable),
        CloudServiceServerError(BR.networkBadgeUrl),
        CloudServiceHTTPRedirection(BR.networkBadgeVisible),
        CloudServiceDSIDInvalid(BR.nonProfileFollowButtonText),
        CloudServiceItemIDInvalid(BR.normalScale),
        CloudServiceSessionNotInitialized(BR.notes),
        CloudServiceSessionAlreadyInitialized(BR.nrPlayShareParticipants),
        CloudServiceMultipleDatabasesFoundError(BR.nrPlayShareParticipantsText),
        CloudServiceNoPlaylistsFoundError(BR.numOfItems),
        CloudServiceSagaAddComputerError(BR.numberSongs),
        CloudServicePinsFull(961);

        private final int errorType;

        a(int i10) {
            this.errorType = i10;
        }

        public final int e() {
            return this.errorType;
        }
    }

    static {
        Loader.load();
    }
}
