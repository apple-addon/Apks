package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.mediaservices.javanative.common.MediaPlatformError;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SVMediaError {
    private a errorCode;
    private MediaErr.MediaError nativeError;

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
        CloudServiceEntityChangesError(BR.offline),
        CloudServiceDeferringPlaybackChangesError(BR.onClickListener),
        CloudServiceInvalidLocalRevisionNumber(BR.onHeaderClickListener),
        CloudServiceInvalidBag(BR.outOfSync),
        DeviceOutOfMemory(999),
        InvalidMLInstance(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
        NoInternetAccess(1001),
        SavingPlaylistBusy(1002),
        InvalidResources(1003),
        InvalidState(1004);

        int errorType;

        a(int i10) {
            this.errorType = i10;
        }

        public final int a() {
            return this.errorType;
        }
    }

    public SVMediaError() {
        this.errorCode = a.Unknown;
    }

    private a parserPlatformError(MediaPlatformError.ErrorCondition errorCondition) {
        a aVar = a.Platform;
        if (errorCondition == null) {
            return aVar;
        }
        MediaPlatformError.a mediaErrorCode = errorCondition.getMediaErrorCode();
        Objects.toString(mediaErrorCode);
        return (mediaErrorCode.equals(MediaPlatformError.a.DatabaseDiskFull) || mediaErrorCode.equals(MediaPlatformError.a.DatabaseOutOfMemory)) ? a.DeviceOutOfMemory : aVar;
    }

    public a code() {
        return this.errorCode;
    }

    public SVMediaError(int i10) {
        for (a aVar : a.values()) {
            if (aVar.errorType == i10) {
                this.errorCode = aVar;
            }
        }
        aVar = a.Unknown;
        this.errorCode = aVar;
    }

    public SVMediaError(a aVar) {
        this.errorCode = aVar;
    }

    public SVMediaError(MediaErr.MediaError mediaError) {
        a aVar;
        if (mediaError != null) {
            int iErrorCode = mediaError.errorCode();
            a[] aVarArrValues = a.values();
            int length = aVarArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    aVar = aVarArrValues[i10];
                    if (aVar.errorType == iErrorCode) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    aVar = a.Unknown;
                    break;
                }
            }
            this.errorCode = aVar;
            this.nativeError = mediaError;
            if (aVar == a.Platform) {
                this.errorCode = parserPlatformError(mediaError.platformErrorCondition());
                return;
            }
            return;
        }
        this.errorCode = a.Unknown;
    }
}
