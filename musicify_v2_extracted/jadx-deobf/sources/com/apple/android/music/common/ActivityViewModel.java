package com.apple.android.music.common;

import com.apple.android.medialibrary.playlist.events.C10509c;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModel;
import java.util.Objects;
import p083Dh.InterfaceC0873e;
import p139G9.C1625t;
import p196J4.C2723j0;
import p201J9.InterfaceC2854a;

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
    public void lambda$getEditSessionItemsProcessedConsumer$0(C10512f c10512f) throws Throwable {
        C10512f.a aVar = c10512f.f38408a;
        Objects.toString(aVar);
        if (aVar == C10512f.a.ANTHEM) {
            C1625t c1625t = (C1625t) c10512f;
            StringBuilder sb2 = new StringBuilder("Rationale: ");
            sb2.append(c1625t.f5264e);
            sb2.append(",Query: ");
            sb2.append(c1625t.f5265f);
            sb2.append(", SE Size:  ");
            sb2.append(c1625t.f5263d.size());
        } else if (aVar != C10512f.a.PROCESSING_COMPLETE && aVar == C10512f.a.ITEMS_PROCESSED) {
            C10509c c10509c = (C10509c) c10512f;
            if (this.initialTrackCountForSubsession == -1) {
                initializeSubsessionTrackCount();
            }
            setAndPostAttributeChange(46, Integer.valueOf(c10509c.f38407b - this.initialTrackCountForSubsession));
        }
        notifyEvent(58, c10512f);
    }

    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModel
    public Object getDefaultValue(Class cls) {
        return cls.equals(LibraryState.class) ? LibraryState.NORMAL : super.getDefaultValue(cls);
    }

    public InterfaceC0873e<C10512f> getEditSessionItemsProcessedConsumer() {
        return new C2723j0(this, 1);
    }

    public void initializeSubsessionTrackCount() {
        if (getAttributeValue(32, InterfaceC2854a.class) != null) {
            this.initialTrackCountForSubsession = ((InterfaceC2854a) getAttributeValue(32, InterfaceC2854a.class)).numOfItems();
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
