package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import B6.h;
import G6.c;
import G6.k;
import G8.t;
import I6.C1324u;
import L6.a;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDeorphaningEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDownloadProgressEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryImportProgressEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p492y6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class UpdateLibraryOperationCallback extends FunctionPointer {
    private static final String TAG = "UpdateLibraryOperationCallback";
    private c initalLoadUpdateLibraryStepsEventHandler;
    private final k updateLibraryEventHandler;

    public UpdateLibraryOperationCallback(k kVar) {
        this.updateLibraryEventHandler = kVar;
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
        c cVar;
        int iEventType;
        h hVarA;
        UpdateLibraryEvent updateLibraryEvent3;
        if (sVMediaLibraryEvent == null || this.updateLibraryEventHandler == null) {
            return;
        }
        LOG("call() libraryEventType: " + sVMediaLibraryEvent.eventType());
        int iEventType2 = sVMediaLibraryEvent.eventType();
        if (iEventType2 != 1 && iEventType2 != 2 && iEventType2 != 3 && iEventType2 != 4 && iEventType2 != 5) {
            if (iEventType2 == 30 || iEventType2 == 31 || iEventType2 == 50 || iEventType2 == 51) {
                com.apple.android.medialibrary.results.h.a aVarA = com.apple.android.medialibrary.results.h.a.a(sVMediaLibraryEvent.failedReason());
                aVarA.getClass();
                updateLibraryEvent3 = new UpdateLibraryEvent(iEventType2, new SVMediaError(sVMediaLibraryEvent.error().errorCode()), new com.apple.android.medialibrary.results.h(aVarA));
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
                                    p492y6.c cVar2 = new p492y6.c(iEventType2);
                                    cVar2.f84881d = jImported;
                                    cVar2.f84882e = j10;
                                    updateLibraryEvent3 = cVar2;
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
                                            updateLibraryEvent.f37761a = iEventType2;
                                            updateLibraryEvent.f37762b = sVMediaError;
                                            updateLibraryEvent.f37763c = new com.apple.android.medialibrary.results.h(com.apple.android.medialibrary.results.h.a.NoReason);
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
                            updateLibraryEvent = new b(iEventType2, SVMediaLibraryDownloadProgressEvent.castToDownloadingEvent(sVMediaLibraryEvent).downloadProgress());
                            break;
                    }
                    if (shouldReportEvent(updateLibraryEvent2)) {
                        this.updateLibraryEventHandler.b(updateLibraryEvent2);
                        switch (sVMediaLibraryEvent.eventType()) {
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                                iEndingVersion = sVMediaLibraryEvent.endingVersion();
                                sVMediaLibraryEvent.eventType();
                                cVar = this.initalLoadUpdateLibraryStepsEventHandler;
                                if (cVar != null) {
                                    iEventType = sVMediaLibraryEvent.eventType();
                                    a aVarD = a.d(((C1324u) ((t) cVar).f5122b).f7345f);
                                    hVarA = aVarD.a();
                                    switch (iEventType) {
                                        case 60:
                                            hVarA.f900a = iEndingVersion;
                                            break;
                                        case 61:
                                            hVarA.f901b = iEndingVersion;
                                            break;
                                        case 62:
                                            hVarA.f902c = iEndingVersion;
                                            break;
                                        case 63:
                                            hVarA.f903d = iEndingVersion;
                                            break;
                                    }
                                    aVarD.b(hVarA);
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
                p492y6.a aVar = new p492y6.a(101);
                aVar.f84877e = numOfDeletedFiles;
                aVar.f84878f = numOfRepairedFiles;
                aVar.f84879g = numOfNonOrphanFiles;
                aVar.f84876d = numOfItemsWithNoAsset;
                updateLibraryEvent3 = aVar;
            }
            updateLibraryEvent2 = updateLibraryEvent3;
            if (shouldReportEvent(updateLibraryEvent2)) {
                this.updateLibraryEventHandler.b(updateLibraryEvent2);
                switch (sVMediaLibraryEvent.eventType()) {
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                        iEndingVersion = sVMediaLibraryEvent.endingVersion();
                        sVMediaLibraryEvent.eventType();
                        cVar = this.initalLoadUpdateLibraryStepsEventHandler;
                        if (cVar != null) {
                            iEventType = sVMediaLibraryEvent.eventType();
                            a aVarD2 = a.d(((C1324u) ((t) cVar).f5122b).f7345f);
                            hVarA = aVarD2.a();
                            switch (iEventType) {
                                case 60:
                                    hVarA.f900a = iEndingVersion;
                                    break;
                                case 61:
                                    hVarA.f901b = iEndingVersion;
                                    break;
                                case 62:
                                    hVarA.f902c = iEndingVersion;
                                    break;
                                case 63:
                                    hVarA.f903d = iEndingVersion;
                                    break;
                            }
                            aVarD2.b(hVarA);
                        }
                        break;
                }
            }
        }
        updateLibraryEvent = new UpdateLibraryEvent(iEventType2);
        updateLibraryEvent2 = updateLibraryEvent;
        if (shouldReportEvent(updateLibraryEvent2)) {
            this.updateLibraryEventHandler.b(updateLibraryEvent2);
            switch (sVMediaLibraryEvent.eventType()) {
                case 60:
                case 61:
                case 62:
                case 63:
                    iEndingVersion = sVMediaLibraryEvent.endingVersion();
                    sVMediaLibraryEvent.eventType();
                    cVar = this.initalLoadUpdateLibraryStepsEventHandler;
                    if (cVar != null) {
                        iEventType = sVMediaLibraryEvent.eventType();
                        a aVarD3 = a.d(((C1324u) ((t) cVar).f5122b).f7345f);
                        hVarA = aVarD3.a();
                        switch (iEventType) {
                            case 60:
                                hVarA.f900a = iEndingVersion;
                                break;
                            case 61:
                                hVarA.f901b = iEndingVersion;
                                break;
                            case 62:
                                hVarA.f902c = iEndingVersion;
                                break;
                            case 63:
                                hVarA.f903d = iEndingVersion;
                                break;
                        }
                        aVarD3.b(hVarA);
                    }
                    break;
            }
        }
    }

    public void setInitialLibraryRevisionStepsStatus(c cVar) {
        this.initalLoadUpdateLibraryStepsEventHandler = cVar;
    }

    public boolean shouldReportEvent(UpdateLibraryEvent updateLibraryEvent) {
        SVMediaError sVMediaError = updateLibraryEvent.f37762b;
        return sVMediaError == null || sVMediaError.code() != SVMediaError.a.CloudServiceInvalidLocalRevisionNumber;
    }

    private static void LOG(String str) {
    }
}
