package com.apple.android.music.settings.events;

import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaTransferStatusEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f49124b;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        SUCCESS("SUCCESS", R.string.mediatransfer_success_title),
        SUCCESS_NO_CONTENT("SUCCESS_NO_CONTENT", R.string.mediatransfer_success_title_storage_location_changed_device_storage),
        PARTIAL_SUCCESS("PARTIAL_SUCCESS", R.string.mediatransfer_partial_success_text),
        FAIL_NO_SPACE("FAIL_NO_SPACE", R.string.error_mediatransfer_nospace_text),
        FAIL_FILE_NOT_FOUND("FAIL_FILE_NOT_FOUND", R.string.error_mediatransfer_nosdcard_text),
        FAIL_IOEXCEPTION("FAIL_IOEXCEPTION", R.string.error_mediatransfer_unknown_text),
        FAIL_WRONGFOLDER("FAIL_WRONGFOLDER", R.string.error_mediatransfer_unknown_text),
        CANCELLED("CANCELLED", R.string.mediatransfer_cancelled_text);

        private int statusMessageId;
        private int statusTitleId;

        a(String str, int i10) {
            this.statusTitleId = i;
            this.statusMessageId = i10;
        }

        public final int a() {
            return this.statusMessageId;
        }

        public final int e() {
            return this.statusTitleId;
        }

        public final void g(int i10) {
            this.statusTitleId = i10;
        }
    }

    public MediaTransferStatusEvent(boolean z10, a aVar) {
        this.f49123a = z10;
        this.f49124b = aVar;
    }

    public final String toString() {
        return "MediaTransferStatusEvent [status=" + this.f49123a + ", statusString=" + this.f49124b + "]";
    }
}
