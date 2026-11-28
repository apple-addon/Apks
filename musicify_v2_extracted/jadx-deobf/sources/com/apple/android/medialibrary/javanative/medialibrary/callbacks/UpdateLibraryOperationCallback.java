package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDeorphaningEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDownloadProgressEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryImportProgressEvent;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p028B6.C0251h;
import p136G6.InterfaceC1564c;
import p136G6.InterfaceC1572k;
import p138G8.C1599t;
import p177I6.C2308u;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p969y6.C25287a;
import p969y6.C25288b;
import p969y6.C25289c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class UpdateLibraryOperationCallback extends FunctionPointer {
    private static final String TAG = "UpdateLibraryOperationCallback";
    private InterfaceC1564c initalLoadUpdateLibraryStepsEventHandler;
    private final InterfaceC1572k updateLibraryEventHandler;

    public UpdateLibraryOperationCallback(InterfaceC1572k interfaceC1572k) {
        this.updateLibraryEventHandler = interfaceC1572k;
        allocate();
    }

    private native void allocate();

    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:? A[ADDED_TO_REGION, REMOVE, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void call(@ByRef @Const SVMediaLibraryEvent sVMediaLibraryEvent) {
        UpdateLibraryEvent updateLibraryEvent;
        UpdateLibraryEvent updateLibraryEvent2;
        int iEndingVersion;
        InterfaceC1564c interfaceC1564c;
        int iEventType;
        C0251h c0251hM5402a;
        UpdateLibraryEvent updateLibraryEvent3;
        if (sVMediaLibraryEvent == null || this.updateLibraryEventHandler == null) {
            return;
        }
        LOG("call() libraryEventType: " + sVMediaLibraryEvent.eventType());
        int iEventType2 = sVMediaLibraryEvent.eventType();
        if (iEventType2 != 1 && iEventType2 != 2 && iEventType2 != 3 && iEventType2 != 4 && iEventType2 != 5) {
            if (iEventType2 == 30 || iEventType2 == 31 || iEventType2 == 50 || iEventType2 == 51) {
                C10521h.a aVarM15157a = C10521h.a.m15157a(sVMediaLibraryEvent.failedReason());
                aVarM15157a.getClass();
                updateLibraryEvent3 = new UpdateLibraryEvent(iEventType2, new SVMediaError(sVMediaLibraryEvent.error().errorCode()), new C10521h(aVarM15157a));
            } else {
                if (iEventType2 != 101) {
                    switch (iEventType2) {
                        default:
                            switch (iEventType2) {
                                case 19:
                                    break;
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                    SVMediaLibraryImportProgressEvent sVMediaLibraryImportProgressEventCastToImportProgressEvent = SVMediaLibraryImportProgressEvent.castToImportProgressEvent(sVMediaLibraryEvent);
                                    long jImported = sVMediaLibraryImportProgressEventCastToImportProgressEvent.imported();
                                    long j10 = sVMediaLibraryImportProgressEventCastToImportProgressEvent.total();
                                    C25289c c25289c = new C25289c(iEventType2);
                                    c25289c.f86767d = jImported;
                                    c25289c.f86768e = j10;
                                    updateLibraryEvent3 = c25289c;
                                    break;
                                default:
                                    switch (iEventType2) {
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                            SVMediaError sVMediaError = new SVMediaError(sVMediaLibraryEvent.error().errorCode());
                                            updateLibraryEvent = new UpdateLibraryEvent();
                                            updateLibraryEvent.f38354a = iEventType2;
                                            updateLibraryEvent.f38355b = sVMediaError;
                                            updateLibraryEvent.f38356c = new C10521h(C10521h.a.NoReason);
                                            break;
                                        default:
                                            updateLibraryEvent2 = null;
                                            break;
                                    }
                                    break;
                            }
                        case 10:
                        case 11:
                        case 12:
                            updateLibraryEvent = new C25288b(iEventType2, SVMediaLibraryDownloadProgressEvent.castToDownloadingEvent(sVMediaLibraryEvent).downloadProgress());
                            break;
                    }
                    if (shouldReportEvent(updateLibraryEvent2)) {
                        this.updateLibraryEventHandler.mo1781b(updateLibraryEvent2);
                        switch (sVMediaLibraryEvent.eventType()) {
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                                iEndingVersion = sVMediaLibraryEvent.endingVersion();
                                sVMediaLibraryEvent.eventType();
                                interfaceC1564c = this.initalLoadUpdateLibraryStepsEventHandler;
                                if (interfaceC1564c != null) {
                                    iEventType = sVMediaLibraryEvent.eventType();
                                    SharedPreferencesOnSharedPreferenceChangeListenerC3477a sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d = SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(((C2308u) ((C1599t) interfaceC1564c).f5160b).f7421f);
                                    c0251hM5402a = sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d.m5402a();
                                    switch (iEventType) {
                                        case 60:
                                            c0251hM5402a.f881a = iEndingVersion;
                                            break;
                                        case 61:
                                            c0251hM5402a.f882b = iEndingVersion;
                                            break;
                                        case 62:
                                            c0251hM5402a.f883c = iEndingVersion;
                                            break;
                                        case 63:
                                            c0251hM5402a.f884d = iEndingVersion;
                                            break;
                                    }
                                    sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d.m5403b(c0251hM5402a);
                                }
                                break;
                        }
                    }
                }
                SVMediaLibraryDeorphaningEvent sVMediaLibraryDeorphaningEventCastToDeorphaningEvent = SVMediaLibraryDeorphaningEvent.castToDeorphaningEvent(sVMediaLibraryEvent);
                int numOfDeletedFiles = sVMediaLibraryDeorphaningEventCastToDeorphaningEvent.getNumOfDeletedFiles();
                int numOfRepairedFiles = sVMediaLibraryDeorphaningEventCastToDeorphaningEvent.getNumOfRepairedFiles();
                int numOfNonOrphanFiles = sVMediaLibraryDeorphaningEventCastToDeorphaningEvent.getNumOfNonOrphanFiles();
                int numOfItemsWithNoAsset = sVMediaLibraryDeorphaningEventCastToDeorphaningEvent.getNumOfItemsWithNoAsset();
                C25287a c25287a = new C25287a(101);
                c25287a.f86763e = numOfDeletedFiles;
                c25287a.f86764f = numOfRepairedFiles;
                c25287a.f86765g = numOfNonOrphanFiles;
                c25287a.f86762d = numOfItemsWithNoAsset;
                updateLibraryEvent3 = c25287a;
            }
            updateLibraryEvent2 = updateLibraryEvent3;
            if (shouldReportEvent(updateLibraryEvent2)) {
                this.updateLibraryEventHandler.mo1781b(updateLibraryEvent2);
                switch (sVMediaLibraryEvent.eventType()) {
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                        iEndingVersion = sVMediaLibraryEvent.endingVersion();
                        sVMediaLibraryEvent.eventType();
                        interfaceC1564c = this.initalLoadUpdateLibraryStepsEventHandler;
                        if (interfaceC1564c != null) {
                            iEventType = sVMediaLibraryEvent.eventType();
                            SharedPreferencesOnSharedPreferenceChangeListenerC3477a sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d2 = SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(((C2308u) ((C1599t) interfaceC1564c).f5160b).f7421f);
                            c0251hM5402a = sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d2.m5402a();
                            switch (iEventType) {
                                case 60:
                                    c0251hM5402a.f881a = iEndingVersion;
                                    break;
                                case 61:
                                    c0251hM5402a.f882b = iEndingVersion;
                                    break;
                                case 62:
                                    c0251hM5402a.f883c = iEndingVersion;
                                    break;
                                case 63:
                                    c0251hM5402a.f884d = iEndingVersion;
                                    break;
                            }
                            sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d2.m5403b(c0251hM5402a);
                        }
                        break;
                }
            }
        }
        updateLibraryEvent = new UpdateLibraryEvent(iEventType2);
        updateLibraryEvent2 = updateLibraryEvent;
        if (shouldReportEvent(updateLibraryEvent2)) {
            this.updateLibraryEventHandler.mo1781b(updateLibraryEvent2);
            switch (sVMediaLibraryEvent.eventType()) {
                case 60:
                case 61:
                case 62:
                case 63:
                    iEndingVersion = sVMediaLibraryEvent.endingVersion();
                    sVMediaLibraryEvent.eventType();
                    interfaceC1564c = this.initalLoadUpdateLibraryStepsEventHandler;
                    if (interfaceC1564c != null) {
                        iEventType = sVMediaLibraryEvent.eventType();
                        SharedPreferencesOnSharedPreferenceChangeListenerC3477a sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d3 = SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(((C2308u) ((C1599t) interfaceC1564c).f5160b).f7421f);
                        c0251hM5402a = sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d3.m5402a();
                        switch (iEventType) {
                            case 60:
                                c0251hM5402a.f881a = iEndingVersion;
                                break;
                            case 61:
                                c0251hM5402a.f882b = iEndingVersion;
                                break;
                            case 62:
                                c0251hM5402a.f883c = iEndingVersion;
                                break;
                            case 63:
                                c0251hM5402a.f884d = iEndingVersion;
                                break;
                        }
                        sharedPreferencesOnSharedPreferenceChangeListenerC3477aM5401d3.m5403b(c0251hM5402a);
                    }
                    break;
            }
        }
    }

    public void setInitialLibraryRevisionStepsStatus(InterfaceC1564c interfaceC1564c) {
        this.initalLoadUpdateLibraryStepsEventHandler = interfaceC1564c;
    }

    public boolean shouldReportEvent(UpdateLibraryEvent updateLibraryEvent) {
        SVMediaError sVMediaError = updateLibraryEvent.f38355b;
        return sVMediaError == null || sVMediaError.code() != SVMediaError.EnumC10513a.CloudServiceInvalidLocalRevisionNumber;
    }

    private static void LOG(String str) {
    }
}
