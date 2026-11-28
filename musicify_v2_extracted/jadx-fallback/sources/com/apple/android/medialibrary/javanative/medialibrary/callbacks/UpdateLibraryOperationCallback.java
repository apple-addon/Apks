package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"androidappmusic"})
public class UpdateLibraryOperationCallback extends org.bytedeco.javacpp.FunctionPointer {
    private static final java.lang.String TAG = "UpdateLibraryOperationCallback";
    private G6.c initalLoadUpdateLibraryStepsEventHandler;
    private final G6.k updateLibraryEventHandler;

    public UpdateLibraryOperationCallback(G6.k r1) {
            r0 = this;
            r0.<init>()
            r0.updateLibraryEventHandler = r1
            r0.allocate()
            return
    }

    private static void LOG(java.lang.String r0) {
            return
    }

    private native void allocate();

    public void call(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent r8) {
            r7 = this;
            if (r8 == 0) goto L123
            G6.k r0 = r7.updateLibraryEventHandler
            if (r0 == 0) goto L123
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "call() libraryEventType: "
            r0.<init>(r1)
            int r1 = r8.eventType()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            LOG(r0)
            int r0 = r8.eventType()
            r1 = 1
            if (r0 == r1) goto Ld9
            r1 = 2
            if (r0 == r1) goto Ld9
            r1 = 3
            if (r0 == r1) goto Ld9
            r1 = 4
            if (r0 == r1) goto Ld9
            r1 = 5
            if (r0 == r1) goto Ld9
            r1 = 30
            if (r0 == r1) goto Lb6
            r1 = 31
            if (r0 == r1) goto Lb6
            r1 = 50
            if (r0 == r1) goto Lb6
            r1 = 51
            if (r0 == r1) goto Lb6
            r1 = 101(0x65, float:1.42E-43)
            if (r0 == r1) goto L94
            switch(r0) {
                case 10: goto L86;
                case 11: goto L86;
                case 12: goto L86;
                default: goto L45;
            }
        L45:
            switch(r0) {
                case 19: goto L86;
                case 20: goto L6f;
                case 21: goto L6f;
                case 22: goto L6f;
                case 23: goto L6f;
                case 24: goto L6f;
                default: goto L48;
            }
        L48:
            switch(r0) {
                case 60: goto L4e;
                case 61: goto L4e;
                case 62: goto L4e;
                case 63: goto L4e;
                case 64: goto L4e;
                default: goto L4b;
            }
        L4b:
            r0 = 0
            goto Ldf
        L4e:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            com.apple.android.medialibrary.results.SVMediaError r2 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r3 = r8.error()
            int r3 = r3.errorCode()
            r2.<init>(r3)
            r1.<init>()
            r1.f37761a = r0
            r1.f37762b = r2
            com.apple.android.medialibrary.results.h r0 = new com.apple.android.medialibrary.results.h
            com.apple.android.medialibrary.results.h$a r2 = com.apple.android.medialibrary.results.h.a.NoReason
            r0.<init>(r2)
            r1.f37763c = r0
        L6d:
            r0 = r1
            goto Ldf
        L6f:
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryImportProgressEvent r1 = com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryImportProgressEvent.castToImportProgressEvent(r8)
            y6.c r2 = new y6.c
            long r3 = r1.imported()
            long r5 = r1.total()
            r2.<init>(r0)
            r2.f84881d = r3
            r2.f84882e = r5
        L84:
            r0 = r2
            goto Ldf
        L86:
            y6.b r1 = new y6.b
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDownloadProgressEvent r2 = com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDownloadProgressEvent.castToDownloadingEvent(r8)
            double r2 = r2.downloadProgress()
            r1.<init>(r0, r2)
            goto L6d
        L94:
            com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDeorphaningEvent r0 = com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDeorphaningEvent.castToDeorphaningEvent(r8)
            y6.a r2 = new y6.a
            int r3 = r0.getNumOfDeletedFiles()
            int r4 = r0.getNumOfRepairedFiles()
            int r5 = r0.getNumOfNonOrphanFiles()
            int r0 = r0.getNumOfItemsWithNoAsset()
            r2.<init>(r1)
            r2.f84877e = r3
            r2.f84878f = r4
            r2.f84879g = r5
            r2.f84876d = r0
            goto L84
        Lb6:
            int r1 = r8.failedReason()
            com.apple.android.medialibrary.results.h$a r1 = com.apple.android.medialibrary.results.h.a.a(r1)
            r1.getClass()
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            com.apple.android.medialibrary.results.SVMediaError r3 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r4 = r8.error()
            int r4 = r4.errorCode()
            r3.<init>(r4)
            com.apple.android.medialibrary.results.h r4 = new com.apple.android.medialibrary.results.h
            r4.<init>(r1)
            r2.<init>(r0, r3, r4)
            goto L84
        Ld9:
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1 = new com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent
            r1.<init>(r0)
            goto L6d
        Ldf:
            boolean r1 = r7.shouldReportEvent(r0)
            if (r1 == 0) goto L123
            G6.k r1 = r7.updateLibraryEventHandler
            r1.b(r0)
            int r0 = r8.eventType()
            switch(r0) {
                case 60: goto Lf2;
                case 61: goto Lf2;
                case 62: goto Lf2;
                case 63: goto Lf2;
                default: goto Lf1;
            }
        Lf1:
            goto L123
        Lf2:
            int r0 = r8.endingVersion()
            r8.eventType()
            G6.c r7 = r7.initalLoadUpdateLibraryStepsEventHandler
            if (r7 == 0) goto L123
            int r8 = r8.eventType()
            G8.t r7 = (G8.t) r7
            java.lang.Object r7 = r7.f5122b
            I6.u r7 = (I6.C1324u) r7
            android.content.Context r7 = r7.f7345f
            L6.a r7 = L6.a.d(r7)
            B6.h r1 = r7.a()
            switch(r8) {
                case 60: goto L11e;
                case 61: goto L11b;
                case 62: goto L118;
                case 63: goto L115;
                default: goto L114;
            }
        L114:
            goto L120
        L115:
            r1.f903d = r0
            goto L120
        L118:
            r1.f902c = r0
            goto L120
        L11b:
            r1.f901b = r0
            goto L120
        L11e:
            r1.f900a = r0
        L120:
            r7.b(r1)
        L123:
            return
    }

    public void setInitialLibraryRevisionStepsStatus(G6.c r1) {
            r0 = this;
            r0.initalLoadUpdateLibraryStepsEventHandler = r1
            return
    }

    public boolean shouldReportEvent(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r1) {
            r0 = this;
            com.apple.android.medialibrary.results.SVMediaError r0 = r1.f37762b
            if (r0 == 0) goto Le
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r0.code()
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.CloudServiceInvalidLocalRevisionNumber
            if (r0 != r1) goto Le
            r0 = 0
            return r0
        Le:
            r0 = 1
            return r0
    }
}
