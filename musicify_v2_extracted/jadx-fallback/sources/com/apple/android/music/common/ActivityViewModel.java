package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityViewModel extends com.apple.android.music.viewmodel.BasePropertiesChangeViewModel {
    private static final java.lang.String TAG = "ActivityViewModel";
    private static final int UNINITIALIZED_TRACK_COUNT = -1;
    private int initialTrackCountForSubsession;
    private java.lang.String postInvoiceAction;

    public ActivityViewModel() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.initialTrackCountForSubsession = r0
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 46
            r2.setAttributeValue(r1, r0)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.ActivityViewModel r0, com.apple.android.medialibrary.playlist.events.f r1) {
            r0.lambda$getEditSessionItemsProcessedConsumer$0(r1)
            return
    }

    private void lambda$getEditSessionItemsProcessedConsumer$0(com.apple.android.medialibrary.playlist.events.f r4) throws java.lang.Throwable {
            r3 = this;
            com.apple.android.medialibrary.playlist.events.f$a r0 = r4.f37813a
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.ANTHEM
            if (r0 != r1) goto L31
            r0 = r4
            G9.t r0 = (G9.t) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Rationale: "
            r1.<init>(r2)
            java.lang.String r2 = r0.f5226e
            r1.append(r2)
            java.lang.String r2 = ",Query: "
            r1.append(r2)
            java.lang.String r2 = r0.f5227f
            r1.append(r2)
            java.lang.String r2 = ", SE Size:  "
            r1.append(r2)
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r0 = r0.f5225d
            int r0 = r0.size()
            r1.append(r0)
            goto L53
        L31:
            com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE
            if (r0 != r1) goto L36
            goto L53
        L36:
            com.apple.android.medialibrary.playlist.events.f$a r1 = com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED
            if (r0 != r1) goto L53
            r0 = r4
            com.apple.android.medialibrary.playlist.events.c r0 = (com.apple.android.medialibrary.playlist.events.c) r0
            int r1 = r3.initialTrackCountForSubsession
            r2 = -1
            if (r1 != r2) goto L45
            r3.initializeSubsessionTrackCount()
        L45:
            int r1 = r3.initialTrackCountForSubsession
            int r0 = r0.f37812b
            int r0 = r0 - r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 46
            r3.setAndPostAttributeChange(r1, r0)
        L53:
            r0 = 58
            r3.notifyEvent(r0, r4)
            return
    }

    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModel
    public java.lang.Object getDefaultValue(java.lang.Class r2) {
            r1 = this;
            java.lang.Class<com.apple.android.music.library.model.LibraryState> r0 = com.apple.android.music.library.model.LibraryState.class
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lb
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL
            return r1
        Lb:
            java.lang.Object r1 = super.getDefaultValue(r2)
            return r1
    }

    public Dh.e<com.apple.android.medialibrary.playlist.events.f> getEditSessionItemsProcessedConsumer() {
            r2 = this;
            J4.j0 r0 = new J4.j0
            r1 = 1
            r0.<init>(r2, r1)
            return r0
    }

    public void initializeSubsessionTrackCount() {
            r3 = this;
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r3.getAttributeValue(r0, r1)
            if (r2 == 0) goto L17
            java.lang.Object r0 = r3.getAttributeValue(r0, r1)
            J9.a r0 = (J9.a) r0
            int r0 = r0.numOfItems()
            r3.initialTrackCountForSubsession = r0
            return
        L17:
            r0 = 0
            r3.initialTrackCountForSubsession = r0
            return
    }

    public java.lang.String popPostInvoiceAction() {
            r0 = this;
            java.lang.String r0 = r0.postInvoiceAction
            return r0
    }

    public void pushPostInvoiceAction(java.lang.String r1) {
            r0 = this;
            r0.postInvoiceAction = r1
            return
    }
}
