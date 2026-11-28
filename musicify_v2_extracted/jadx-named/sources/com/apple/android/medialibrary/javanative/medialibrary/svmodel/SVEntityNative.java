package com.apple.android.medialibrary.javanative.medialibrary.svmodel;

import com.apple.android.mediaservices.javanative.common.Data;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVEntity.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SVEntityNative {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVEntity"})
    public static class SVEntityNativeInstance extends Pointer {

        /* JADX INFO: renamed from: com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a */
        /* JADX INFO: compiled from: MusicApp */
        public enum EnumC10495a {
            ENTITY_TYPE_NONE(0),
            ENTITY_TYPE_ITEM(1),
            ENTITY_TYPE_ALBUM(2),
            ENTITY_TYPE_ARTIST(3),
            ENTITY_TYPE_ITEM_ARTIST(4),
            ENTITY_TYPE_PLAYLIST(5),
            ENTITY_TYPE_GENRE(6),
            ENTITY_TYPE_COMPOSER(7),
            ENTITY_TYPE_PERSON(8),
            ENTITY_TYPE_REACTION(9),
            ENTITY_TYPE_COLLABORATOR(10);

            private int type;

            EnumC10495a(int i10) {
                this.type = i10;
            }

            /* JADX INFO: renamed from: a */
            public final int m15060a() {
                return this.type;
            }
        }

        public native int downloadState();

        public native int get32BitNumericProperty(int i10);

        public native long get64BitNumericProperty(int i10);

        public native boolean getBooleanProperty(int i10);

        @ByRef
        @Const
        public native Data.DataPtr getDataProperty(int i10);

        @ByRef
        @Const
        public native SVEntitySRef getEntity(int i10);

        @ByVal
        @StdString
        public native String getStringProperty(int i10);

        public native boolean isShareable();

        public native int likeState();

        public native long persistentID();

        public native int type();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVEntity>"})
    public static class SVEntitySRef extends Pointer {
        public native SVEntityNativeInstance get();
    }
}
