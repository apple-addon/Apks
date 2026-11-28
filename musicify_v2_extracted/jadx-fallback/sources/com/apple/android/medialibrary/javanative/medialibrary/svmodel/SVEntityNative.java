package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVEntity.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVEntityNative {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVEntity"})
    public static class SVEntityNativeInstance extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a> {
            private static final /* synthetic */ com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a[] $VALUES = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_ALBUM = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_ARTIST = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_COLLABORATOR = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_COMPOSER = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_GENRE = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_ITEM = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_ITEM_ARTIST = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_NONE = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_PERSON = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_PLAYLIST = null;
            public static final com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a ENTITY_TYPE_REACTION = null;
            private int type;

            static {
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r0 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r1 = "ENTITY_TYPE_NONE"
                    r2 = 0
                    r0.<init>(r1, r2, r2)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_NONE = r0
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r1 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r2 = "ENTITY_TYPE_ITEM"
                    r3 = 1
                    r1.<init>(r2, r3, r3)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM = r1
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r3 = "ENTITY_TYPE_ALBUM"
                    r4 = 2
                    r2.<init>(r3, r4, r4)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ALBUM = r2
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r4 = "ENTITY_TYPE_ARTIST"
                    r5 = 3
                    r3.<init>(r4, r5, r5)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ARTIST = r3
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r4 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r5 = "ENTITY_TYPE_ITEM_ARTIST"
                    r6 = 4
                    r4.<init>(r5, r6, r6)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM_ARTIST = r4
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r5 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r6 = "ENTITY_TYPE_PLAYLIST"
                    r7 = 5
                    r5.<init>(r6, r7, r7)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PLAYLIST = r5
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r6 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r7 = "ENTITY_TYPE_GENRE"
                    r8 = 6
                    r6.<init>(r7, r8, r8)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_GENRE = r6
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r7 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r8 = "ENTITY_TYPE_COMPOSER"
                    r9 = 7
                    r7.<init>(r8, r9, r9)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COMPOSER = r7
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r8 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r9 = "ENTITY_TYPE_PERSON"
                    r10 = 8
                    r8.<init>(r9, r10, r10)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PERSON = r8
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r9 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r10 = "ENTITY_TYPE_REACTION"
                    r11 = 9
                    r9.<init>(r10, r11, r11)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_REACTION = r9
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r10 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a
                    java.lang.String r11 = "ENTITY_TYPE_COLLABORATOR"
                    r12 = 10
                    r10.<init>(r11, r12, r12)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COLLABORATOR = r10
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a[] r0 = new com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.$VALUES = r0
                    return
            }

            public a(java.lang.String r1, int r2, int r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.type = r3
                    return
            }

            public static com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a> r0 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r1 = (com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a) r1
                    return r1
            }

            public static com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a[] values() {
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a[] r0 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a[] r0 = (com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a[]) r0
                    return r0
            }

            public final int a() {
                    r0 = this;
                    int r0 = r0.type
                    return r0
            }
        }

        public SVEntityNativeInstance() {
                r0 = this;
                r0.<init>()
                return
        }

        public native int downloadState();

        public native int get32BitNumericProperty(int r1);

        public native long get64BitNumericProperty(int r1);

        public native boolean getBooleanProperty(int r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.Data.DataPtr getDataProperty(int r1);

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef getEntity(int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getStringProperty(int r1);

        public native boolean isShareable();

        public native int likeState();

        public native long persistentID();

        public native int type();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVEntity>"})
    public static class SVEntitySRef extends org.bytedeco.javacpp.Pointer {
        public SVEntitySRef() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance get();
    }

    public SVEntityNative() {
            r0 = this;
            r0.<init>()
            return
    }
}
