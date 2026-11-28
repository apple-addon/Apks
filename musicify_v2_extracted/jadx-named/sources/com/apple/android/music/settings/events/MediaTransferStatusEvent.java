package com.apple.android.music.settings.events;

import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaTransferStatusEvent {

    /* JADX INFO: renamed from: a */
    public final boolean f50490a;

    /* JADX INFO: renamed from: b */
    public final EnumC14773a f50491b;

    /* JADX INFO: renamed from: com.apple.android.music.settings.events.MediaTransferStatusEvent$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC14773a {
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

        EnumC14773a(String str, int i10) {
            this.statusTitleId = i;
            this.statusMessageId = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m18960a() {
            return this.statusMessageId;
        }

        /* JADX INFO: renamed from: e */
        public final int m18961e() {
            return this.statusTitleId;
        }

        /* JADX INFO: renamed from: g */
        public final void m18962g(int i10) {
            this.statusTitleId = i10;
        }
    }

    public MediaTransferStatusEvent(boolean z10, EnumC14773a enumC14773a) {
        this.f50490a = z10;
        this.f50491b = enumC14773a;
    }

    public final String toString() {
        return "MediaTransferStatusEvent [status=" + this.f50490a + ", statusString=" + this.f50491b + "]";
    }
}
