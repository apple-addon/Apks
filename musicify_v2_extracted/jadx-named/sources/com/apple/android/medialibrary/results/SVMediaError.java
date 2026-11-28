package com.apple.android.medialibrary.results;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.mediaservices.javanative.common.MediaPlatformError;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SVMediaError {
    private EnumC10513a errorCode;
    private MediaErr.MediaError nativeError;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.results.SVMediaError$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10513a {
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
        CloudServiceEntityChangesError(C13449BR.offline),
        CloudServiceDeferringPlaybackChangesError(C13449BR.onClickListener),
        CloudServiceInvalidLocalRevisionNumber(C13449BR.onHeaderClickListener),
        CloudServiceInvalidBag(C13449BR.outOfSync),
        DeviceOutOfMemory(999),
        InvalidMLInstance(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE),
        NoInternetAccess(1001),
        SavingPlaylistBusy(1002),
        InvalidResources(1003),
        InvalidState(1004);

        int errorType;

        EnumC10513a(int i10) {
            this.errorType = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m15147a() {
            return this.errorType;
        }
    }

    public SVMediaError() {
        this.errorCode = EnumC10513a.Unknown;
    }

    private EnumC10513a parserPlatformError(MediaPlatformError.ErrorCondition errorCondition) {
        EnumC10513a enumC10513a = EnumC10513a.Platform;
        if (errorCondition == null) {
            return enumC10513a;
        }
        MediaPlatformError.EnumC10528a mediaErrorCode = errorCondition.getMediaErrorCode();
        Objects.toString(mediaErrorCode);
        return (mediaErrorCode.equals(MediaPlatformError.EnumC10528a.DatabaseDiskFull) || mediaErrorCode.equals(MediaPlatformError.EnumC10528a.DatabaseOutOfMemory)) ? EnumC10513a.DeviceOutOfMemory : enumC10513a;
    }

    public EnumC10513a code() {
        return this.errorCode;
    }

    public SVMediaError(int i10) {
        for (EnumC10513a enumC10513a : EnumC10513a.values()) {
            if (enumC10513a.errorType == i10) {
                this.errorCode = enumC10513a;
            }
        }
        enumC10513a = EnumC10513a.Unknown;
        this.errorCode = enumC10513a;
    }

    public SVMediaError(EnumC10513a enumC10513a) {
        this.errorCode = enumC10513a;
    }

    public SVMediaError(MediaErr.MediaError mediaError) {
        EnumC10513a enumC10513a;
        if (mediaError != null) {
            int iErrorCode = mediaError.errorCode();
            EnumC10513a[] enumC10513aArrValues = EnumC10513a.values();
            int length = enumC10513aArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    enumC10513a = enumC10513aArrValues[i10];
                    if (enumC10513a.errorType == iErrorCode) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    enumC10513a = EnumC10513a.Unknown;
                    break;
                }
            }
            this.errorCode = enumC10513a;
            this.nativeError = mediaError;
            if (enumC10513a == EnumC10513a.Platform) {
                this.errorCode = parserPlatformError(mediaError.platformErrorCondition());
                return;
            }
            return;
        }
        this.errorCode = EnumC10513a.Unknown;
    }
}
