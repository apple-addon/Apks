package com.apple.android.medialibrary.playlist.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37813a;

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

    public f(a aVar) {
        this.f37813a = aVar;
    }
}
