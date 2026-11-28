package com.apple.android.music.common.event;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class UpsellEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f41427a;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.common.event.UpsellEvent.a> {
        private static final /* synthetic */ com.apple.android.music.common.event.UpsellEvent.a[] $VALUES = null;
        public static final com.apple.android.music.common.event.UpsellEvent.a PLAYBACK = null;
        public static final com.apple.android.music.common.event.UpsellEvent.a RADIO = null;

        static {
                com.apple.android.music.common.event.UpsellEvent$a r0 = new com.apple.android.music.common.event.UpsellEvent$a
                java.lang.String r1 = "RADIO"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.event.UpsellEvent.a.RADIO = r0
                com.apple.android.music.common.event.UpsellEvent$a r1 = new com.apple.android.music.common.event.UpsellEvent$a
                java.lang.String r2 = "PLAYBACK"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.event.UpsellEvent.a.PLAYBACK = r1
                com.apple.android.music.common.event.UpsellEvent$a[] r0 = new com.apple.android.music.common.event.UpsellEvent.a[]{r0, r1}
                com.apple.android.music.common.event.UpsellEvent.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.event.UpsellEvent.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.event.UpsellEvent$a> r0 = com.apple.android.music.common.event.UpsellEvent.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.event.UpsellEvent$a r1 = (com.apple.android.music.common.event.UpsellEvent.a) r1
                return r1
        }

        public static com.apple.android.music.common.event.UpsellEvent.a[] values() {
                com.apple.android.music.common.event.UpsellEvent$a[] r0 = com.apple.android.music.common.event.UpsellEvent.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.event.UpsellEvent$a[] r0 = (com.apple.android.music.common.event.UpsellEvent.a[]) r0
                return r0
        }
    }

    public UpsellEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    public UpsellEvent(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L35
            boolean r0 = r3 instanceof com.apple.android.music.model.Album
            r1 = 0
            if (r0 == 0) goto L1b
            com.apple.android.music.model.Album r3 = (com.apple.android.music.model.Album) r3
            com.apple.android.music.model.CollectionItemView r3 = r3.clone()
            r2.f41427a = r3
            com.apple.android.music.model.Album r3 = (com.apple.android.music.model.Album) r3
            r3.setChildren(r1)
            r3.setChildrenIds(r1)
            return
        L1b:
            boolean r0 = r3 instanceof com.apple.android.music.model.Playlist
            if (r0 == 0) goto L33
            com.apple.android.music.model.Playlist r3 = (com.apple.android.music.model.Playlist) r3
            com.apple.android.music.model.CollectionItemView r3 = r3.clone()
            r2.f41427a = r3
            com.apple.android.music.model.Playlist r3 = (com.apple.android.music.model.Playlist) r3
            r3.setEditorialVideos(r1)
            r3.setChildren(r1)
            r3.setChildrenIds(r1)
            return
        L33:
            r2.f41427a = r3
        L35:
            return
    }
}
