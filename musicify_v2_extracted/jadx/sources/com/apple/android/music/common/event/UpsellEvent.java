package com.apple.android.music.common.event;

import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UpsellEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionItemView f41427a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a PLAYBACK;
        public static final a RADIO;

        static {
            a aVar = new a("RADIO", 0);
            RADIO = aVar;
            a aVar2 = new a("PLAYBACK", 1);
            PLAYBACK = aVar2;
            $VALUES = new a[]{aVar, aVar2};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public UpsellEvent() {
    }

    public UpsellEvent(CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            if (collectionItemView instanceof Album) {
                CollectionItemView collectionItemViewM25clone = ((Album) collectionItemView).m25clone();
                this.f41427a = collectionItemViewM25clone;
                Album album = (Album) collectionItemViewM25clone;
                album.setChildren(null);
                album.setChildrenIds(null);
                return;
            }
            if (!(collectionItemView instanceof Playlist)) {
                this.f41427a = collectionItemView;
                return;
            }
            CollectionItemView collectionItemViewM25clone2 = ((Playlist) collectionItemView).m25clone();
            this.f41427a = collectionItemViewM25clone2;
            Playlist playlist = (Playlist) collectionItemViewM25clone2;
            playlist.setEditorialVideos(null);
            playlist.setChildren(null);
            playlist.setChildrenIds(null);
        }
    }
}
