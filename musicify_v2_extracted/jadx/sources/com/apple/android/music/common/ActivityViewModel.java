package com.apple.android.music.common;

import J4.C1415j0;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModel;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ActivityViewModel extends BasePropertiesChangeViewModel {
    private static final String TAG = "ActivityViewModel";
    private static final int UNINITIALIZED_TRACK_COUNT = -1;
    private int initialTrackCountForSubsession = -1;
    private String postInvoiceAction;

    public ActivityViewModel() {
        setAttributeValue(46, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getEditSessionItemsProcessedConsumer$0(com.apple.android.medialibrary.playlist.events.f fVar) throws Throwable {
        com.apple.android.medialibrary.playlist.events.f.a aVar = fVar.f37813a;
        Objects.toString(aVar);
        if (aVar == com.apple.android.medialibrary.playlist.events.f.a.ANTHEM) {
            G9.t tVar = (G9.t) fVar;
            StringBuilder sb2 = new StringBuilder("Rationale: ");
            sb2.append(tVar.f5226e);
            sb2.append(",Query: ");
            sb2.append(tVar.f5227f);
            sb2.append(", SE Size:  ");
            sb2.append(tVar.f5225d.size());
        } else if (aVar != com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE && aVar == com.apple.android.medialibrary.playlist.events.f.a.ITEMS_PROCESSED) {
            com.apple.android.medialibrary.playlist.events.c cVar = (com.apple.android.medialibrary.playlist.events.c) fVar;
            if (this.initialTrackCountForSubsession == -1) {
                initializeSubsessionTrackCount();
            }
            setAndPostAttributeChange(46, Integer.valueOf(cVar.f37812b - this.initialTrackCountForSubsession));
        }
        notifyEvent(58, fVar);
    }

    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModel
    public Object getDefaultValue(Class cls) {
        return cls.equals(LibraryState.class) ? LibraryState.NORMAL : super.getDefaultValue(cls);
    }

    public Dh.e<com.apple.android.medialibrary.playlist.events.f> getEditSessionItemsProcessedConsumer() {
        return new C1415j0(this, 1);
    }

    public void initializeSubsessionTrackCount() {
        if (getAttributeValue(32, J9.a.class) != null) {
            this.initialTrackCountForSubsession = ((J9.a) getAttributeValue(32, J9.a.class)).numOfItems();
        } else {
            this.initialTrackCountForSubsession = 0;
        }
    }

    public String popPostInvoiceAction() {
        return this.postInvoiceAction;
    }

    public void pushPostInvoiceAction(String str) {
        this.postInvoiceAction = str;
    }
}
