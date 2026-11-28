package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class LibraryEntityChangedCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "LibraryEntityChangedCallback";
    private G6.d handler;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37765a = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a = r0
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L54
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a     // Catch: java.lang.NoSuchFieldError -> L60
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                return
        }
    }

    public LibraryEntityChangedCallback() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public LibraryEntityChangedCallback(G6.d r1) {
            r0 = this;
            r0.<init>()
            r0.allocate()
            r0.handler = r1
            return
    }

    private native void allocate();

    private java.util.List<java.lang.Long> convertNativeVectorToList(com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r7) {
            r6 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r7 == 0) goto L2c
            long r0 = r7.size()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2c
            long r0 = r7.size()
            r2 = 0
        L16:
            long r3 = (long) r2
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 >= 0) goto L29
            long r3 = r7.get(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r6.add(r3)
            int r2 = r2 + 1
            goto L16
        L29:
            r7.deallocate()
        L2c:
            return r6
    }

    private int mapEntityTypeToContentType(com.apple.android.medialibrary.library.MediaLibrary.e r1) {
            r0 = this;
            int[] r0 = com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback.a.f37765a
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L14;
                case 4: goto L11;
                case 5: goto Lf;
                case 6: goto Ld;
                default: goto Lb;
            }
        Lb:
            r0 = 1
            return r0
        Ld:
            r0 = 7
            return r0
        Lf:
            r0 = 3
            return r0
        L11:
            r0 = 8
            return r0
        L14:
            r0 = 6
            return r0
        L16:
            r0 = 4
            return r0
    }

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent.EntityChangedEventPtr r10) {
            r9 = this;
            java.util.Objects.toString(r10)
            if (r10 == 0) goto L89
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r0 = r10.get()
            if (r0 == 0) goto L89
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r0 = r10.get()
            long r0 = r0.entityPid()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r2 = r10.get()
            int r2 = r2.contentType()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r3 = r10.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r3 = r3.added()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r4 = r10.get()
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r4 = r4.removed()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r5 = r10.get()
            int r5 = r5.playlistEventType()
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent$EntityChangedEventNative r10 = r10.get()
            long r6 = r10.entityNewPid()
            com.apple.android.medialibrary.library.MediaLibrary$e r10 = com.apple.android.medialibrary.library.MediaLibrary.e.a(r2)
            int r10 = r9.mapEntityTypeToContentType(r10)
            v6.c r2 = new v6.c
            v6.d$a r8 = p434v6.d.Companion
            r8.getClass()
            v6.d[] r8 = p434v6.d.a()
            r5 = r8[r5]
            java.util.List r3 = r9.convertNativeVectorToList(r3)
            java.util.List r4 = r9.convertNativeVectorToList(r4)
            java.lang.String r8 = "playlistEventType"
            kotlin.jvm.internal.l.g(r5, r8)
            java.lang.String r8 = "added"
            kotlin.jvm.internal.l.g(r3, r8)
            java.lang.String r8 = "removed"
            kotlin.jvm.internal.l.g(r4, r8)
            r2.<init>()
            r2.f77402a = r0
            r2.f77403b = r10
            r2.f77404c = r5
            r2.f77405d = r3
            r2.f77406e = r4
            r2.f77407f = r6
            G6.d r9 = r9.handler
            A6.e r9 = (A6.e) r9
            java.lang.Object r9 = r9.f332b
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            Xh.b r9 = r9.f37789s
            boolean r10 = r9.p()
            if (r10 == 0) goto L89
            r9.c(r2)
        L89:
            return
    }
}
