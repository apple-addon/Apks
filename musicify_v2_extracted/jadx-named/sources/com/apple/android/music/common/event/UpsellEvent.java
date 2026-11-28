package com.apple.android.music.common.event;

import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UpsellEvent {

    /* JADX INFO: renamed from: a */
    public final CollectionItemView f42619a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.event.UpsellEvent$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC11842a {
        private static final /* synthetic */ EnumC11842a[] $VALUES;
        public static final EnumC11842a PLAYBACK;
        public static final EnumC11842a RADIO;

        static {
            EnumC11842a enumC11842a = new EnumC11842a("RADIO", 0);
            RADIO = enumC11842a;
            EnumC11842a enumC11842a2 = new EnumC11842a("PLAYBACK", 1);
            PLAYBACK = enumC11842a2;
            $VALUES = new EnumC11842a[]{enumC11842a, enumC11842a2};
        }

        public EnumC11842a() {
            throw null;
        }

        public static EnumC11842a valueOf(String str) {
            return (EnumC11842a) Enum.valueOf(EnumC11842a.class, str);
        }

        public static EnumC11842a[] values() {
            return (EnumC11842a[]) $VALUES.clone();
        }
    }

    public UpsellEvent() {
    }

    public UpsellEvent(CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (collectionItemView instanceof Album) {
                CollectionItemView collectionItemViewM32330clone = ((Album) collectionItemView).m32330clone();
                this.f42619a = collectionItemViewM32330clone;
                Album album = (Album) collectionItemViewM32330clone;
                album.setChildren(null);
                album.setChildrenIds(null);
                return;
            }
            if (!(collectionItemView instanceof Playlist)) {
                this.f42619a = collectionItemView;
                return;
            }
            CollectionItemView collectionItemViewM32330clone2 = ((Playlist) collectionItemView).m32330clone();
            this.f42619a = collectionItemViewM32330clone2;
            Playlist playlist = (Playlist) collectionItemViewM32330clone2;
            playlist.setEditorialVideos(null);
            playlist.setChildren(null);
            playlist.setChildrenIds(null);
        }
    }
}
