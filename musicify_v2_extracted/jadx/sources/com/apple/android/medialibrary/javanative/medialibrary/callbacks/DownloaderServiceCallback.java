package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.i;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import p434v6.d;
import p434v6.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class DownloaderServiceCallback extends FunctionPointer {
    private static final String TAG = "DownloaderServiceCallback";
    private final f proxy;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37764a;

        static {
            int[] iArr = new int[MediaLibrary.e.values().length];
            f37764a = iArr;
            try {
                iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37764a[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37764a[MediaLibrary.e.EntityTypeTrack.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public DownloaderServiceCallback(f fVar) {
        allocate();
        this.proxy = fVar;
    }

    private native void allocate();

    private List<Long> convertNativeVectorToList(Int64Vector.Int64VectorNative int64VectorNative) {
        ArrayList arrayList = new ArrayList();
        if (int64VectorNative != null && int64VectorNative.size() > 0) {
            long size = int64VectorNative.size();
            int i10 = 0;
            while (true) {
                long j10 = i10;
                if (j10 >= size) {
                    break;
                }
                arrayList.add(Long.valueOf(int64VectorNative.get(j10)));
                i10++;
            }
        }
        return arrayList;
    }

    private void redownloadContainerIfNeeded(long j10) {
        if (com.apple.android.medialibrary.library.a.d0() == null || j10 == 0) {
            return;
        }
        this.proxy.c(j10);
    }

    public void call(@ByVal SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, @ByVal SVEntityChangedEvent.EntityChangedEventPtr entityChangedEventPtr) {
        int iPlaylistEventType;
        MediaLibrary mediaLibraryD0;
        Objects.toString(sVMediaLibraryQueryResultsPtr);
        if (sVMediaLibraryQueryResultsPtr != null && sVMediaLibraryQueryResultsPtr.get() != null) {
            this.proxy.a(i.o(sVMediaLibraryQueryResultsPtr, true, "deorphan"));
        }
        if (entityChangedEventPtr == null || entityChangedEventPtr.get() == null) {
            return;
        }
        entityChangedEventPtr.get().playlistEventType();
        entityChangedEventPtr.get().entityPid();
        entityChangedEventPtr.get().contentType();
        if (entityChangedEventPtr.get().playlistEventType() == d.PINS_UPDATED.e() && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && L6.a.d(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37774c).f11624a.getBoolean("pins_download", false)) {
            this.proxy.b();
            return;
        }
        long jEntityPid = entityChangedEventPtr.get().entityPid();
        MediaLibrary.e eVarA = MediaLibrary.e.a(entityChangedEventPtr.get().contentType());
        Int64Vector.Int64VectorNative int64VectorNativeRemoved = entityChangedEventPtr.get().removed();
        int i10 = a.f37764a[eVarA.ordinal()];
        if (i10 == 1) {
            entityChangedEventPtr.get().playlistEventType();
            List<Long> listConvertNativeVectorToList = convertNativeVectorToList(int64VectorNativeRemoved);
            listConvertNativeVectorToList.size();
            redownloadContainerIfNeeded(jEntityPid);
            if (listConvertNativeVectorToList.isEmpty() || (iPlaylistEventType = entityChangedEventPtr.get().playlistEventType()) == d.UPDATED_PLAYLIST.e()) {
                return;
            }
            listConvertNativeVectorToList.size();
            this.proxy.d(listConvertNativeVectorToList, eVarA, iPlaylistEventType, jEntityPid);
            return;
        }
        if (i10 == 2) {
            List<Long> listConvertNativeVectorToList2 = convertNativeVectorToList(int64VectorNativeRemoved);
            listConvertNativeVectorToList2.size();
            if (!listConvertNativeVectorToList2.isEmpty()) {
                this.proxy.d(listConvertNativeVectorToList2, eVarA, entityChangedEventPtr.get().playlistEventType(), jEntityPid);
            }
        } else if (i10 != 3) {
            return;
        }
        List<Long> listConvertNativeVectorToList3 = convertNativeVectorToList(int64VectorNativeRemoved);
        listConvertNativeVectorToList3.size();
        if (listConvertNativeVectorToList3.isEmpty()) {
            return;
        }
        this.proxy.d(listConvertNativeVectorToList3, eVarA, entityChangedEventPtr.get().playlistEventType(), jEntityPid);
    }
}
