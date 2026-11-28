package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import A6.e;
import G6.d;
import Xh.b;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p434v6.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class LibraryEntityChangedCallback extends FunctionPointer {
    private static final String TAG = "LibraryEntityChangedCallback";
    private d handler;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37765a;

        static {
            int[] iArr = new int[MediaLibrary.e.values().length];
            f37765a = iArr;
            try {
                iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeArtist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeAlbumArtist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeGenre.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeComposer.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeTrack.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37765a[MediaLibrary.e.EntityTypeUnknown.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public LibraryEntityChangedCallback(d dVar) {
        allocate();
        this.handler = dVar;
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
            int64VectorNative.deallocate();
        }
        return arrayList;
    }

    private int mapEntityTypeToContentType(MediaLibrary.e eVar) {
        switch (a.f37765a[eVar.ordinal()]) {
            case 1:
                return 4;
            case 2:
            case 3:
                return 6;
            case 4:
                return 8;
            case 5:
                return 3;
            case 6:
                return 7;
            default:
                return 1;
        }
    }

    public void call(@ByRef @Const SVEntityChangedEvent.EntityChangedEventPtr entityChangedEventPtr) {
        Objects.toString(entityChangedEventPtr);
        if (entityChangedEventPtr == null || entityChangedEventPtr.get() == null) {
            return;
        }
        long jEntityPid = entityChangedEventPtr.get().entityPid();
        int iContentType = entityChangedEventPtr.get().contentType();
        Int64Vector.Int64VectorNative int64VectorNativeAdded = entityChangedEventPtr.get().added();
        Int64Vector.Int64VectorNative int64VectorNativeRemoved = entityChangedEventPtr.get().removed();
        int iPlaylistEventType = entityChangedEventPtr.get().playlistEventType();
        long jEntityNewPid = entityChangedEventPtr.get().entityNewPid();
        int iMapEntityTypeToContentType = mapEntityTypeToContentType(MediaLibrary.e.a(iContentType));
        p434v6.d.Companion.getClass();
        p434v6.d playlistEventType = p434v6.d.allValues[iPlaylistEventType];
        List<Long> added = convertNativeVectorToList(int64VectorNativeAdded);
        List<Long> removed = convertNativeVectorToList(int64VectorNativeRemoved);
        l.g(playlistEventType, "playlistEventType");
        l.g(added, "added");
        l.g(removed, "removed");
        c cVar = new c();
        cVar.f77402a = jEntityPid;
        cVar.f77403b = iMapEntityTypeToContentType;
        cVar.f77404c = playlistEventType;
        cVar.f77405d = added;
        cVar.f77406e = removed;
        cVar.f77407f = jEntityNewPid;
        b bVar = ((com.apple.android.medialibrary.library.a) ((e) this.handler).f332b).f37789s;
        if (bVar.p()) {
            bVar.c(cVar);
        }
    }

    public LibraryEntityChangedCallback() {
        allocate();
    }
}
