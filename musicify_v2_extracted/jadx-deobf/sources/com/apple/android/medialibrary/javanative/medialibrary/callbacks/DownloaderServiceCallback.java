package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Platform;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p911v6.EnumC23673d;
import p911v6.InterfaceC23675f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class DownloaderServiceCallback extends FunctionPointer {
    private static final String TAG = "DownloaderServiceCallback";
    private final InterfaceC23675f proxy;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C10488a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38357a;

        static {
            int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
            f38357a = iArr;
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38357a[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38357a[MediaLibrary.EnumC10500e.EntityTypeTrack.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public DownloaderServiceCallback(InterfaceC23675f interfaceC23675f) {
        allocate();
        this.proxy = interfaceC23675f;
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
        if (C10503a.m15114d0() == null || j10 == 0) {
            return;
        }
        this.proxy.mo15200c(j10);
    }

    public void call(@ByVal SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, @ByVal SVEntityChangedEvent.EntityChangedEventPtr entityChangedEventPtr) {
        int iPlaylistEventType;
        MediaLibrary mediaLibraryM15114d0;
        Objects.toString(sVMediaLibraryQueryResultsPtr);
        if (sVMediaLibraryQueryResultsPtr != null && sVMediaLibraryQueryResultsPtr.get() != null) {
            this.proxy.mo15198a(C10522i.m15158o(sVMediaLibraryQueryResultsPtr, true, "deorphan"));
        }
        if (entityChangedEventPtr == null || entityChangedEventPtr.get() == null) {
            return;
        }
        entityChangedEventPtr.get().playlistEventType();
        entityChangedEventPtr.get().entityPid();
        entityChangedEventPtr.get().contentType();
        if (entityChangedEventPtr.get().playlistEventType() == EnumC23673d.PINS_UPDATED.m30045e() && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null && SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(((C10503a) mediaLibraryM15114d0).f38367c).f11758a.getBoolean("pins_download", false)) {
            this.proxy.mo15199b();
            return;
        }
        long jEntityPid = entityChangedEventPtr.get().entityPid();
        MediaLibrary.EnumC10500e enumC10500eM15107a = MediaLibrary.EnumC10500e.m15107a(entityChangedEventPtr.get().contentType());
        Int64Vector.Int64VectorNative int64VectorNativeRemoved = entityChangedEventPtr.get().removed();
        int i10 = C10488a.f38357a[enumC10500eM15107a.ordinal()];
        if (i10 == 1) {
            entityChangedEventPtr.get().playlistEventType();
            List<Long> listConvertNativeVectorToList = convertNativeVectorToList(int64VectorNativeRemoved);
            listConvertNativeVectorToList.size();
            redownloadContainerIfNeeded(jEntityPid);
            if (listConvertNativeVectorToList.isEmpty() || (iPlaylistEventType = entityChangedEventPtr.get().playlistEventType()) == EnumC23673d.UPDATED_PLAYLIST.m30045e()) {
                return;
            }
            listConvertNativeVectorToList.size();
            this.proxy.mo15201d(listConvertNativeVectorToList, enumC10500eM15107a, iPlaylistEventType, jEntityPid);
            return;
        }
        if (i10 == 2) {
            List<Long> listConvertNativeVectorToList2 = convertNativeVectorToList(int64VectorNativeRemoved);
            listConvertNativeVectorToList2.size();
            if (!listConvertNativeVectorToList2.isEmpty()) {
                this.proxy.mo15201d(listConvertNativeVectorToList2, enumC10500eM15107a, entityChangedEventPtr.get().playlistEventType(), jEntityPid);
            }
        } else if (i10 != 3) {
            return;
        }
        List<Long> listConvertNativeVectorToList3 = convertNativeVectorToList(int64VectorNativeRemoved);
        listConvertNativeVectorToList3.size();
        if (listConvertNativeVectorToList3.isEmpty()) {
            return;
        }
        this.proxy.mo15201d(listConvertNativeVectorToList3, enumC10500eM15107a, entityChangedEventPtr.get().playlistEventType(), jEntityPid);
    }
}
