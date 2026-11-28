package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p006A6.C0079e;
import p136G6.InterfaceC1565d;
import p494Xh.C7846b;
import p911v6.C23672c;
import p911v6.EnumC23673d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class LibraryEntityChangedCallback extends FunctionPointer {
    private static final String TAG = "LibraryEntityChangedCallback";
    private InterfaceC1565d handler;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C10489a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38358a;

        static {
            int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
            f38358a = iArr;
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeArtist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeAlbumArtist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeGenre.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeComposer.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeTrack.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f38358a[MediaLibrary.EnumC10500e.EntityTypeUnknown.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public LibraryEntityChangedCallback(InterfaceC1565d interfaceC1565d) {
        allocate();
        this.handler = interfaceC1565d;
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

    private int mapEntityTypeToContentType(MediaLibrary.EnumC10500e enumC10500e) {
        switch (C10489a.f38358a[enumC10500e.ordinal()]) {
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
        int iMapEntityTypeToContentType = mapEntityTypeToContentType(MediaLibrary.EnumC10500e.m15107a(iContentType));
        EnumC23673d.Companion.getClass();
        EnumC23673d playlistEventType = EnumC23673d.allValues[iPlaylistEventType];
        List<Long> added = convertNativeVectorToList(int64VectorNativeAdded);
        List<Long> removed = convertNativeVectorToList(int64VectorNativeRemoved);
        C19981l.m26525g(playlistEventType, "playlistEventType");
        C19981l.m26525g(added, "added");
        C19981l.m26525g(removed, "removed");
        C23672c c23672c = new C23672c();
        c23672c.f79159a = jEntityPid;
        c23672c.f79160b = iMapEntityTypeToContentType;
        c23672c.f79161c = playlistEventType;
        c23672c.f79162d = added;
        c23672c.f79163e = removed;
        c23672c.f79164f = jEntityNewPid;
        C7846b c7846b = ((C10503a) ((C0079e) this.handler).f295b).f38383s;
        if (c7846b.m10288p()) {
            c7846b.mo1744c(c23672c);
        }
    }

    public LibraryEntityChangedCallback() {
        allocate();
    }
}
