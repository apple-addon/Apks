package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: renamed from: com.apple.android.medialibrary.playlist.events.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10512f {

    /* JADX INFO: renamed from: a */
    public final a f38408a;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.playlist.events.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        START_PROCESSING_ITEMS(0),
        ITEMS_PROCESSED(1),
        PROCESSING_COMPLETE(2),
        DUPLICATES_DIALOG(3),
        ITEM_UNDO_SELECT_PROCESSED(4),
        ANTHEM(4),
        ERROR(5);

        private final int type;

        a(int i10) {
            this.type = i10;
        }
    }

    public C10512f(a aVar) {
        this.f38408a = aVar;
    }
}
